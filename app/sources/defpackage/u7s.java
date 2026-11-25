package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u7s implements w7s {
    public final long a;
    public final double b;
    public final Double c;
    public final mx10 d;
    public final eez e;
    public final wu9 f;
    public final int g;
    public final Integer h;
    public final Float i;
    public final boolean j;
    public final float k;
    public final Integer l;
    public final n3l m;

    public u7s(long j, double d, Double d2, mx10 mx10Var, eez eezVar, wu9 wu9Var, int i, Integer num, Float f, boolean z, float f2, Integer num2) {
        mx10Var.getClass();
        eezVar.getClass();
        this.a = j;
        this.b = d;
        this.c = d2;
        this.d = mx10Var;
        this.e = eezVar;
        this.f = wu9Var;
        this.g = i;
        this.h = num;
        this.i = f;
        this.j = z;
        this.k = f2;
        this.l = num2;
        this.m = d2 != null ? new n3l(d2.doubleValue() * d) : null;
    }

    public static u7s a(u7s u7sVar, Double d, mx10 mx10Var, eez eezVar, wu9 wu9Var, int i, Integer num, Float f, boolean z, float f2, int i2) {
        long j = u7sVar.a;
        double d2 = u7sVar.b;
        Double d3 = (i2 & 4) != 0 ? u7sVar.c : d;
        mx10 mx10Var2 = (i2 & 8) != 0 ? u7sVar.d : mx10Var;
        eez eezVar2 = (i2 & 16) != 0 ? u7sVar.e : eezVar;
        wu9 wu9Var2 = (i2 & 32) != 0 ? u7sVar.f : wu9Var;
        int i3 = (i2 & 64) != 0 ? u7sVar.g : i;
        Integer num2 = (i2 & 128) != 0 ? u7sVar.h : num;
        Float f3 = (i2 & 256) != 0 ? u7sVar.i : f;
        boolean z2 = (i2 & 512) != 0 ? u7sVar.j : z;
        float f4 = (i2 & 1024) != 0 ? u7sVar.k : f2;
        Integer num3 = u7sVar.l;
        u7sVar.getClass();
        mx10Var2.getClass();
        eezVar2.getClass();
        return new u7s(j, d2, d3, mx10Var2, eezVar2, wu9Var2, i3, num2, f3, z2, f4, num3);
    }

    public final long b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u7s)) {
            return false;
        }
        u7s u7sVar = (u7s) obj;
        return this.a == u7sVar.a && n3l.g(this.b, u7sVar.b) && Intrinsics.f(this.c, u7sVar.c) && this.d == u7sVar.d && this.e == u7sVar.e && Intrinsics.f(this.f, u7sVar.f) && this.g == u7sVar.g && Intrinsics.f(this.h, u7sVar.h) && Intrinsics.f(this.i, u7sVar.i) && this.j == u7sVar.j && Float.compare(this.k, u7sVar.k) == 0 && Intrinsics.f(this.l, u7sVar.l);
    }

    public final int hashCode() {
        int iA = jg3.a(this.b, Long.hashCode(this.a) * 31, 31);
        Double d = this.c;
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + ((iA + (d == null ? 0 : d.hashCode())) * 31)) * 31)) * 31;
        wu9 wu9Var = this.f;
        int iA2 = d6e.a(this.g, (iHashCode + (wu9Var == null ? 0 : Long.hashCode(wu9Var.b))) * 31, 31);
        Integer num = this.h;
        int iHashCode2 = (iA2 + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.i;
        int iB = h18.b(jg3.b((iHashCode2 + (f == null ? 0 : f.hashCode())) * 31, 31, this.j), this.k, 31);
        Integer num2 = this.l;
        return iB + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "Loaded(trailId=", ", trailLength=", n3l.k(this.b));
        sbS.append(", userProgress=");
        sbS.append(this.c);
        sbS.append(", userDirection=");
        sbS.append(this.d);
        sbS.append(", trackRecorderStatus=");
        sbS.append(this.e);
        sbS.append(", etr=");
        sbS.append(this.f);
        sbS.append(", currentBattery=");
        sbS.append(this.g);
        sbS.append(", polylineIndex=");
        sbS.append(this.h);
        sbS.append(", gpsAccuracy=");
        sbS.append(this.i);
        sbS.append(", offRoute=");
        sbS.append(this.j);
        sbS.append(", directionConfidence=");
        sbS.append(this.k);
        sbS.append(", focusedSegmentIndex=");
        sbS.append(this.l);
        sbS.append(")");
        return sbS.toString();
    }

    public /* synthetic */ u7s(long j, double d, Double d2, mx10 mx10Var, eez eezVar, wu9 wu9Var, int i, boolean z, Integer num) {
        this(j, d, d2, mx10Var, eezVar, wu9Var, i, null, null, z, 0.0f, num);
    }
}
