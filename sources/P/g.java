package P;

import J.b;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    public static final c f1351a = new Object();

    /* JADX WARNING: type inference failed for: r9v0, types: [P.o[], android.database.Cursor] */
    public static n a(Context context, h hVar) {
        ? r9;
        d dVar;
        int i2;
        int i3;
        Uri withAppendedId;
        int i4;
        boolean z2;
        Context context2 = context;
        h hVar2 = hVar;
        PackageManager packageManager = context2.getPackageManager();
        Resources resources = context2.getResources();
        String str = hVar2.f1352a;
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (resolveContentProvider != null) {
            String str2 = resolveContentProvider.packageName;
            String str3 = hVar2.f1353b;
            if (str2.equals(str3)) {
                Signature[] signatureArr = packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature byteArray : signatureArr) {
                    arrayList.add(byteArray.toByteArray());
                }
                c cVar = f1351a;
                Collections.sort(arrayList, cVar);
                List list = hVar2.f1355d;
                if (list == null) {
                    list = b.j(resources, hVar2.f1356e);
                }
                int i5 = 0;
                loop1:
                while (true) {
                    r9 = 0;
                    if (i5 >= list.size()) {
                        resolveContentProvider = r9;
                        break;
                    }
                    ArrayList arrayList2 = new ArrayList((Collection) list.get(i5));
                    Collections.sort(arrayList2, cVar);
                    if (arrayList.size() == arrayList2.size()) {
                        int i6 = 0;
                        while (i6 < arrayList.size()) {
                            if (Arrays.equals((byte[]) arrayList.get(i6), (byte[]) arrayList2.get(i6))) {
                                i6++;
                            }
                        }
                        break loop1;
                    }
                    i5++;
                }
                if (resolveContentProvider == null) {
                    return new n(1, r9);
                }
                String str4 = resolveContentProvider.authority;
                ArrayList arrayList3 = new ArrayList();
                Uri build = new Uri.Builder().scheme("content").authority(str4).build();
                Uri build2 = new Uri.Builder().scheme("content").authority(str4).appendPath("file").build();
                if (Build.VERSION.SDK_INT < 24) {
                    dVar = new e(context2, build);
                } else {
                    dVar = new f(context2, build);
                }
                try {
                    Cursor a3 = dVar.a(build, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, new String[]{hVar2.f1354c});
                    if (a3 != null && a3.getCount() > 0) {
                        int columnIndex = a3.getColumnIndex("result_code");
                        arrayList3 = new ArrayList();
                        int columnIndex2 = a3.getColumnIndex("_id");
                        int columnIndex3 = a3.getColumnIndex("file_id");
                        int columnIndex4 = a3.getColumnIndex("font_ttc_index");
                        int columnIndex5 = a3.getColumnIndex("font_weight");
                        int columnIndex6 = a3.getColumnIndex("font_italic");
                        while (a3.moveToNext()) {
                            if (columnIndex != -1) {
                                i2 = a3.getInt(columnIndex);
                            } else {
                                i2 = 0;
                            }
                            if (columnIndex4 != -1) {
                                i3 = a3.getInt(columnIndex4);
                            } else {
                                i3 = 0;
                            }
                            if (columnIndex3 == -1) {
                                withAppendedId = ContentUris.withAppendedId(build, a3.getLong(columnIndex2));
                            } else {
                                withAppendedId = ContentUris.withAppendedId(build2, a3.getLong(columnIndex3));
                            }
                            Uri uri = withAppendedId;
                            if (columnIndex5 != -1) {
                                i4 = a3.getInt(columnIndex5);
                            } else {
                                i4 = 400;
                            }
                            if (columnIndex6 == -1 || a3.getInt(columnIndex6) != 1) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            arrayList3.add(new o(uri, i3, i4, z2, i2));
                        }
                    }
                    if (a3 != null) {
                        a3.close();
                    }
                    dVar.close();
                    return new n(0, (o[]) arrayList3.toArray(new o[0]));
                } catch (Throwable th) {
                    if (r9 != 0) {
                        r9.close();
                    }
                    dVar.close();
                    throw th;
                }
            } else {
                throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str3);
            }
        } else {
            throw new PackageManager.NameNotFoundException("No package found for authority: ".concat(str));
        }
    }
}
