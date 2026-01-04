package u;

import java.util.ArrayList;

public class g {

    /* renamed from: a  reason: collision with root package name */
    public long f6962a;

    /* renamed from: b  reason: collision with root package name */
    public long f6963b;

    /* renamed from: c  reason: collision with root package name */
    public long f6964c;

    /* renamed from: d  reason: collision with root package name */
    public long f6965d;

    /* renamed from: e  reason: collision with root package name */
    public long f6966e;

    /* renamed from: f  reason: collision with root package name */
    public long f6967f;

    /* renamed from: g  reason: collision with root package name */
    public long f6968g;
    public final ArrayList h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public long f6969i;

    public void copy(g gVar) {
        gVar.getClass();
        this.f6962a = gVar.f6962a;
        this.f6969i = gVar.f6969i;
        this.f6963b = gVar.f6963b;
        this.f6967f = gVar.f6967f;
        this.f6968g = gVar.f6968g;
        this.f6964c = gVar.f6964c;
        this.f6965d = gVar.f6965d;
    }

    public void reset() {
        this.f6962a = 0;
        this.f6969i = 0;
        this.f6963b = 0;
        this.f6967f = 0;
        this.f6968g = 0;
        this.f6964c = 0;
        this.f6965d = 0;
        this.f6966e = 0;
        this.h.clear();
    }

    public final String toString() {
        return "\n*** Metrics ***\nmeasures: " + this.f6962a + "\nmeasuresWrap: 0\nmeasuresWrapInfeasible: 0\ndetermineGroups: 0\ninfeasibleDetermineGroups: 0\ngraphOptimizer: " + this.f6964c + "\nwidgets: " + this.f6969i + "\ngraphSolved: " + this.f6965d + "\nlinearSolved: " + this.f6966e + "\n";
    }
}
