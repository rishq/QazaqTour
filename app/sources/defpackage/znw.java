package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class znw {
    public final v6e a;
    public final v6e b;
    public final v6e c;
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

    public znw(v6e v6eVar, v6e v6eVar2, v6e v6eVar3, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, int i, int i2, int i3, int i4, int i5) {
        this.a = v6eVar;
        this.b = v6eVar2;
        this.c = v6eVar3;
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

    public static znw a(znw znwVar, m6e m6eVar, v6e v6eVar, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, int i, int i2, int i3, int i4, int i5, int i6) {
        return new znw(znwVar.a, (i6 & 2) != 0 ? znwVar.b : m6eVar, v6eVar, (i6 & 8) != 0 ? znwVar.d : d, (i6 & 16) != 0 ? znwVar.e : d2, (i6 & 32) != 0 ? znwVar.f : d3, (i6 & 64) != 0 ? znwVar.g : d4, (i6 & 128) != 0 ? znwVar.h : d5, (i6 & 256) != 0 ? znwVar.i : d6, (i6 & 512) != 0 ? znwVar.j : d7, (i6 & 1024) != 0 ? znwVar.k : d8, (i6 & 2048) != 0 ? znwVar.l : d9, (i6 & 4096) != 0 ? znwVar.m : i, (i6 & 8192) != 0 ? znwVar.n : i2, (i6 & 16384) != 0 ? znwVar.o : i3, (32768 & i6) != 0 ? znwVar.p : i4, (i6 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? znwVar.q : i5);
    }

    public final double b() {
        int i = this.m;
        if (i != 0) {
            return this.l / ((double) i);
        }
        return 0.0d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof znw)) {
            return false;
        }
        znw znwVar = (znw) obj;
        return this.a.equals(znwVar.a) && this.b.equals(znwVar.b) && this.c.equals(znwVar.c) && Double.compare(this.d, znwVar.d) == 0 && Double.compare(this.e, znwVar.e) == 0 && Double.compare(this.f, znwVar.f) == 0 && Double.compare(this.g, znwVar.g) == 0 && Double.compare(this.h, znwVar.h) == 0 && Double.compare(this.i, znwVar.i) == 0 && Double.compare(this.j, znwVar.j) == 0 && Double.compare(this.k, znwVar.k) == 0 && Double.compare(this.l, znwVar.l) == 0 && this.m == znwVar.m && this.n == znwVar.n && this.o == znwVar.o && this.p == znwVar.p && this.q == znwVar.q;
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
