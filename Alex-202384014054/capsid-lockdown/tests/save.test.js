// Alex 202384014054
'use strict';
// The progress file: what is exported can be imported again, a broken file is
// refused, and an old file never removes stars.
const test = require('node:test');
const assert = require('node:assert');
const Save = require('../js/save.js');
const IDS = require('../js/viruses.js').LIST.map((v) => v.id);

const NO_DUEL = { best: 0, plays: 0, wins: 0 };
const fileWith = (change) => {
  const o = JSON.parse(Save.pack({ stars: { noro: 2 }, coach: true }, { best: 1, plays: 4, wins: 2 }, IDS, '2026-12-23'));
  return JSON.stringify(Object.assign(o, change));
};
const errorOf = (text) => { const r = Save.unpack(text, IDS); return r.ok ? null : r.error; };

test('export then import gives the same progress back', () => {
  const save = { stars: { noro: 3, tmv: 1, herpes: 2 }, coach: true }, duel = { best: 2, plays: 9, wins: 3 };
  const r = Save.unpack(Save.pack(save, duel, IDS, '2026-12-23'), IDS);
  assert.deepStrictEqual(r, { ok: true, data: { stars: save.stars, coach: true, duel } });
});

test('a new player can export and import too', () => {
  const r = Save.unpack(Save.pack({ stars: {}, coach: false }, NO_DUEL, IDS, '2026-12-23'), IDS);
  assert.deepStrictEqual(r, { ok: true, data: { stars: {}, coach: false, duel: NO_DUEL } });
});

test('the file is plain JSON with a format name, a version and a date', () => {
  const o = JSON.parse(Save.pack({ stars: { noro: 3 }, coach: false }, NO_DUEL, IDS, '2026-12-23'));
  assert.deepStrictEqual(Object.keys(o), ['format', 'version', 'savedAt', 'tutorialDone', 'stars', 'duel']);
  assert.strictEqual(o.format, 'capsid-lockdown-save');
  assert.strictEqual(o.version, 1);
  assert.strictEqual(o.savedAt, '2026-12-23');
});

test('broken files and files from somewhere else are refused, with the reason', () => {
  assert.strictEqual(errorOf(''), 'json');
  assert.strictEqual(errorOf('{"format": "capsid-lock'), 'json', 'cut off in the middle');
  assert.strictEqual(errorOf('null'), 'format');
  assert.strictEqual(errorOf('[]'), 'format');
  assert.strictEqual(errorOf('{"stars": {"noro": 3}}'), 'format');
  assert.strictEqual(errorOf(fileWith({ version: 2 })), 'version');
  assert.strictEqual(errorOf(' '.repeat(Save.MAX_CHARS + 1)), 'size');
});

test('impossible values are refused', () => {
  for (const bad of [4, -1, 1.5, '3', null, true]) assert.strictEqual(errorOf(fileWith({ stars: { noro: bad } })), 'data', String(bad));
  for (const bad of [null, [], 'noro']) assert.strictEqual(errorOf(fileWith({ stars: bad })), 'data');
  assert.strictEqual(errorOf(fileWith({ duel: { best: 9, plays: 1, wins: 1 } })), 'data');
  assert.strictEqual(errorOf(fileWith({ duel: { best: 1, plays: 1, wins: 2 } })), 'data', 'more wins than rounds');
  assert.strictEqual(errorOf(fileWith({ duel: null })), 'data');
});

test('names the game does not know are left out', () => {
  const r = Save.unpack('{"format":"capsid-lockdown-save","version":1,"stars":{"noro":1,"dragon":3,"__proto__":{"tmv":3}}}', IDS);
  assert.deepStrictEqual(r.data.stars, { noro: 1 });
  assert.deepStrictEqual(r.data.duel, NO_DUEL);
});

test('importing keeps the better result of each virus', () => {
  const save = { stars: { noro: 3, tmv: 1 }, coach: false }, duel = { best: 2, plays: 5, wins: 2 };
  const m = Save.merge(save, duel, { stars: { noro: 1, tmv: 2, hpv: 1 }, coach: true, duel: { best: 1, plays: 8, wins: 1 } });
  assert.deepStrictEqual(m.stars, { noro: 3, tmv: 2, hpv: 1 });
  assert.strictEqual(m.improved, 2);
  assert.strictEqual(m.coach, true);
  assert.deepStrictEqual(m.duel, { best: 2, plays: 8, wins: 2 });
  assert.deepStrictEqual(save.stars, { noro: 3, tmv: 1 }, 'the input is not changed');
});
