package g;

import U0.d;
import Y1.H;
import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.fragment.app.C0275o;
import java.util.Calendar;

public final class I extends C0275o {

    /* renamed from: c  reason: collision with root package name */
    public final d f5268c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ M f5269d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public I(M m2, d dVar) {
        super(m2);
        this.f5269d = m2;
        this.f5268c = dVar;
    }

    public final IntentFilter e() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_TICK");
        return intentFilter;
    }

    /* JADX WARNING: type inference failed for: r3v12, types: [g.Z, java.lang.Object] */
    public final int f() {
        boolean z2;
        Location location;
        long j2;
        Location location2;
        d dVar = this.f5268c;
        a0 a0Var = (a0) dVar.f1754c;
        if (a0Var.f5373b > System.currentTimeMillis()) {
            z2 = a0Var.f5372a;
        } else {
            Context context = (Context) dVar.f1752a;
            int b3 = H.b(context, "android.permission.ACCESS_COARSE_LOCATION");
            Location location3 = null;
            LocationManager locationManager = (LocationManager) dVar.f1753b;
            if (b3 == 0) {
                try {
                    if (locationManager.isProviderEnabled("network")) {
                        location2 = locationManager.getLastKnownLocation("network");
                        location = location2;
                    }
                } catch (Exception e2) {
                    Log.d("TwilightManager", "Failed to get last known location", e2);
                }
                location2 = null;
                location = location2;
            } else {
                location = null;
            }
            if (H.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                try {
                    if (locationManager.isProviderEnabled("gps")) {
                        location3 = locationManager.getLastKnownLocation("gps");
                    }
                } catch (Exception e3) {
                    Log.d("TwilightManager", "Failed to get last known location", e3);
                }
            }
            if (location3 == null || location == null ? location3 != null : location3.getTime() > location.getTime()) {
                location = location3;
            }
            z2 = false;
            if (location != null) {
                long currentTimeMillis = System.currentTimeMillis();
                if (Z.f5367d == null) {
                    Z.f5367d = new Object();
                }
                Z z3 = Z.f5367d;
                z3.calculateTwilight(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                Z z4 = z3;
                z4.calculateTwilight(currentTimeMillis, location.getLatitude(), location.getLongitude());
                Z z5 = z4;
                if (z5.f5370c == 1) {
                    z2 = true;
                }
                long j3 = z5.f5369b;
                long j4 = j3;
                long j5 = z5.f5368a;
                z5.calculateTwilight(86400000 + currentTimeMillis, location.getLatitude(), location.getLongitude());
                long j6 = z5.f5369b;
                if (j4 == -1 || j5 == -1) {
                    j2 = currentTimeMillis + 43200000;
                } else {
                    if (currentTimeMillis <= j5) {
                        if (currentTimeMillis > j4) {
                            j6 = j5;
                        } else {
                            j6 = j4;
                        }
                    }
                    j2 = j6 + 60000;
                }
                a0Var.f5372a = z2;
                a0Var.f5373b = j2;
            } else {
                Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                int i2 = Calendar.getInstance().get(11);
                if (i2 < 6 || i2 >= 22) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            return 2;
        }
        return 1;
    }

    public void onChange() {
        this.f5269d.i(true, true);
    }
}
