package K;

import J.g;
import J.h;
import P.o;
import Y1.H;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.io.InputStream;

public class n extends H {
    public static Font Q(FontFamily fontFamily, int i2) {
        int i3;
        int i4;
        if ((i2 & 1) != 0) {
            i3 = 700;
        } else {
            i3 = 400;
        }
        if ((i2 & 2) != 0) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        FontStyle fontStyle = new FontStyle(i3, i4);
        Font font = fontFamily.getFont(0);
        int R2 = R(fontStyle, font.getStyle());
        for (int i5 = 1; i5 < fontFamily.getSize(); i5++) {
            Font font2 = fontFamily.getFont(i5);
            int R3 = R(fontStyle, font2.getStyle());
            if (R3 < R2) {
                font = font2;
                R2 = R3;
            }
        }
        return font;
    }

    public static int R(FontStyle fontStyle, FontStyle fontStyle2) {
        int i2;
        int abs = Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100;
        if (fontStyle.getSlant() == fontStyle2.getSlant()) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        return abs + i2;
    }

    public final Typeface h(Context context, g gVar, Resources resources, int i2) {
        try {
            FontFamily.Builder builder = null;
            for (h hVar : gVar.f1144a) {
                try {
                    Font build = new Font.Builder(resources, hVar.f1150f).setWeight(hVar.f1146b).setSlant(hVar.f1147c ? 1 : 0).setTtcIndex(hVar.f1149e).setFontVariationSettings(hVar.f1148d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(Q(build2, i2).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    public final Typeface i(Context context, o[] oVarArr, int i2) {
        ParcelFileDescriptor openFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (o oVar : oVarArr) {
                try {
                    openFileDescriptor = contentResolver.openFileDescriptor(oVar.f1373a, "r", (CancellationSignal) null);
                    if (openFileDescriptor != null) {
                        Font build = new Font.Builder(openFileDescriptor).setWeight(oVar.f1375c).setSlant(oVar.f1376d ? 1 : 0).setTtcIndex(oVar.f1374b).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(build);
                        } else {
                            builder.addFont(build);
                        }
                    } else if (openFileDescriptor == null) {
                    }
                    openFileDescriptor.close();
                } catch (IOException unused) {
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            }
            if (builder != null) {
                FontFamily build2 = builder.build();
                return new Typeface.CustomFallbackBuilder(build2).setStyle(Q(build2, i2).getStyle()).build();
            }
        } catch (Exception unused2) {
        }
        return null;
        throw th;
    }

    public final Typeface j(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    public final Typeface k(Context context, Resources resources, int i2, String str, int i3) {
        try {
            Font build = new Font.Builder(resources, i2).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    public final o n(int i2, o[] oVarArr) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
