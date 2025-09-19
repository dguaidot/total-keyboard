package com.totalaplicaciones.plugins.totalkeyboard;

import android.app.Activity;
import android.inputmethodservice.Keyboard;
import android.inputmethodservice.KeyboardView;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;

public class KeyboardActivity extends AppCompatActivity implements KeyboardView.OnKeyboardActionListener {

    private KeyboardView keyboardView;
    private Keyboard keyboardLetras;
    private Keyboard keyboardNumeros;
    private boolean isCaps = false;
    private StringBuilder typedText = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_keyboard);

        // --- LÓGICA DE POSICIONAMIENTO CORREGIDA ---
        // Aplicamos los ajustes a la ventana DESPUÉS de establecer el contenido.
        Window window = getWindow();
        if (window != null) {
            // Anclamos la ventana en la parte inferior.
            window.setGravity(Gravity.BOTTOM);
            // Hacemos que la ventana ocupe todo el ancho y se ajuste a la altura del teclado.
            window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        }
        // --- FIN DE LA CORRECCIÓN ---

        keyboardView = findViewById(R.id.keyboardView);
        keyboardLetras = new Keyboard(this, R.xml.keyboard_letras);
        keyboardNumeros = new Keyboard(this, R.xml.keyboard_numeros);

        keyboardView.setKeyboard(keyboardLetras);
        keyboardView.setOnKeyboardActionListener(this);
        keyboardView.setPreviewEnabled(false);

        keyboardView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                keyboardView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                float density = getResources().getDisplayMetrics().density;
                int heightInDp = (int)(keyboardView.getHeight() / density);

                if (TotalKeyboardPlugin.instance != null) {
                    TotalKeyboardPlugin.instance.notifyKeyboardSize(heightInDp);
                }
            }
        });
    }

    @Override
    public void finish() {
        if (TotalKeyboardPlugin.instance != null) {
            TotalKeyboardPlugin.instance.notifyKeyboardSize(0);
        }
        setResult(Activity.RESULT_OK);
        super.finish();
        // La animación de salida está definida en el tema, pero la dejamos aquí por si acaso.
        overridePendingTransition(0, R.anim.slide_out_bottom);
    }

    // El método onKey y el resto se mantienen exactamente iguales.
    @Override
    public void onKey(int primaryCode, int[] keyCodes) {
        switch (primaryCode) {
            case Keyboard.KEYCODE_DELETE:
                if (typedText.length() > 0) {
                    typedText.setLength(typedText.length() - 1);
                }
                break;
            case Keyboard.KEYCODE_DONE:
                finish();
                return;
            case -1: // Shift
                isCaps = !isCaps;
                keyboardLetras.setShifted(isCaps);
                keyboardView.invalidateAllKeys();
                return;
            case -101: // a Números
                keyboardView.setKeyboard(keyboardNumeros);
                return;
            case -103: // a Letras
                keyboardView.setKeyboard(keyboardLetras);
                return;
            default:
                char code = (char) primaryCode;
                if (Character.isLetter(code) && isCaps) {
                    code = Character.toUpperCase(code);
                }
                typedText.append(code);
        }
        if (TotalKeyboardPlugin.instance != null) {
            TotalKeyboardPlugin.instance.notifyTextChange(typedText.toString());
        }
    }

    @Override public void onPress(int primaryCode) { }
    @Override public void onRelease(int primaryCode) { }
    @Override public void onText(CharSequence text) { }
    @Override public void swipeLeft() { }
    @Override public void swipeRight() { }
    @Override public void swipeDown() { }
    @Override public void swipeUp() { }
}