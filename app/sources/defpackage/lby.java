package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lby implements ewq {
    public final long b;
    public final int c;
    public final int d;
    public Boolean e;

    public lby(int i, int i2, long j) {
        this.b = j;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.ewq
    public final long b(qug qugVar, long j, huh huhVar, long j2) {
        int i;
        qugVar.getClass();
        huhVar.getClass();
        int i2 = qugVar.a;
        long j3 = this.b;
        int iB = gmk.b(Float.intBitsToFloat((int) (j3 >> 32))) + i2;
        int iB2 = gmk.b(Float.intBitsToFloat((int) (j3 & 4294967295L))) + qugVar.b;
        int i3 = (int) (j2 >> 32);
        int i4 = iB - (i3 / 2);
        int i5 = ((int) (j >> 32)) - i3;
        if (i5 < 0) {
            i5 = 0;
        }
        int iD = ixr.d(i4, 0, i5);
        int i6 = (int) (j2 & 4294967295L);
        int iMax = iB2 - Math.max(i6, this.d);
        int i7 = this.c;
        boolean zBooleanValue = iMax - i7 >= 0;
        Boolean bool = this.e;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            this.e = Boolean.valueOf(zBooleanValue);
        }
        if (zBooleanValue) {
            i = (iB2 - i6) - i7;
        } else {
            i = iB2 + i7;
            int i8 = ((int) (j & 4294967295L)) - i6;
            if (i8 < 0) {
                i8 = 0;
            }
            if (i > i8) {
                i = i8;
            }
        }
        return (((long) (i >= 0 ? i : 0)) & 4294967295L) | (((long) iD) << 32);
    }
}
