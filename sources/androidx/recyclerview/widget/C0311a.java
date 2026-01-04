package androidx.recyclerview.widget;

import m0.C0517a;

/* renamed from: androidx.recyclerview.widget.a  reason: case insensitive filesystem */
public interface C0311a {
    void markViewHoldersUpdated(int i2, int i3, Object obj);

    void offsetPositionsForAdd(int i2, int i3);

    void offsetPositionsForMove(int i2, int i3);

    void offsetPositionsForRemovingInvisible(int i2, int i3);

    void offsetPositionsForRemovingLaidOutOrNewView(int i2, int i3);

    void onDispatchFirstPass(C0517a aVar);

    void onDispatchSecondPass(C0517a aVar);
}
