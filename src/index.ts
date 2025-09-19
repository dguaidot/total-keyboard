import { registerPlugin } from '@capacitor/core';

import type { TotalKeyboardPlugin } from './definitions';

const TotalKeyboardPlugin = registerPlugin<TotalKeyboardPlugin>('TotalKeyboardPlugin', {
  web: () => import('./web').then((m) => new m.TotalKeyboardWeb()),});

export * from './definitions';
export { TotalKeyboardPlugin };
