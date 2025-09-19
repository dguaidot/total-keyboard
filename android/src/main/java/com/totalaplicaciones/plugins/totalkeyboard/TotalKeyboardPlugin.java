package com.totalaplicaciones.plugins.totalkeyboard;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.ActivityCallback;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "TotalKeyboard")
public class TotalKeyboardPlugin extends Plugin {

    public static TotalKeyboardPlugin instance;

    @Override
    public void load() {
        instance = this;
    }

    @PluginMethod
    public void showKeyboard(PluginCall call) {
        Intent intent = new Intent(getContext(), KeyboardActivity.class);
        // Usamos el método oficial de Capacitor para iniciar una actividad y esperar su resultado.
        // "onKeyboardClosed" es el nombre del método que se llamará cuando el teclado se cierre.
        startActivityForResult(call, intent, "onKeyboardClosed");
    }

    /**
     * Notifica a los listeners de JavaScript que el texto ha cambiado.
     */
    public void notifyTextChange(String newText) {
        JSObject data = new JSObject();
        data.put("currentText", newText);
        notifyListeners("textDidChange", data, true);
    }

    /**
     * Notifica a los listeners de JavaScript sobre la altura del teclado.
     */
    public void notifyKeyboardSize(int height) {
        JSObject data = new JSObject();
        data.put("keyboardHeight", height);
        notifyListeners("keyboardSizeChange", data, true);
    }

    /**
     * Este método es llamado automáticamente por Capacitor cuando la KeyboardActivity se cierra.
     */
    @ActivityCallback
    private void onKeyboardClosed(PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }
        // Notificamos a React que el teclado se ha cerrado.
        notifyListeners("keyboardDidHide", new JSObject(), true);
        // Resolvemos la promesa original de showKeyboard(), indicando que el proceso ha terminado.
        call.resolve();
    }
}