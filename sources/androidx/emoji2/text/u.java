package androidx.emoji2.text;

import O.o;

public final class u implements Runnable {
    public void run() {
        boolean z2;
        try {
            o.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (p.f3019l != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                p.a().load();
            }
        } finally {
            o.endSection();
        }
    }
}
