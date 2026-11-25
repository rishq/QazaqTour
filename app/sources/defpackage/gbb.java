package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gbb implements nvm {
    @Override // defpackage.nvm
    public final long h0(long j, int i, long j2) {
        int i2 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i2) <= 0.0f) {
            return 0L;
        }
        return (4294967295L & ((long) Float.floatToRawIntBits(Float.intBitsToFloat(i2)))) | (Float.floatToRawIntBits(0.0f) << 32);
    }
}
