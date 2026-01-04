package com.syrstore.buds3prosamsung;

import I.g;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.s;
import androidx.appcompat.widget.SwitchCompat;
import g.C0438l;

public class WearableActivity extends C0438l {
    private static final String KEY_DECISION_IS_YES = "decision_is_yes";
    private static final String KEY_NOISE_MODE = "noise_mode";
    private static final String KEY_ONLY_AUTHORIZED_DEVICE = "only_authorized_mac";
    private static final String KEY_TOUCH_CONTROLS = "touch_controls";
    private static final String KEY_VOICE_DETECTION = "voice_detection";
    private static final String PREFS_BUDS = "BudsPrefs";
    private static final String PREFS_NAME = "SYR_PREFS";
    private BluetoothAdapter bluetoothAdapter;
    private ImageView iconAdaptable;
    private ImageView iconAmbient;
    private ImageView iconCancel;
    private ImageView iconOff;
    private LinearLayout optionAdaptable;
    private LinearLayout optionAmbient;
    private LinearLayout optionCancel;
    private LinearLayout optionOff;
    private SwitchCompat switchTouch;
    private SwitchCompat switchVoice;
    private TextView textAdaptable;
    private TextView textAmbient;
    private TextView textCancel;
    private TextView textOff;

    private void initializeUI() {
        this.optionCancel = (LinearLayout) findViewById(R.id.option_cancel);
        this.optionOff = (LinearLayout) findViewById(R.id.option_off);
        this.optionAmbient = (LinearLayout) findViewById(R.id.option_ambient);
        this.iconCancel = (ImageView) findViewById(R.id.icon_cancel);
        this.iconOff = (ImageView) findViewById(R.id.icon_off);
        this.iconAmbient = (ImageView) findViewById(R.id.icon_ambient);
        this.textCancel = (TextView) findViewById(R.id.text_cancel);
        this.textOff = (TextView) findViewById(R.id.text_off);
        this.textAmbient = (TextView) findViewById(R.id.text_ambient);
        this.switchVoice = (SwitchCompat) findViewById(R.id.switch_voice);
        this.switchTouch = (SwitchCompat) findViewById(R.id.switch_touch);
        this.optionAdaptable = (LinearLayout) findViewById(R.id.option_adaptable);
        this.iconAdaptable = (ImageView) findViewById(R.id.icon_adaptable);
        this.textAdaptable = (TextView) findViewById(R.id.text_adaptable);
    }

