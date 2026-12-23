// Alex 202384014054
'use strict';
// Readable text: no text is smaller than 12px, and every text colour has
// enough contrast on the dark background. 4.5 : 1 is the level the web
// accessibility guidelines (WCAG 2, level AA) ask for normal text.
const test = require('node:test');
const assert = require('node:assert');
const fs = require('fs');
const path = require('path');

const ROOT = path.join(__dirname, '..');
const css = fs.readFileSync(path.join(ROOT, 'css/style.css'), 'utf8').replace(/\/\*[\s\S]*?\*\//g, '');
const BACKGROUND = '#222223';         // the lightest colour of the page background

function luminance(hex) {
  const h = hex.length === 4 ? hex.slice(1).replace(/./g, '$&$&') : hex.slice(1, 7);
  const [r, g, b] = [0, 2, 4].map((i) => parseInt(h.slice(i, i + 2), 16) / 255).map((c) => (c <= 0.03928 ? c / 12.92 : ((c + 0.055) / 1.055) ** 2.4));
  return 0.2126 * r + 0.7152 * g + 0.0722 * b;
}
function contrast(a, b) {
  const [hi, lo] = [luminance(a), luminance(b)].sort((x, y) => y - x);
  return (hi + 0.05) / (lo + 0.05);
}

test('the contrast formula is right for black, white and a known grey', () => {
  assert.strictEqual(Math.round(contrast('#000', '#ffffff')), 21);
  assert.ok(Math.abs(contrast('#767676', '#fff') - 4.54) < 0.01);
});

test('no text is smaller than 12px', () => {
  let checked = 0;
  for (const m of css.matchAll(/[{;\s](font(?:-size)?):\s*([^;}]+)/g)) {
    for (const px of m[2].matchAll(/([\d.]+)px/g)) { checked++; assert.ok(+px[1] >= 12, m[0].trim()); }
  }
  assert.ok(checked > 50, 'found the font sizes: ' + checked);
});

test('every text colour is readable on the background', () => {
  for (const name of ['ink', 'soft', 'faint', 'data', 'bright', 'mint', 'hot', 'gold']) {
    const hex = new RegExp('--' + name + ':\\s*(#[0-9a-f]{6})').exec(css)[1];
    assert.ok(contrast(hex, BACKGROUND) >= 4.5, '--' + name + ' ' + contrast(hex, BACKGROUND).toFixed(2));
  }
  // rules that set their own background (such as a green button with dark text) are left out
  for (const m of css.matchAll(/([^{}]+)\{([^{}]*)\}/g)) {
    if (/background:\s*(?!none)/.test(m[2])) continue;
    const c = /(?:^|[;\s])color:\s*(#[0-9a-f]{3,6})\b/.exec(m[2]);
    if (c) assert.ok(contrast(c[1], BACKGROUND) >= 4.5, m[1].trim() + ' ' + c[1] + ' ' + contrast(c[1], BACKGROUND).toFixed(2));
  }
});

test('marks that are switched off (empty stars, unused misses) can still be seen', () => {
  const off = /--off:\s*(#[0-9a-f]{6})/.exec(css)[1];
  assert.ok(contrast(off, BACKGROUND) >= 3, contrast(off, BACKGROUND).toFixed(2));
});

test('virus names are never cut off with dots', () => {
  const rule = /#grid \.cell \.name \{([^}]*)\}/.exec(css)[1];
  assert.ok(!/ellipsis|nowrap/.test(rule), rule);
});
