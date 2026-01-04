package androidx.emoji2.text;

import java.util.concurrent.ThreadFactory;

/* renamed from: androidx.emoji2.text.a  reason: case insensitive filesystem */
public final /* synthetic */ class C0236a implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f3003a;

    public /* synthetic */ C0236a(String str) {
        this.f3003a = str;
    }

    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f3003a);
        thread.setPriority(10);
        return thread;
    }
}
