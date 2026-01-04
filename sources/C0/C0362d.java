package c0;

import java.nio.ByteBuffer;

/* renamed from: c0.d  reason: case insensitive filesystem */
public final class C0362d extends C0363e {
    public static void ValidateVersion() {
        C0359a.FLATBUFFERS_1_12_0();
    }

    public static void addList(C0360b bVar, int i2) {
        bVar.addOffset(1, i2, 0);
    }

    public static void addSourceSha(C0360b bVar, int i2) {
        bVar.addOffset(2, i2, 0);
    }

    public static void addVersion(C0360b bVar, int i2) {
        bVar.addInt(0, i2, 0);
    }

    public static void finishMetadataListBuffer(C0360b bVar, int i2) {
        bVar.finish(i2);
    }

    public static void finishSizePrefixedMetadataListBuffer(C0360b bVar, int i2) {
        bVar.finishSizePrefixed(i2);
    }

    public static void startListVector(C0360b bVar, int i2) {
        bVar.startVector(4, i2, 4);
    }

    public static void startMetadataList(C0360b bVar) {
        bVar.startTable(3);
    }

    public void __init(int i2, ByteBuffer byteBuffer) {
        b(i2, byteBuffer);
    }
}
