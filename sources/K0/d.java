package k0;

import androidx.profileinstaller.ProfileInstallReceiver;

public final class d implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProfileInstallReceiver f5599a;

    public d(ProfileInstallReceiver profileInstallReceiver) {
        this.f5599a = profileInstallReceiver;
    }

    public void onDiagnosticReceived(int i2, Object obj) {
        h.f5601b.onDiagnosticReceived(i2, obj);
    }

    public void onResultReceived(int i2, Object obj) {
        h.f5601b.onResultReceived(i2, obj);
        this.f5599a.setResultCode(i2);
    }
}
