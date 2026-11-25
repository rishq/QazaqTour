package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ykm {
    public static final v2y h = myh.b(new m4m((byte) 10));
    public static final vie i = new vie(37.9235d, -122.5965d, (n3l) null);
    public static final long j;
    public static final long k;
    public final tfg a;
    public final tfg b;
    public final long c;
    public final vie d;
    public final vie e;
    public final tfg f;
    public final vie g;

    static {
        vu9 vu9Var = wu9.c;
        j = bb20.G0(1, cv9.SECONDS);
        k = wu9.n(bb20.G0(6, cv9.HOURS), bb20.G0(15, cv9.MINUTES));
    }

    public ykm(tfg tfgVar, tfg tfgVar2, long j2, vie vieVar, vie vieVar2, tfg tfgVar3, vie vieVar3) {
        vieVar.getClass();
        vieVar2.getClass();
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = j2;
        this.d = vieVar;
        this.e = vieVar2;
        this.f = tfgVar3;
        this.g = vieVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ykm)) {
            return false;
        }
        ykm ykmVar = (ykm) obj;
        return this.a.equals(ykmVar.a) && this.b.equals(ykmVar.b) && wu9.d(this.c, ykmVar.c) && Intrinsics.f(this.d, ykmVar.d) && Intrinsics.f(this.e, ykmVar.e) && this.f.equals(ykmVar.f) && this.g.equals(ykmVar.g);
    }

    public final int hashCode() {
        int iB = fbu.b(this.a.b.hashCode() * 31, 31, this.b.b);
        vu9 vu9Var = wu9.c;
        return this.g.hashCode() + fbu.b(jwo.a(this.e, jwo.a(this.d, u.b(iB, 31, this.c), 31), 31), 31, this.f.b);
    }

    public final String toString() {
        return "NavigatorSandboxFixtures(route=" + this.a + ", track=" + this.b + ", trackSampleInterval=" + wu9.r(this.c) + ", start=" + this.d + ", finish=" + this.e + ", photos=" + this.f + ", initialUserPoint=" + this.g + ")";
    }
}
