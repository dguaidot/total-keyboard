# @total-aplicaciones/total-keyboard

Un plugin de teclado personalizado para aplicaciones de Capacitor.

## Install

```bash
npm install @total-aplicaciones/total-keyboard
npx cap sync
```

## API

<docgen-index>

* [`showKeyboard()`](#showkeyboard)
* [`addListener('textDidChange', ...)`](#addlistenertextdidchange-)
* [`addListener('keyboardDidHide', ...)`](#addlistenerkeyboarddidhide-)
* [`addListener('keyboardSizeChange', ...)`](#addlistenerkeyboardsizechange-)
* [Interfaces](#interfaces)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### showKeyboard()

```typescript
showKeyboard() => Promise<void>
```

Muestra el teclado nativo.
La promesa se resuelve cuando el teclado se cierra.

--------------------


### addListener('textDidChange', ...)

```typescript
addListener(eventName: 'textDidChange', listenerFunc: (data: { currentText: string; }) => void) => Promise<PluginListenerHandle> & PluginListenerHandle
```

Escucha los cambios en el texto del teclado.

| Param              | Type                                                     |
| ------------------ | -------------------------------------------------------- |
| **`eventName`**    | <code>'textDidChange'</code>                             |
| **`listenerFunc`** | <code>(data: { currentText: string; }) =&gt; void</code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt; & <a href="#pluginlistenerhandle">PluginListenerHandle</a></code>

--------------------


### addListener('keyboardDidHide', ...)

```typescript
addListener(eventName: 'keyboardDidHide', listenerFunc: () => void) => Promise<PluginListenerHandle> & PluginListenerHandle
```

Escucha cuando el teclado se ha cerrado.

| Param              | Type                           |
| ------------------ | ------------------------------ |
| **`eventName`**    | <code>'keyboardDidHide'</code> |
| **`listenerFunc`** | <code>() =&gt; void</code>     |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt; & <a href="#pluginlistenerhandle">PluginListenerHandle</a></code>

--------------------


### addListener('keyboardSizeChange', ...)

```typescript
addListener(eventName: 'keyboardSizeChange', listenerFunc: (data: { keyboardHeight: number; }) => void) => Promise<PluginListenerHandle> & PluginListenerHandle
```

Escucha los cambios en el tamaño/visibilidad del teclado.

| Param              | Type                                                        |
| ------------------ | ----------------------------------------------------------- |
| **`eventName`**    | <code>'keyboardSizeChange'</code>                           |
| **`listenerFunc`** | <code>(data: { keyboardHeight: number; }) =&gt; void</code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt; & <a href="#pluginlistenerhandle">PluginListenerHandle</a></code>

--------------------


### Interfaces


#### PluginListenerHandle

| Prop         | Type                                      |
| ------------ | ----------------------------------------- |
| **`remove`** | <code>() =&gt; Promise&lt;void&gt;</code> |

</docgen-api>
