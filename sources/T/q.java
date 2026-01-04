package T;

import android.annotation.SuppressLint;
import android.os.Parcelable;
import android.view.View;
import android.view.accessibility.AccessibilityRecord;

public class q {

    /* renamed from: a  reason: collision with root package name */
    public final AccessibilityRecord f1718a;

    @Deprecated
    public q(Object obj) {
        this.f1718a = (AccessibilityRecord) obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        AccessibilityRecord accessibilityRecord = this.f1718a;
        if (accessibilityRecord != null) {
            return accessibilityRecord.equals(qVar.f1718a);
        }
        if (qVar.f1718a == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        AccessibilityRecord accessibilityRecord = this.f1718a;
        if (accessibilityRecord == null) {
            return 0;
        }
        return accessibilityRecord.hashCode();
    }

    @Deprecated
    public void recycle() {
        this.f1718a.recycle();
    }

    @Deprecated
    public void setAddedCount(int i2) {
        this.f1718a.setAddedCount(i2);
    }

    @Deprecated
    public void setBeforeText(CharSequence charSequence) {
        this.f1718a.setBeforeText(charSequence);
    }

    @Deprecated
    public void setChecked(boolean z2) {
        this.f1718a.setChecked(z2);
    }

    @Deprecated
    public void setClassName(CharSequence charSequence) {
        this.f1718a.setClassName(charSequence);
    }

    @Deprecated
    public void setContentDescription(CharSequence charSequence) {
        this.f1718a.setContentDescription(charSequence);
    }

    @Deprecated
    public void setCurrentItemIndex(int i2) {
        this.f1718a.setCurrentItemIndex(i2);
    }

    @Deprecated
    public void setEnabled(boolean z2) {
        this.f1718a.setEnabled(z2);
    }

    @Deprecated
    public void setFromIndex(int i2) {
        this.f1718a.setFromIndex(i2);
    }

    @Deprecated
    public void setFullScreen(boolean z2) {
        this.f1718a.setFullScreen(z2);
    }

    @Deprecated
    public void setItemCount(int i2) {
        this.f1718a.setItemCount(i2);
    }

    @Deprecated
    public void setMaxScrollX(int i2) {
        setMaxScrollX(this.f1718a, i2);
    }

    @Deprecated
    public void setMaxScrollY(int i2) {
        setMaxScrollY(this.f1718a, i2);
    }

    @Deprecated
    public void setParcelableData(Parcelable parcelable) {
        this.f1718a.setParcelableData(parcelable);
    }

    @Deprecated
    public void setPassword(boolean z2) {
        this.f1718a.setPassword(z2);
    }

    @Deprecated
    public void setRemovedCount(int i2) {
        this.f1718a.setRemovedCount(i2);
    }

    @Deprecated
    public void setScrollX(int i2) {
        this.f1718a.setScrollX(i2);
    }

    @Deprecated
    public void setScrollY(int i2) {
        this.f1718a.setScrollY(i2);
    }

    @Deprecated
    public void setScrollable(boolean z2) {
        this.f1718a.setScrollable(z2);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    @Deprecated
    public void setSource(View view) {
        this.f1718a.setSource(view);
    }

    @Deprecated
    public void setToIndex(int i2) {
        this.f1718a.setToIndex(i2);
    }

    public static void setMaxScrollX(AccessibilityRecord accessibilityRecord, int i2) {
        accessibilityRecord.setMaxScrollX(i2);
    }

    public static void setMaxScrollY(AccessibilityRecord accessibilityRecord, int i2) {
        accessibilityRecord.setMaxScrollY(i2);
    }

    @Deprecated
    public void setSource(View view, int i2) {
        setSource(this.f1718a, view, i2);
    }

    public static void setSource(AccessibilityRecord accessibilityRecord, View view, int i2) {
        accessibilityRecord.setSource(view, i2);
    }
}
