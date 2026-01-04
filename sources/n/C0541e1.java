package n;

import J.j;
import J.r;
import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Movie;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import java.io.InputStream;

/* renamed from: n.e1  reason: case insensitive filesystem */
public class C0541e1 extends Resources {

    /* renamed from: a  reason: collision with root package name */
    public final Resources f6131a;

    public C0541e1(Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f6131a = resources;
    }

    public final Drawable a(int i2) {
        return super.getDrawable(i2);
    }

    public final XmlResourceParser getAnimation(int i2) {
        return this.f6131a.getAnimation(i2);
    }

    public final boolean getBoolean(int i2) {
        return this.f6131a.getBoolean(i2);
    }

    public final int getColor(int i2) {
        return this.f6131a.getColor(i2);
    }

    public final ColorStateList getColorStateList(int i2) {
        return this.f6131a.getColorStateList(i2);
    }

    public final Configuration getConfiguration() {
        return this.f6131a.getConfiguration();
    }

    public final float getDimension(int i2) {
        return this.f6131a.getDimension(i2);
    }

    public final int getDimensionPixelOffset(int i2) {
        return this.f6131a.getDimensionPixelOffset(i2);
    }

    public final int getDimensionPixelSize(int i2) {
        return this.f6131a.getDimensionPixelSize(i2);
    }

    public final DisplayMetrics getDisplayMetrics() {
        return this.f6131a.getDisplayMetrics();
    }

    public Drawable getDrawable(int i2) {
        return this.f6131a.getDrawable(i2);
    }

    public final Drawable getDrawableForDensity(int i2, int i3) {
        ThreadLocal threadLocal = r.f1163a;
        return j.b(this.f6131a, i2, i3, (Resources.Theme) null);
    }

    public final float getFraction(int i2, int i3, int i4) {
        return this.f6131a.getFraction(i2, i3, i4);
    }

    public final int getIdentifier(String str, String str2, String str3) {
        return this.f6131a.getIdentifier(str, str2, str3);
    }

    public final int[] getIntArray(int i2) {
        return this.f6131a.getIntArray(i2);
    }

    public final int getInteger(int i2) {
        return this.f6131a.getInteger(i2);
    }

    public final XmlResourceParser getLayout(int i2) {
        return this.f6131a.getLayout(i2);
    }

    public final Movie getMovie(int i2) {
        return this.f6131a.getMovie(i2);
    }

    public final String getQuantityString(int i2, int i3, Object... objArr) {
        return this.f6131a.getQuantityString(i2, i3, objArr);
    }

    public final CharSequence getQuantityText(int i2, int i3) {
        return this.f6131a.getQuantityText(i2, i3);
    }

    public final String getResourceEntryName(int i2) {
        return this.f6131a.getResourceEntryName(i2);
    }

    public final String getResourceName(int i2) {
        return this.f6131a.getResourceName(i2);
    }

    public final String getResourcePackageName(int i2) {
        return this.f6131a.getResourcePackageName(i2);
    }

    public final String getResourceTypeName(int i2) {
        return this.f6131a.getResourceTypeName(i2);
    }

    public final String getString(int i2) {
        return this.f6131a.getString(i2);
    }

    public final String[] getStringArray(int i2) {
        return this.f6131a.getStringArray(i2);
    }

    public final CharSequence getText(int i2) {
        return this.f6131a.getText(i2);
    }

    public final CharSequence[] getTextArray(int i2) {
        return this.f6131a.getTextArray(i2);
    }

    public void getValue(int i2, TypedValue typedValue, boolean z2) {
        this.f6131a.getValue(i2, typedValue, z2);
    }

    public void getValueForDensity(int i2, int i3, TypedValue typedValue, boolean z2) {
        this.f6131a.getValueForDensity(i2, i3, typedValue, z2);
    }

    public final XmlResourceParser getXml(int i2) {
        return this.f6131a.getXml(i2);
    }

    public final TypedArray obtainAttributes(AttributeSet attributeSet, int[] iArr) {
        return this.f6131a.obtainAttributes(attributeSet, iArr);
    }

    public final TypedArray obtainTypedArray(int i2) {
        return this.f6131a.obtainTypedArray(i2);
    }

    public final InputStream openRawResource(int i2) {
        return this.f6131a.openRawResource(i2);
    }

    public final AssetFileDescriptor openRawResourceFd(int i2) {
        return this.f6131a.openRawResourceFd(i2);
    }

    public void parseBundleExtra(String str, AttributeSet attributeSet, Bundle bundle) {
        this.f6131a.parseBundleExtra(str, attributeSet, bundle);
    }

    public void parseBundleExtras(XmlResourceParser xmlResourceParser, Bundle bundle) {
        this.f6131a.parseBundleExtras(xmlResourceParser, bundle);
    }

    public void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        super.updateConfiguration(configuration, displayMetrics);
        Resources resources = this.f6131a;
        if (resources != null) {
            resources.updateConfiguration(configuration, displayMetrics);
        }
    }

    public final Drawable getDrawable(int i2, Resources.Theme theme) {
        ThreadLocal threadLocal = r.f1163a;
        return j.a(this.f6131a, i2, theme);
    }

    public final String getQuantityString(int i2, int i3) {
        return this.f6131a.getQuantityString(i2, i3);
    }

    public final String getString(int i2, Object... objArr) {
        return this.f6131a.getString(i2, objArr);
    }

    public final CharSequence getText(int i2, CharSequence charSequence) {
        return this.f6131a.getText(i2, charSequence);
    }

    public void getValue(String str, TypedValue typedValue, boolean z2) {
        this.f6131a.getValue(str, typedValue, z2);
    }

    public final InputStream openRawResource(int i2, TypedValue typedValue) {
        return this.f6131a.openRawResource(i2, typedValue);
    }

    public final Drawable getDrawableForDensity(int i2, int i3, Resources.Theme theme) {
        ThreadLocal threadLocal = r.f1163a;
        return j.b(this.f6131a, i2, i3, theme);
    }
}
