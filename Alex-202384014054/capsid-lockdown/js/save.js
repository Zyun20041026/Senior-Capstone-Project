// Alex 202384014054
/*
 * Capsid Lockdown — the progress file (JSON).
 * The player can export the progress to a .json file and import it again, for
 * example to move it from a computer to a phone.
 *
 * Three functions. Each one takes an input and returns an output, and none of
 * them touches the screen or the browser's storage (game.js does that):
 *
 *   pack(save, duel, ids, date)   progress  -> JSON text for the file
 *   unpack(text, ids)             JSON text -> { ok: true, data } or { ok: false, error }
 *   merge(save, duel, data)       both      -> the better result of each virus
 *
 * What the file looks like:
 *   {
 *     "format": "capsid-lockdown-save",
 *     "version": 1,
 *     "savedAt": "2026-12-23",
 *     "tutorialDone": true,
 *     "stars": { "noro": 3, "tmv": 2 },
 *     "duel": { "best": 1, "plays": 4, "wins": 1 }
 *   }
 *
 * No DOM needed: runs in the browser (window.CapsidSave) and in Node.
 */
(function (root, factory) {
  if (typeof module === 'object' && module.exports) module.exports = factory();
  else root.CapsidSave = factory();
})(typeof self !== 'undefined' ? self : this, function () {
  'use strict';

  const FORMAT = 'capsid-lockdown-save', VERSION = 1;
  const MAX_CHARS = 20000;          // a real file has fewer than 1000 characters
  const MAX_STARS = 3, MAX_ROUNDS = 1e6;

  const isObject = (x) => !!x && typeof x === 'object' && !Array.isArray(x);
  const has = (o, k) => Object.prototype.hasOwnProperty.call(o, k);
  const whole = (x, max) => Number.isInteger(x) && x >= 0 && x <= max;

  // progress -> JSON text. ids: the ids of the twelve viruses, in order.
  function pack(save, duel, ids, date) {
    const stars = {};
    for (const id of ids) if (save.stars[id]) stars[id] = save.stars[id];
    return JSON.stringify({
      format: FORMAT, version: VERSION, savedAt: date,
      tutorialDone: !!save.coach, stars,
      duel: { best: duel.best, plays: duel.plays, wins: duel.wins },
    }, null, 2) + '\n';
  }

  // JSON text -> checked data. A file can be broken or edited by hand, so every
  // value is checked before the game uses it. One bad value refuses the file.
  function unpack(text, ids) {
    const no = (error) => ({ ok: false, error });
    if (typeof text !== 'string' || text.length > MAX_CHARS) return no('size');
    let raw;
    try { raw = JSON.parse(text.replace(/^\uFEFF/, '')); } catch (e) { return no('json'); }
    if (!isObject(raw) || raw.format !== FORMAT) return no('format');
    if (raw.version !== VERSION) return no('version');

    if (!isObject(raw.stars)) return no('data');
    const stars = {};
    for (const id of ids) {         // only ids the game knows are read
      if (!has(raw.stars, id)) continue;
      if (!whole(raw.stars[id], MAX_STARS)) return no('data');
      if (raw.stars[id]) stars[id] = raw.stars[id];
    }

    const d = has(raw, 'duel') ? raw.duel : { best: 0, plays: 0, wins: 0 };
    if (!isObject(d) || !whole(d.best, MAX_STARS) || !whole(d.plays, MAX_ROUNDS) || !whole(d.wins, d.plays)) return no('data');
    return { ok: true, data: { stars, coach: raw.tutorialDone === true, duel: { best: d.best, plays: d.plays, wins: d.wins } } };
  }

  // Keep the better result of each virus, so an old file never removes stars.
  // Returns new objects; save and duel are not changed.
  function merge(save, duel, data) {
    const stars = Object.assign({}, save.stars);
    let improved = 0;
    for (const id of Object.keys(data.stars)) {
      if (data.stars[id] > (stars[id] || 0)) { stars[id] = data.stars[id]; improved++; }
    }
    return {
      stars, improved, coach: !!(save.coach || data.coach),
      duel: {
        best: Math.max(duel.best, data.duel.best),
        plays: Math.max(duel.plays, data.duel.plays),
        wins: Math.max(duel.wins, data.duel.wins),
      },
    };
  }

  return { FORMAT, VERSION, MAX_CHARS, pack, unpack, merge };
});
