package com.syrstore.buds3prosamsung;

import A1.G;
import H.C0090i;
import I.g;
import L0.d;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import c.C0349a;
import c.C0351c;
import com.bumptech.glide.c;
import com.bumptech.glide.n;
import com.bumptech.glide.r;
import com.google.android.material.bottomsheet.e;
import d.C0385c;
import g.C0438l;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends C0438l {
    private static final String KEY_DECISION_IS_YES = "decision_is_yes";
    private static final String KEY_DECISION_MADE = "decision_made";
    private static final String KEY_DEVICE_ID = "device_id";
    private static final String KEY_ONLY_AUTHORIZED_DEVICE = "only_authorized_mac";
    private static final String PREFS_NAME = "SYR_PREFS";
    private static final int REQUEST_BLUETOOTH_PERMISSIONS = 1001;
    private BluetoothAdapter bluetoothAdapter;
    private final C0351c bluetoothEnableLauncher = registerForActivityResult(new C0385c(), new G(3));
    private final BroadcastReceiver bluetoothReceiver = new BroadcastReceiver() {
        public void onReceive(Context context, Intent intent) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            if (bluetoothDevice != null) {
                SharedPreferences sharedPreferences = MainActivity.this.getSharedPreferences(MainActivity.PREFS_NAME, 0);
                boolean z2 = sharedPreferences.getBoolean(MainActivity.KEY_DECISION_MADE, false);
                boolean z3 = sharedPreferences.getBoolean(MainActivity.KEY_DECISION_IS_YES, false);
                String string = sharedPreferences.getString(MainActivity.KEY_ONLY_AUTHORIZED_DEVICE, (String) null);
                if ("android.bluetooth.device.action.ACL_CONNECTED".equals(intent.getAction())) {
                    if (z3 && bluetoothDevice.getAddress().equalsIgnoreCase(string)) {
                        MainActivity.this.showPopupIfConnected();
                    } else if (!z2) {
                        MainActivity.this.showAuthorizationDialog(bluetoothDevice);
                    } else {
                        Toast.makeText(context, "Este auricular no está autorizado", 0).show();
                    }
                }
                if ("android.bluetooth.device.action.ACL_DISCONNECTED".equals(intent.getAction()) && MainActivity.this.currentPopupDialog != null && MainActivity.this.currentPopupDialog.isShowing()) {
                    MainActivity.this.currentPopupDialog.dismiss();
                }
            }
        }
    };
    private Runnable connectionMonitorRunnable;
    /* access modifiers changed from: private */
    public e currentPopupDialog;
    private final Handler handler = new Handler();

    private void checkAlreadyConnectedDevice() {
        showPopupIfConnected();
    }

    private BluetoothDevice getConnectedAuthorizedDevice() {
        BluetoothAdapter bluetoothAdapter2 = this.bluetoothAdapter;
        if (bluetoothAdapter2 != null && bluetoothAdapter2.isEnabled()) {
            SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, 0);
            boolean z2 = sharedPreferences.getBoolean(KEY_DECISION_IS_YES, false);
            String string = sharedPreferences.getString(KEY_ONLY_AUTHORIZED_DEVICE, (String) null);
            if (!z2 || string == null || g.a(this, "android.permission.BLUETOOTH_CONNECT") != 0) {
                return null;
            }
            for (BluetoothDevice next : this.bluetoothAdapter.getBondedDevices()) {
                try {
                    if (((Boolean) next.getClass().getMethod("isConnected", new Class[0]).invoke(next, new Object[0])).booleanValue() && next.getAddress().equalsIgnoreCase(string)) {
                        return next;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showAuthorizationDialog$1(String str, SharedPreferences sharedPreferences, BluetoothDevice bluetoothDevice, e eVar) {
        str.getClass();
        char c3 = 65535;
        switch (str.hashCode()) {
            case -1623592364:
                if (str.equals("ACTIVACION_OK")) {
                    c3 = 0;
                    break;
                }
                break;
            case -1434508259:
                if (str.equals("CODIGO_YA_USADO")) {
                    c3 = 1;
                    break;
                }
                break;
            case -878390210:
                if (str.equals("CODIGO_INVALIDO")) {
                    c3 = 2;
                    break;
                }
                break;
            case 1180037196:
                if (str.equals("YA_ACTIVADO_ESTE_DISPOSITIVO")) {
                    c3 = 3;
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
            case 3:
                sharedPreferences.edit().putBoolean(KEY_DECISION_MADE, true).putBoolean(KEY_DECISION_IS_YES, true).putString(KEY_ONLY_AUTHORIZED_DEVICE, bluetoothDevice.getAddress()).apply();
                eVar.dismiss();
                showPopupIfConnected();
                return;
            case 1:
                Toast.makeText(this, "Este código ya fue usado.", 1).show();
                return;
            case 2:
                Toast.makeText(this, "Código inválido.", 1).show();
                return;
            default:
                Toast.makeText(this, "Error inesperado.", 0).show();
                return;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showAuthorizationDialog$2() {
        Toast.makeText(this, "Error de red.", 0).show();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showAuthorizationDialog$3(String str, SharedPreferences sharedPreferences, BluetoothDevice bluetoothDevice, e eVar) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestMethod("GET");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            try {
                runOnUiThread(new a(this, readLine, sharedPreferences, bluetoothDevice, eVar, 0));
            } catch (Exception unused) {
                runOnUiThread(new b(this, 0));
            }
        } catch (Exception unused2) {
            runOnUiThread(new b(this, 0));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showAuthorizationDialog$4(EditText editText, SharedPreferences sharedPreferences, BluetoothDevice bluetoothDevice, e eVar, View view) {
        String trim = editText.getText().toString().trim();
        if (trim.isEmpty()) {
            Toast.makeText(this, "Ingresa tu código", 0).show();
            return;
        }
        String string = Settings.Secure.getString(getContentResolver(), "android_id");
        new Thread(new a(this, "https://script.google.com/macros/s/AKfycbwmplmX6Bpx2sVo1hSAqD7mxwiTGu9gzbXM4ZkZh8ntDrQEOyUEZM4JUG1jvftkZCiYew/exec?codigo=" + trim + "&device=" + string, sharedPreferences, bluetoothDevice, eVar, 1)).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showAuthorizationDialog$5(SharedPreferences sharedPreferences, e eVar, View view) {
        sharedPreferences.edit().putBoolean(KEY_DECISION_MADE, true).putBoolean(KEY_DECISION_IS_YES, false).apply();
        eVar.dismiss();
        startActivity(new Intent(this, InvalidBudsActivity.class));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showAuthorizationDialog$6(e eVar, SharedPreferences sharedPreferences, BluetoothDevice bluetoothDevice, View view) {
        eVar.dismiss();
        View inflate = getLayoutInflater().inflate(R.layout.dialog_validacion_codigo, (ViewGroup) null);
        e eVar2 = new e(this, R.style.TransparentBottomSheet);
        eVar2.setContentView(inflate);
        eVar2.setCancelable(false);
        eVar2.show();
        SharedPreferences sharedPreferences2 = sharedPreferences;
        ((Button) inflate.findViewById(R.id.btn_validar_codigo)).setOnClickListener(new f(this, (EditText) inflate.findViewById(R.id.input_codigo), sharedPreferences2, bluetoothDevice, eVar2));
        ((Button) inflate.findViewById(R.id.btn_no_codigo)).setOnClickListener(new d(this, sharedPreferences2, eVar2, 1));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showAuthorizationDialog$7(SharedPreferences sharedPreferences, e eVar, View view) {
        sharedPreferences.edit().putBoolean(KEY_DECISION_MADE, true).putBoolean(KEY_DECISION_IS_YES, false).apply();
        eVar.dismiss();
        startActivity(new Intent(this, InvalidBudsActivity.class));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showPopupIfConnected$8(View view) {
        e eVar = this.currentPopupDialog;
        if (eVar != null && eVar.isShowing()) {
            this.currentPopupDialog.dismiss();
        }
        if (getConnectedAuthorizedDevice() != null) {
            startActivity(new Intent(this, WearableActivity.class));
        } else {
            Toast.makeText(this, "El auricular se ha desconectado.", 0).show();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showPopupIfConnected$9(View view) {
        e eVar = this.currentPopupDialog;
        if (eVar != null && eVar.isShowing()) {
            this.currentPopupDialog.dismiss();
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        intent.setFlags(268435456);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$startConnectionMonitor$10() {
        e eVar;
        if (getConnectedAuthorizedDevice() != null && ((eVar = this.currentPopupDialog) == null || !eVar.isShowing())) {
            showPopupIfConnected();
        }
        this.handler.postDelayed(this.connectionMonitorRunnable, 1000);
    }

    private void requestBluetoothPermissions() {
        if (Build.VERSION.SDK_INT >= 31) {
            if (g.a(this, "android.permission.BLUETOOTH_CONNECT") != 0 || g.a(this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
                C0090i.requestPermissions(this, new String[]{"android.permission.BLUETOOTH_CONNECT", "android.permission.ACCESS_FINE_LOCATION"}, REQUEST_BLUETOOTH_PERMISSIONS);
            }
        } else if (g.a(this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            C0090i.requestPermissions(this, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, REQUEST_BLUETOOTH_PERMISSIONS);
        }
    }

    /* access modifiers changed from: private */
    public void showAuthorizationDialog(BluetoothDevice bluetoothDevice) {
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, 0);
        if (!sharedPreferences.getBoolean(KEY_DECISION_MADE, false)) {
            View inflate = getLayoutInflater().inflate(R.layout.dialog_warning_syr, (ViewGroup) null);
            e eVar = new e(this, R.style.TransparentBottomSheet);
            eVar.setContentView(inflate);
            eVar.setCancelable(false);
            eVar.show();
            ((Button) inflate.findViewById(R.id.btn_yes_syr)).setOnClickListener(new c(this, eVar, sharedPreferences, bluetoothDevice));
            ((Button) inflate.findViewById(R.id.btn_no_syr)).setOnClickListener(new d(this, sharedPreferences, eVar, 0));
        }
    }

    /* access modifiers changed from: private */
    public void showPopupIfConnected() {
        if (getConnectedAuthorizedDevice() != null) {
            View inflate = getLayoutInflater().inflate(R.layout.popup_buds, (ViewGroup) findViewById(16908290), false);
            e eVar = new e(this, R.style.TransparentBottomSheet);
            this.currentPopupDialog = eVar;
            eVar.setContentView(inflate);
            r c3 = c.a(this).f4153f.c(this);
            c3.getClass();
            Context context = c3.f4297b;
            new n(c3.f4296a, c3, d.class, context).a(r.f4295m).y(Integer.valueOf(R.drawable.buds3_popup)).x((ImageView) inflate.findViewById(R.id.buds_image));
            this.currentPopupDialog.show();
            ((Button) inflate.findViewById(R.id.btn_continue)).setOnClickListener(new e(this, 0));
            ((Button) inflate.findViewById(R.id.btn_close)).setOnClickListener(new e(this, 1));
        }
    }

    private void startConnectionMonitor() {
        b bVar = new b(this, 1);
        this.connectionMonitorRunnable = bVar;
        this.handler.post(bVar);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!getPackageName().startsWith("com.syrstore")) {
            Toast.makeText(this, "Versión no oficial", 1).show();
            finish();
            return;
        }
        setContentView(R.layout.activity_main);
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, 0);
        String string = sharedPreferences.getString(KEY_DEVICE_ID, (String) null);
        String string2 = Settings.Secure.getString(getContentResolver(), "android_id");
        if (string == null) {
            sharedPreferences.edit().putString(KEY_DEVICE_ID, string2).apply();
        } else if (!string.equals(string2)) {
            Toast.makeText(this, "Este APK no está autorizado para este dispositivo.", 1).show();
            finish();
            return;
        }
        boolean z2 = sharedPreferences.getBoolean(KEY_DECISION_MADE, false);
        boolean z3 = sharedPreferences.getBoolean(KEY_DECISION_IS_YES, false);
        if (!z2 || z3) {
            requestBluetoothPermissions();
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            this.bluetoothAdapter = defaultAdapter;
            if (defaultAdapter == null) {
                Toast.makeText(this, "Este dispositivo no tiene Bluetooth", 0).show();
                return;
            }
            if (!defaultAdapter.isEnabled()) {
                this.bluetoothEnableLauncher.launch(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
            registerReceiver(this.bluetoothReceiver, intentFilter);
            if (getIntent().getBooleanExtra("auto_popup", false)) {
                showPopupIfConnected();
            }
            checkAlreadyConnectedDevice();
            return;
        }
        startActivity(new Intent(this, InvalidBudsActivity.class));
        finish();
    }

    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.bluetoothReceiver);
        this.handler.removeCallbacks(this.connectionMonitorRunnable);
    }

    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent.getBooleanExtra("auto_popup", false)) {
            showPopupIfConnected();
        }
    }

    public void onPause() {
        super.onPause();
        this.handler.removeCallbacks(this.connectionMonitorRunnable);
    }

    public void onResume() {
        super.onResume();
        startConnectionMonitor();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(C0349a aVar) {
    }
}
