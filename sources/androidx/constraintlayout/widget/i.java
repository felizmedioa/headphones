package androidx.constraintlayout.widget;

import I.c;
import android.content.Context;
import java.io.Writer;
import java.util.HashMap;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public Writer f2860a;

    /* renamed from: b  reason: collision with root package name */
    public Context f2861b;

    /* renamed from: c  reason: collision with root package name */
    public int f2862c;

    /* renamed from: d  reason: collision with root package name */
    public HashMap f2863d;

    public final String a(int i2) {
        String str;
        HashMap hashMap = this.f2863d;
        if (hashMap.containsKey(Integer.valueOf(i2))) {
            return c.m(new StringBuilder("@+id/"), (String) hashMap.get(Integer.valueOf(i2)), "");
        }
        if (i2 == 0) {
            return "parent";
        }
        if (i2 != -1) {
            try {
                str = this.f2861b.getResources().getResourceEntryName(i2);
            } catch (Exception unused) {
                StringBuilder sb = new StringBuilder("unknown");
                int i3 = this.f2862c + 1;
                this.f2862c = i3;
                sb.append(i3);
                str = sb.toString();
            }
        } else {
            StringBuilder sb2 = new StringBuilder("unknown");
            int i4 = this.f2862c + 1;
            this.f2862c = i4;
            sb2.append(i4);
            str = sb2.toString();
        }
        hashMap.put(Integer.valueOf(i2), str);
        return "@+id/" + str + "";
    }

    public final void b(int i2, String str) {
        if (i2 != -5) {
            Writer writer = this.f2860a;
            if (i2 == -2) {
                writer.write("\n       " + str + "=\"wrap_content\"");
            } else if (i2 == -1) {
                writer.write("\n       " + str + "=\"match_parent\"");
            } else {
                writer.write("\n       " + str + "=\"" + i2 + "dp\"");
            }
        }
    }

    public final void c(String str, boolean z2, boolean z3) {
        if (z2 != z3) {
            this.f2860a.write("\n       " + str + "=\"" + z2 + "dp\"");
        }
    }

    public final void d(String str, int i2, int i3) {
        if (i2 != i3) {
            this.f2860a.write("\n       " + str + "=\"" + i2 + "dp\"");
        }
    }

    public final void e(String str, int i2, String[] strArr, int i3) {
        if (i2 != i3) {
            StringBuilder sb = new StringBuilder("\n       ");
            sb.append(str);
            sb.append("=\"");
            this.f2860a.write(c.m(sb, strArr[i2], "\""));
        }
    }

    public final void f(int i2, String str) {
        if (i2 != 0 && i2 != -1) {
            this.f2860a.write("\n       " + str + "=\"" + i2 + "\"\n");
        }
    }

    public final void g(String str, float f2, float f3) {
        if (f2 != f3) {
            String concat = "\n       ".concat(str);
            Writer writer = this.f2860a;
            writer.write(concat);
            writer.write("=\"" + f2 + "\"");
        }
    }

    public final void h(String str, String str2) {
        if (str2 != null && !str2.equals((Object) null)) {
            String concat = "\n       ".concat(str);
            Writer writer = this.f2860a;
            writer.write(concat);
            writer.write("=\"" + str2 + "\"");
        }
    }

    public final void i(int i2, String str) {
        if (i2 != -1) {
            String concat = "\n       ".concat(str);
            Writer writer = this.f2860a;
            writer.write(concat);
            writer.write("=\"" + a(i2) + "\"");
        }
    }
}
