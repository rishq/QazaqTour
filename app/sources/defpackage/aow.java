package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class aow {
    public final w6e a;
    public final w6e b;
    public final w6e c;
    public final double d;
    public final double e;
    public final double f;
    public final double g;
    public final double h;
    public final double i;
    public final double j;
    public final double k;
    public final double l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;

    public aow(w6e w6eVar, w6e w6eVar2, w6e w6eVar3, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, int i, int i2, int i3, int i4, int i5) {
        this.a = w6eVar;
        this.b = w6eVar2;
        this.c = w6eVar3;
        this.d = d;
        this.e = d2;
        this.f = d3;
        this.g = d4;
        this.h = d5;
        this.i = d6;
        this.j = d7;
        this.k = d8;
        this.l = d9;
        this.m = i;
        this.n = i2;
        this.o = i3;
        this.p = i4;
        this.q = i5;
    }

    public static aow a(aow aowVar, n6e n6eVar, w6e w6eVar, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, int i, int i2, int i3, int i4, int i5, int i6) {
        w6e w6eVar2 = aowVar.a;
        w6e w6eVar3 = (i6 & 2) != 0 ? aowVar.b : n6eVar;
        double d10 = (i6 & 8) != 0 ? aowVar.d : d;
        double d11 = (i6 & 16) != 0 ? aowVar.e : d2;
        double d12 = (i6 & 32) != 0 ? aowVar.f : d3;
        double d13 = (i6 & 64) != 0 ? aowVar.g : d4;
        double d14 = (i6 & 128) != 0 ? aowVar.h : d5;
        double d15 = (i6 & 256) != 0 ? aowVar.i : d6;
        w6e w6eVar4 = w6eVar3;
        double d16 = (i6 & 512) != 0 ? aowVar.j : d7;
        double d17 = (i6 & 1024) != 0 ? aowVar.k : d8;
        double d18 = (i6 & 2048) != 0 ? aowVar.l : d9;
        int i7 = (i6 & 4096) != 0 ? aowVar.m : i;
        int i8 = (i6 & 8192) != 0 ? aowVar.n : i2;
        int i9 = (i6 & 16384) != 0 ? aowVar.o : i3;
        int i10 = (32768 & i6) != 0 ? aowVar.p : i4;
        int i11 = (i6 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? aowVar.q : i5;
        aowVar.getClass();
        return new aow(w6eVar2, w6eVar4, w6eVar, d10, d11, d12, d13, d14, d15, d16, d17, d18, i7, i8, i9, i10, i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aow)) {
            return false;
        }
        aow aowVar = (aow) obj;
        return this.a.equals(aowVar.a) && this.b.equals(aowVar.b) && this.c.equals(aowVar.c) && Double.compare(this.d, aowVar.d) == 0 && Double.compare(this.e, aowVar.e) == 0 && Double.compare(this.f, aowVar.f) == 0 && Double.compare(this.g, aowVar.g) == 0 && Double.compare(this.h, aowVar.h) == 0 && Double.compare(this.i, aowVar.i) == 0 && Double.compare(this.j, aowVar.j) == 0 && Double.compare(this.k, aowVar.k) == 0 && Double.compare(this.l, aowVar.l) == 0 && this.m == aowVar.m && this.n == aowVar.n && this.o == aowVar.o && this.p == aowVar.p && this.q == aowVar.q;
    }

    public final int hashCode() {
        return Integer.hashCode(this.q) + d6e.a(this.p, d6e.a(this.o, d6e.a(this.n, d6e.a(this.m, jg3.a(this.l, jg3.a(this.k, jg3.a(this.j, jg3.a(this.i, jg3.a(this.h, jg3.a(this.g, jg3.a(this.f, jg3.a(this.e, jg3.a(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SmootherSessionState(firstAcceptedResult=");
        sb.append(this.a);
        sb.append(", latestAcceptedResult=");
        sb.append(this.b);
        sb.append(", latestResult=");
        sb.append(this.c);
        sb.append(", elevationMax=");
        sb.append(this.d);
        jg3.o(sb, ", elevationMin=", this.e, ", elevationGain=");
        sb.append(this.f);
        jg3.o(sb, ", elevationLoss=", this.g, ", distance=");
        sb.append(this.h);
        jg3.o(sb, ", speed=", this.i, ", speedMax=");
        sb.append(this.j);
        jg3.o(sb, ", movingTime=", this.k, ", residualSum=");
        sb.append(this.l);
        sb.append(", numAcceptedResults=");
        sb.append(this.m);
        fbu.r(this.n, this.o, ", numRejectedResults=", ", numOutOfOrderRejections=", sb);
        fbu.r(this.p, this.q, ", numDistanceThresholdRejections=", ", numInvalidAccuracyRejections=", sb);
        sb.append(")");
        return sb.toString();
    }
}
