package t;

import java.util.concurrent.CancellationException;

/* renamed from: t.a  reason: case insensitive filesystem */
public final class C0719a {

    /* renamed from: b  reason: collision with root package name */
    public static final C0719a f6900b;

    /* renamed from: c  reason: collision with root package name */
    public static final C0719a f6901c;

    /* renamed from: a  reason: collision with root package name */
    public final CancellationException f6902a;

    static {
        if (C0725g.f6915d) {
            f6901c = null;
            f6900b = null;
            return;
        }
        f6901c = new C0719a(false, (CancellationException) null);
        f6900b = new C0719a(true, (CancellationException) null);
    }

    public C0719a(boolean z2, CancellationException cancellationException) {
        this.f6902a = cancellationException;
    }
}