    private boolean isAuthorizedAndConnected() {
        boolean z2;
        BluetoothAdapter bluetoothAdapter2 = this.bluetoothAdapter;
        if (bluetoothAdapter2 != null && bluetoothAdapter2.isEnabled()) {
            SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, 0);
            boolean z3 = sharedPreferences.getBoolean(KEY_DECISION_IS_YES, false);
            String string = sharedPreferences.getString(KEY_ONLY_AUTHORIZED_DEVICE, (String) null);
            if (!z3 || string == null || g.a(this, "android.permission.BLUETOOTH_CONNECT") != 0) {
                return false;
            }
            for (BluetoothDevice next : this.bluetoothAdapter.getBondedDevices()) {
                try {
                    z2 = ((Boolean) next.getClass().getMethod("isConnected", new Class[0]).invoke(next, new Object[0])).booleanValue();
                } catch (Exception unused) {
                    z2 = false;
                }
                if (z2 && next.getAddress().equalsIgnoreCase(string)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setupNavigation$6(View view) {
        startActivity(new Intent(this, SettingsActivity.class));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setupNavigation$7(View view) {
        startActivity(new Intent(this, FindBudsActivity.class));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setupNavigation$8(View view) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.samsung.com/pe/audio-sound/galaxy-buds/galaxy-buds2-pro-bora-purple-sm-r510nlvalta/")));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setupNoiseControls$0(SharedPreferences sharedPreferences, View view) {
        setNoiseMode("cancel");
        playBeep("cancel");
        sharedPreferences.edit().putString(KEY_NOISE_MODE, "cancel").apply();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setupNoiseControls$1(SharedPreferences sharedPreferences, View view) {
        setNoiseMode("off");
        playBeep("off");
        sharedPreferences.edit().putString(KEY_NOISE_MODE, "off").apply();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setupNoiseControls$2(SharedPreferences sharedPreferences, View view) {
        setNoiseMode("ambient");
        playBeep("ambient");
        sharedPreferences.edit().putString(KEY_NOISE_MODE, "ambient").apply();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setupNoiseControls$3(SharedPreferences sharedPreferences, View view) {
        setNoiseMode("adaptable");
        playBeep("adaptable");
        sharedPreferences.edit().putString(KEY_NOISE_MODE, "adaptable").apply();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setupSwitches$4(SharedPreferences sharedPreferences, CompoundButton compoundButton, boolean z2) {
        String str;
        sharedPreferences.edit().putBoolean(KEY_VOICE_DETECTION, z2).apply();
        if (z2) {
            str = "activada";
        } else {
            str = "desactivada";
        }
        Toast.makeText(this, "Detección de voz ".concat(str), 0).show();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setupSwitches$5(SharedPreferences sharedPreferences, CompoundButton compoundButton, boolean z2) {
        String str;
        sharedPreferences.edit().putBoolean(KEY_TOUCH_CONTROLS, z2).apply();
        if (z2) {
            str = "activados";
        } else {
            str = "desactivados";
        }
        Toast.makeText(this, "Controles táctiles ".concat(str), 0).show();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, android.media.MediaPlayer$OnCompletionListener] */
    private void playBeep(String str) {
        int i2;
        str.getClass();
        char c3 = 65535;
        switch (str.hashCode()) {
            case -1831924868:
                if (str.equals("adaptable")) {
                    c3 = 0;
                    break;
                }
                break;
            case -1367724422:
                if (str.equals("cancel")) {
                    c3 = 1;
                    break;
                }
                break;
            case -892145000:
                if (str.equals("ambient")) {
                    c3 = 2;
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                i2 = R.raw.noise_adaptable;
                break;
            case 1:
                i2 = R.raw.noise_cancel;
                break;
            case 2:
                i2 = R.raw.noise_ambient;
                break;
            default:
                i2 = R.raw.noise_off;
                break;
        }
        MediaPlayer create = MediaPlayer.create(this, i2);
        create.setOnCompletionListener(new Object());
        create.start();
    }

    private void resetNoiseOptions() {
        int parseColor = Color.parseColor("#B0BEC5");
        this.iconCancel.setColorFilter(parseColor);
        this.iconOff.setColorFilter(parseColor);
        this.iconAmbient.setColorFilter(parseColor);
        this.iconAdaptable.setColorFilter(parseColor);
        this.textAdaptable.setTextColor(parseColor);
        this.textAdaptable.setTypeface((Typeface) null, 0);
        this.textCancel.setTextColor(parseColor);
        this.textCancel.setTypeface((Typeface) null, 0);
        this.textOff.setTextColor(parseColor);
        this.textOff.setTypeface((Typeface) null, 0);
        this.textAmbient.setTextColor(parseColor);
        this.textAmbient.setTypeface((Typeface) null, 0);
    }

    private void setNoiseMode(String str) {
        resetNoiseOptions();
        int parseColor = Color.parseColor("#1C74E8");
        str.getClass();
        char c3 = 65535;
        switch (str.hashCode()) {
            case -1831924868:
                if (str.equals("adaptable")) {
                    c3 = 0;
                    break;
                }
                break;
            case -1367724422:
                if (str.equals("cancel")) {
                    c3 = 1;
                    break;
                }
                break;
            case -892145000:
                if (str.equals("ambient")) {
                    c3 = 2;
                    break;
                }
                break;
            case 109935:
                if (str.equals("off")) {
                    c3 = 3;
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                this.iconAdaptable.setColorFilter(parseColor);
                this.textAdaptable.setTextColor(parseColor);
                this.textAdaptable.setTypeface((Typeface) null, 1);
                return;
            case 1:
                this.iconCancel.setColorFilter(parseColor);
                this.textCancel.setTextColor(parseColor);
                this.textCancel.setTypeface((Typeface) null, 1);
                return;
            case 2:
                this.iconAmbient.setColorFilter(parseColor);
                this.textAmbient.setTextColor(parseColor);
                this.textAmbient.setTypeface((Typeface) null, 1);
                return;
            case 3:
                this.iconOff.setColorFilter(parseColor);
                this.textOff.setTextColor(parseColor);
                this.textOff.setTypeface((Typeface) null, 1);
                return;
            default:
                return;
        }
    }

    private void setupBackHandler() {
        getOnBackPressedDispatcher().addCallback(this, new s(true) {
            public void handleOnBackPressed() {
                WearableActivity.this.finishAffinity();
            }
        });
    }

    private void setupNavigation() {
        findViewById(R.id.ajustes_layout).setOnClickListener(new k(this, 0));
        findViewById(R.id.localizar_layout).setOnClickListener(new k(this, 1));
        findViewById(R.id.tips_layout).setOnClickListener(new k(this, 2));
    }

    private void setupNoiseControls() {
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_BUDS, 0);
        setNoiseMode(sharedPreferences.getString(KEY_NOISE_MODE, "off"));
        this.optionCancel.setOnClickListener(new i(this, sharedPreferences, 0));
        this.optionOff.setOnClickListener(new i(this, sharedPreferences, 1));
        this.optionAmbient.setOnClickListener(new i(this, sharedPreferences, 2));
        this.optionAdaptable.setOnClickListener(new i(this, sharedPreferences, 3));
    }

    private void setupSwitches() {
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_BUDS, 0);
        this.switchVoice.setChecked(sharedPreferences.getBoolean(KEY_VOICE_DETECTION, false));
        this.switchTouch.setChecked(sharedPreferences.getBoolean(KEY_TOUCH_CONTROLS, false));
        this.switchVoice.setOnCheckedChangeListener(new j(this, sharedPreferences, 0));
        this.switchTouch.setOnCheckedChangeListener(new j(this, sharedPreferences, 1));
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        if (!isAuthorizedAndConnected()) {
            Toast.makeText(this, "Auricular no autorizado o desconectado.", 1).show();
            finish();
            return;
        }
        setContentView(R.layout.activity_wearable);
        initializeUI();
        setupNoiseControls();
        setupSwitches();
        setupNavigation();
        setupBackHandler();
    }

    public void onResume() {
        super.onResume();
        if (!isAuthorizedAndConnected()) {
            Toast.makeText(this, "Auricular desconectado.", 0).show();
            finish();
        }
    }
}
