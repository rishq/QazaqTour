package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class icd implements wbd {
    public final int a;
    public final ux9 b;
    public final long c;
    public final long d;

    public icd(int i, int i2, ux9 ux9Var) {
        this.a = i;
        this.b = ux9Var;
        this.c = ((long) i) * 1000000;
        this.d = ((long) i2) * 1000000;
    }

    @Override // defpackage.wbd
    public final float c(long j, float f, float f2, float f3) {
        long j2 = j - this.d;
        if (j2 < 0) {
            j2 = 0;
        }
        long j3 = this.c;
        if (j2 > j3) {
            j2 = j3;
        }
        float fD = this.b.d(this.a == 0 ? 1.0f : j2 / j3);
        return (f2 * fD) + ((1.0f - fD) * f);
    }

    @Override // defpackage.wbd
    public final float d(long j, float f, float f2, float f3) {
        long j2 = j - this.d;
        if (j2 < 0) {
            j2 = 0;
        }
        long j3 = this.c;
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 == 0) {
            return f3;
        }
        return (c(j4, f, f2, f3) - c(j4 - 1000000, f, f2, f3)) * 1000.0f;
    }

    @Override // defpackage.wbd
    public final long e(float f, float f2, float f3) {
        return this.d + this.c;
    }
}
