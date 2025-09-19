import type { PluginListenerHandle } from '@capacitor/core';

export interface TotalKeyboardPlugin {
  /**
   * Muestra el teclado nativo.
   * La promesa se resuelve cuando el teclado se cierra.
   */
  showKeyboard(): Promise<void>;

  /**
   * Escucha los cambios en el texto del teclado.
   */
  addListener(
    eventName: 'textDidChange',
    listenerFunc: (data: { currentText: string }) => void,
  ): Promise<PluginListenerHandle> & PluginListenerHandle;

  /**
   * Escucha cuando el teclado se ha cerrado.
   */
  addListener(
    eventName: 'keyboardDidHide',
    listenerFunc: () => void,
  ): Promise<PluginListenerHandle> & PluginListenerHandle;

  /**
   * Escucha los cambios en el tamaño/visibilidad del teclado.
   */
  addListener(
    eventName: 'keyboardSizeChange',
    listenerFunc: (data: { keyboardHeight: number }) => void,
  ): Promise<PluginListenerHandle> & PluginListenerHandle;
}