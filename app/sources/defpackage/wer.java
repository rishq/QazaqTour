package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wer implements xer {
    public final double a;
    public final mx10 b;
    public final float c;
    public final Double d;
    public final n3l e;
    public final Integer f;
    public final Long g;
    public final double h;
    public final double i;

    public wer(double d, mx10 mx10Var, float f, Double d2, n3l n3lVar, Integer num, Long l) {
        double dDoubleValue;
        mx10Var.getClass();
        this.a = d;
        this.b = mx10Var;
        this.c = f;
        this.d = d2;
        this.e = n3lVar;
        this.f = num;
        this.g = l;
        int[] iArr = ver.a;
        int i = iArr[mx10Var.ordinal()];
        double d3 = 0.0d;
        if (i == 1) {
            dDoubleValue = d2 != null ? d2.doubleValue() : 0.0d;
        } else {
            if (i != 2) {
                k530.a();
                throw null;
            }
            dDoubleValue = 1.0d - (d2 != null ? d2.doubleValue() : 1.0d);
        }
        this.h = dDoubleValue;
        int i2 = iArr[mx10Var.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                k530.a();
                throw null;
            }
            d3 = d - (n3lVar != null ? n3lVar.a : d);
        } else if (n3lVar != null) {
            d3 = n3lVar.a;
        }
        this.i = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wer)) {
            return false;
        }
        wer werVar = (wer) obj;
        return n3l.g(this.a, werVar.a) && this.b == werVar.b && Float.compare(this.c, werVar.c) == 0 && Intrinsics.f(this.d, werVar.d) && Intrinsics.f(this.e, werVar.e) && Intrinsics.f(this.f, werVar.f) && this.g.equals(werVar.g);
    }

    public final int hashCode() {
        int iB = h18.b((this.b.hashCode() + (Double.hashCode(this.a) * 31)) * 31, this.c, 31);
        Double d = this.d;
        int iHashCode = (iB + (d == null ? 0 : d.hashCode())) * 31;
        n3l n3lVar = this.e;
        int iHashCode2 = (iHashCode + (n3lVar == null ? 0 : Double.hashCode(n3lVar.a))) * 31;
        Integer num = this.f;
        return this.g.hashCode() + ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strK = n3l.k(this.a);
        StringBuilder sb = new StringBuilder("Update(trailLength=");
        sb.append(strK);
        sb.append(", userDirection=");
        sb.append(this.b);
        sb.append(", directionConfidence=");
        sb.append(this.c);
        sb.append(", userProgress=");
        sb.append(this.d);
        sb.append(", userDistance=");
        sb.append(this.e);
        sb.append(", focusedSegmentIndex=");
        sb.append(this.f);
        sb.append(", trailId=");
        return h18.m(sb, this.g, ")");
    }
}
