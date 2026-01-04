package com.syrstore.buds3prosamsung;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.HashSet;
import java.util.Set;

public class BootReceiver extends BroadcastReceiver {
    private static final String KEY_AUTHORIZED_DEVICES = "authorized_devices";
    private static final String PREFS_NAME = "SYR_PREFS";

    public void onReceive(Context context, Intent intent) {
        BluetoothDevice bluetoothDevice;
        if (intent != null && intent.getAction() != null && (bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")) != null) {
            Set<String> stringSet = context.getSharedPreferences(PREFS_NAME, 0).getStringSet(KEY_AUTHORIZED_DEVICES, new HashSet());
            String action = intent.getAction();
            if ("android.bluetooth.device.action.ACL_CONNECTED".equals(action) && stringSet.contains(bluetoothDevice.getAddress())) {
                Intent intent2 = new Intent(context, MainActivity.class);
                intent2.putExtra("auto_popup", true);
                intent2.addFlags(805306368);
                context.startActivity(intent2);
            }
            if ("android.bluetooth.device.action.ACL_DISCONNECTED".equals(action) && stringSet.contains(bluetoothDevice.getAddress())) {
                context.sendBroadcast(new Intent("com.syrstore.CLOSE_POPUP"));
            }
        }
    }
}
