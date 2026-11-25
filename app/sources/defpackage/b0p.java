package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b0p implements npw {
    public final /* synthetic */ h0p a;
    public final /* synthetic */ xun b;

    public b0p(xun xunVar, yzo yzoVar, h0p h0pVar) {
        this.a = h0pVar;
        this.b = xunVar;
    }

    @Override // defpackage.npw
    public final float a(float f) {
        h0p h0pVar = this.a;
        gjk gjkVar = h0pVar.k().n;
        List list = h0pVar.k().a;
        int size = list.size();
        float f2 = Float.NEGATIVE_INFINITY;
        float f3 = Float.POSITIVE_INFINITY;
        for (int i = 0; i < size; i++) {
            qok qokVar = (qok) list.get(i);
            float fT = a3j.t(aij.A(h0pVar.k()), -h0pVar.k().f, h0pVar.k().d, h0pVar.k().b, qokVar.j, qokVar.a, gjkVar, h0pVar.m());
            if (fT <= 0.0f && fT > f2) {
                f2 = fT;
            }
            if (fT >= 0.0f && fT < f3) {
                f3 = fT;
            }
        }
        if (f2 == Float.NEGATIVE_INFINITY) {
            f2 = f3;
        }
        if (f3 == Float.POSITIVE_INFINITY) {
            f3 = f2;
        }
        if (!h0pVar.d()) {
            if (qri.R(h0pVar, f)) {
                f2 = 0.0f;
                f3 = 0.0f;
            } else {
                f3 = 0.0f;
            }
        }
        if (!h0pVar.c()) {
            f2 = 0.0f;
            if (!qri.R(h0pVar, f)) {
                f3 = 0.0f;
            }
        }
        Float fValueOf = Float.valueOf(f2);
        Float fValueOf2 = Float.valueOf(f3);
        float fFloatValue = fValueOf.floatValue();
        float fFloatValue2 = fValueOf2.floatValue();
        float fFloatValue3 = ((Number) this.b.invoke(Float.valueOf(f), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).floatValue();
        if (fFloatValue3 != fFloatValue && fFloatValue3 != fFloatValue2 && fFloatValue3 != 0.0f) {
            jmg.c("Final Snapping Offset Should Be one of " + fFloatValue + ", " + fFloatValue2 + " or 0.0");
        }
        if (fFloatValue3 == Float.POSITIVE_INFINITY || fFloatValue3 == Float.NEGATIVE_INFINITY) {
            return 0.0f;
        }
        return fFloatValue3;
    }

    @Override // defpackage.npw
    public final float b(float f, float f2) {
        h0p h0pVar = this.a;
        int iN = h0pVar.n();
        uhl uhlVar = h0pVar.m;
        int i = ((vzo) ((nqw) uhlVar).getValue()).c + iN;
        if (i == 0) {
            return 0.0f;
        }
        int i2 = h0pVar.e;
        if (f < 0.0f) {
            i2++;
        }
        int iD = ixr.d(((int) (f2 / i)) + i2, 0, h0pVar.m());
        h0pVar.n();
        int i3 = ((vzo) ((nqw) uhlVar).getValue()).c;
        long j = i2;
        long j2 = j - 1;
        if (j2 < 0) {
            j2 = 0;
        }
        int i4 = (int) j2;
        long j3 = j + 1;
        if (j3 > 2147483647L) {
            j3 = 2147483647L;
        }
        int iAbs = Math.abs((ixr.d(ixr.d(iD, i4, (int) j3), 0, h0pVar.m()) - i2) * i) - i;
        int i5 = iAbs >= 0 ? iAbs : 0;
        if (i5 == 0) {
            return i5;
        }
        return Math.signum(f) * i5;
    }
}
