import { WebPlugin } from '@capacitor/core';
import type { TotalKeyboardPlugin } from './definitions';

export class TotalKeyboardWeb 
  extends WebPlugin 
  implements TotalKeyboardPlugin {

  async showKeyboard(): Promise<void> {
    console.warn('El plugin TotalKeyboard no está implementado en la web.');
    return Promise.resolve();
  }
}