package c0;

import java.nio.ByteBuffer;

/* renamed from: c0.c  reason: case insensitive filesystem */
public final class C0361c extends C0363e {
    public static void ValidateVersion() {
        C0359a.FLATBUFFERS_1_12_0();
    }

    public static void addCodepoints(C0360b bVar, int i2) {
        bVar.addOffset(6, i2, 0);
    }

    public static void addCompatAdded(C0360b bVar, short s2) {
        bVar.addShort(3, s2, 0);
    }

    public static void addEmojiStyle(C0360b bVar, boolean z2) {
        bVar.addBoolean(1, z2, false);
    }

    public static void addHeight(C0360b bVar, short s2) {
        bVar.addShort(5, s2, 0);
    }

    public static void addId(C0360b bVar, int i2) {
        bVar.addInt(0, i2, 0);
    }

    public static void addSdkAdded(C0360b bVar, short s2) {
        bVar.addShort(2, s2, 0);
    }

    public static void addWidth(C0360b bVar, short s2) {
        bVar.addShort(4, s2, 0);
    }

    public static void startCodepointsVector(C0360b bVar, int i2) {
        bVar.startVector(4, i2, 4);
    }

    public static void startMetadataItem(C0360b bVar) {
        bVar.startTable(7);
    }

    public void __init(int i2, ByteBuffer byteBuffer) {
        b(i2, byteBuffer);
    }
}
