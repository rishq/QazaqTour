package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fny {
    public final eny a;
    public guh b = null;
    public guh c;

    public fny(eny enyVar, guh guhVar) {
        this.a = enyVar;
        this.c = guhVar;
    }

    public final long a(long j) {
        zis zisVarA;
        guh guhVar = this.b;
        zis zisVar = zis.e;
        if (guhVar != null) {
            if (guhVar.h()) {
                guh guhVar2 = this.c;
                zisVarA = guhVar2 != null ? guhVar2.A(guhVar, true) : null;
            } else {
                zisVarA = zisVar;
            }
            if (zisVarA != null) {
                zisVar = zisVarA;
            }
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float fIntBitsToFloat2 = zisVar.a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i);
            fIntBitsToFloat2 = zisVar.c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i);
            }
        }
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
        float fIntBitsToFloat5 = zisVar.b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
            fIntBitsToFloat5 = zisVar.d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i2);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    public final int b(long j, boolean z) {
        if (z) {
            j = a(j);
        }
        return this.a.b.g(d(j));
    }

    public final boolean c(long j) {
        long jD = d(a(j));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & jD));
        eny enyVar = this.a;
        int iE = enyVar.b.e(fIntBitsToFloat);
        int i = (int) (jD >> 32);
        return Float.intBitsToFloat(i) >= enyVar.f(iE) && Float.intBitsToFloat(i) <= enyVar.g(iE);
    }

    public final long d(long j) {
        guh guhVar;
        guh guhVar2 = this.b;
        if (guhVar2 != null) {
            if (!guhVar2.h()) {
                guhVar2 = null;
            }
            if (guhVar2 != null && (guhVar = this.c) != null) {
                guh guhVar3 = guhVar.h() ? guhVar : null;
                if (guhVar3 != null) {
                    return guhVar2.w(guhVar3, j);
                }
            }
        }
        return j;
    }

    public final long e(long j) {
        guh guhVar;
        guh guhVar2 = this.b;
        if (guhVar2 != null) {
            if (!guhVar2.h()) {
                guhVar2 = null;
            }
            if (guhVar2 != null && (guhVar = this.c) != null) {
                guh guhVar3 = guhVar.h() ? guhVar : null;
                if (guhVar3 != null) {
                    return guhVar3.w(guhVar2, j);
                }
            }
        }
        return j;
    }
}
