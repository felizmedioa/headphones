package com.syrstore.buds3prosamsung;

import A1.C0016a;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioGroup;
import g.C0438l;

public class SettingsActivity extends C0438l {
    private static final String PREFS_NAME = "EqPrefs";
    private static final String PREF_EQ_SELECTION = "eq_selection_key";
    private Button btnBack;
    private RadioGroup eqOptions;

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int getRadioButtonIdFromValue(java.lang.String r3) {
        /*
            r2 = this;
            r3.getClass()
            r0 = -1
            int r1 = r3.hashCode()
            switch(r1) {
                case -1039745817: goto L_0x0044;
                case -865597868: goto L_0x0039;
                case 3016415: goto L_0x002e;
                case 3535914: goto L_0x0023;
                case 94746189: goto L_0x0018;
                case 2124767295: goto L_0x000d;
                default: goto L_0x000b;
            }
        L_0x000b:
            r3 = -1
            goto L_0x004e
        L_0x000d:
            java.lang.String r1 = "dynamic"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0016
            goto L_0x000b
        L_0x0016:
            r3 = 5
            goto L_0x004e
        L_0x0018:
            java.lang.String r1 = "clear"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0021
            goto L_0x000b
        L_0x0021:
            r3 = 4
            goto L_0x004e
        L_0x0023:
            java.lang.String r1 = "soft"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x002c
            goto L_0x000b
        L_0x002c:
            r3 = 3
            goto L_0x004e
        L_0x002e:
            java.lang.String r1 = "bass"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0037
            goto L_0x000b
        L_0x0037:
            r3 = 2
            goto L_0x004e
        L_0x0039:
            java.lang.String r1 = "treble"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0042
            goto L_0x000b
        L_0x0042:
            r3 = 1
            goto L_0x004e
        L_0x0044:
            java.lang.String r1 = "normal"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x004d
            goto L_0x000b
        L_0x004d:
            r3 = 0
        L_0x004e:
            switch(r3) {
                case 0: goto L_0x0061;
                case 1: goto L_0x005e;
                case 2: goto L_0x005b;
                case 3: goto L_0x0058;
                case 4: goto L_0x0055;
                case 5: goto L_0x0052;
                default: goto L_0x0051;
            }
        L_0x0051:
            return r0
        L_0x0052:
            int r3 = com.syrstore.buds3prosamsung.R.id.eq_dynamic
            return r3
        L_0x0055:
            int r3 = com.syrstore.buds3prosamsung.R.id.eq_clear
            return r3
        L_0x0058:
            int r3 = com.syrstore.buds3prosamsung.R.id.eq_soft
            return r3
        L_0x005b:
            int r3 = com.syrstore.buds3prosamsung.R.id.eq_bass
            return r3
        L_0x005e:
            int r3 = com.syrstore.buds3prosamsung.R.id.eq_treble
            return r3
        L_0x0061:
            int r3 = com.syrstore.buds3prosamsung.R.id.eq_normal
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.syrstore.buds3prosamsung.SettingsActivity.getRadioButtonIdFromValue(java.lang.String):int");
    }

    private String getValueFromRadioButtonId(int i2) {
        if (i2 == R.id.eq_normal) {
            return "normal";
        }
        if (i2 == R.id.eq_bass) {
            return "bass";
        }
        if (i2 == R.id.eq_soft) {
            return "soft";
        }
        if (i2 == R.id.eq_dynamic) {
            return "dynamic";
        }
        if (i2 == R.id.eq_clear) {
            return "clear";
        }
        if (i2 == R.id.eq_treble) {
            return "treble";
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(SharedPreferences sharedPreferences, RadioGroup radioGroup, int i2) {
        String str;
        if (i2 == R.id.eq_normal) {
            str = "normal";
        } else if (i2 == R.id.eq_bass) {
            str = "bass";
        } else if (i2 == R.id.eq_soft) {
            str = "soft";
        } else if (i2 == R.id.eq_dynamic) {
            str = "dynamic";
        } else if (i2 == R.id.eq_clear) {
            str = "clear";
        } else if (i2 == R.id.eq_treble) {
            str = "treble";
        } else {
            str = "beep";
        }
        playEqSound(str);
        sharedPreferences.edit().putInt(PREF_EQ_SELECTION, i2).apply();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, android.media.MediaPlayer$OnCompletionListener] */
    private void playEqSound(String str) {
        int i2;
        str.getClass();
        char c3 = 65535;
        switch (str.hashCode()) {
            case -1039745817:
                if (str.equals("normal")) {
                    c3 = 0;
                    break;
                }
                break;
            case -865597868:
                if (str.equals("treble")) {
                    c3 = 1;
                    break;
                }
                break;
            case 3016415:
                if (str.equals("bass")) {
                    c3 = 2;
                    break;
                }
                break;
            case 3535914:
                if (str.equals("soft")) {
                    c3 = 3;
                    break;
                }
                break;
            case 94746189:
                if (str.equals("clear")) {
                    c3 = 4;
                    break;
                }
                break;
            case 2124767295:
                if (str.equals("dynamic")) {
                    c3 = 5;
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                i2 = R.raw.eq_normal;
                break;
            case 1:
                i2 = R.raw.eq_treble;
                break;
            case 2:
                i2 = R.raw.eq_bass;
                break;
            case 3:
                i2 = R.raw.eq_soft;
                break;
            case 4:
                i2 = R.raw.eq_clear;
                break;
            case 5:
                i2 = R.raw.eq_dynamic;
                break;
            default:
                i2 = R.raw.beep_sound;
                break;
        }
        MediaPlayer create = MediaPlayer.create(this, i2);
        create.setOnCompletionListener(new Object());
        create.start();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_settings);
        ((ImageView) findViewById(R.id.back_arrow)).setOnClickListener(new C0016a(6, this));
        this.eqOptions = (RadioGroup) findViewById(R.id.eq_options);
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, 0);
        int i2 = sharedPreferences.getInt(PREF_EQ_SELECTION, -1);
        if (i2 != -1) {
            this.eqOptions.check(i2);
        }
        this.eqOptions.setOnCheckedChangeListener(new h(this, sharedPreferences));
    }
}
