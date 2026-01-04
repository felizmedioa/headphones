package androidx.constraintlayout.widget;

import I.c;
import android.content.Context;
import java.io.Writer;
import java.util.HashMap;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public Writer f2856a;

    /* renamed from: b  reason: collision with root package name */
    public Context f2857b;

    /* renamed from: c  reason: collision with root package name */
    public int f2858c;

    /* renamed from: d  reason: collision with root package name */
    public HashMap f2859d;

    public final String a(int i2) {
        String str;
        HashMap hashMap = this.f2859d;
        if (hashMap.containsKey(Integer.valueOf(i2))) {
            return c.m(new StringBuilder("'"), (String) hashMap.get(Integer.valueOf(i2)), "'");
        }
        if (i2 == 0) {
            return "'parent'";
        }
        if (i2 != -1) {
            try {
                str = this.f2857b.getResources().getResourceEntryName(i2);
            } catch (Exception unused) {
                StringBuilder sb = new StringBuilder("unknown");
                int i3 = this.f2858c + 1;
                this.f2858c = i3;
                sb.append(i3);
                str = sb.toString();
            }
        } else {
            StringBuilder sb2 = new StringBuilder("unknown");
            int i4 = this.f2858c + 1;
            this.f2858c = i4;
            sb2.append(i4);
            str = sb2.toString();
        }
        hashMap.put(Integer.valueOf(i2), str);
        return "'" + str + "'";
    }

    public final void b(int i2, String str, String str2, int i3) {
        if (i2 != -1) {
            String concat = "       ".concat(str);
            Writer writer = this.f2856a;
            writer.write(concat);
            writer.write(":[");
            writer.write(a(i2));
            writer.write(" , ");
            writer.write(str2);
            if (i3 != 0) {
                writer.write(" , " + i3);
            }
            writer.write("],\n");
        }
    }

    public final void c(String str, int i2, int i3, float f2, int i4, int i5) {
        Writer writer = this.f2856a;
        if (i2 == 0) {
            if (i5 == -1 && i4 == -1) {
                if (i3 == 1) {
                    writer.write("       " + str + ": '???????????',\n");
                } else if (i3 == 2) {
                    writer.write("       " + str + ": '" + f2 + "%',\n");
                }
            } else if (i3 == 0) {
                writer.write("       " + str + ": {'spread' ," + i4 + ", " + i5 + "}\n");
            } else if (i3 == 1) {
                writer.write("       " + str + ": {'wrap' ," + i4 + ", " + i5 + "}\n");
            } else if (i3 == 2) {
                writer.write("       " + str + ": {'" + f2 + "'% ," + i4 + ", " + i5 + "}\n");
            }
        } else if (i2 == -2) {
            writer.write("       " + str + ": 'wrap'\n");
        } else if (i2 == -1) {
            writer.write("       " + str + ": 'parent'\n");
        } else {
            writer.write("       " + str + ": " + i2 + ",\n");
        }
    }

    public final void d(int i2, String str) {
        if (i2 != 0 && i2 != -1) {
            String concat = "       ".concat(str);
            Writer writer = this.f2856a;
            writer.write(concat);
            writer.write(":");
            writer.write(", " + i2);
            writer.write("\n");
        }
    }

    public final void e(String str, float f2) {
        if (f2 != -1.0f) {
            String concat = "       ".concat(str);
            Writer writer = this.f2856a;
            writer.write(concat);
            writer.write(": " + f2);
            writer.write(",\n");
        }
    }

    public final void f(String str, String str2) {
        if (str2 != null) {
            String concat = "       ".concat(str);
            Writer writer = this.f2856a;
            writer.write(concat);
            writer.write(":");
            writer.write(", ".concat(str2));
            writer.write("\n");
        }
    }

    public final void g(String str, float f2) {
        if (f2 != 0.5f) {
            String concat = "       ".concat(str);
            Writer writer = this.f2856a;
            writer.write(concat);
            writer.write(": " + f2);
            writer.write(",\n");
        }
    }
}
