package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.ktor.utils.io.ByteChannelKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ioy {
    public static final ioy d = new ioy(0, 0, null, null, null, 0, null, 0, 0, null, null, 0, 16777215);
    public final nvw a;
    public final n2p b;
    public final xfq c;

    /* JADX WARN: Illegal instructions before constructor call */
    public ioy(long j, long j2, grd grdVar, crd crdVar, gqd gqdVar, long j3, ujy ujyVar, int i, long j4, xfq xfqVar, tbi tbiVar, int i2, int i3) {
        long j5 = (i3 & 1) != 0 ? vz4.j : j;
        long j6 = (i3 & 2) != 0 ? qoy.c : j2;
        grd grdVar2 = (i3 & 4) != 0 ? null : grdVar;
        crd crdVar2 = (i3 & 8) != 0 ? null : crdVar;
        gqd gqdVar2 = (i3 & 32) != 0 ? null : gqdVar;
        String str = (i3 & 64) != 0 ? null : "ss02";
        long j7 = (i3 & 128) != 0 ? qoy.c : j3;
        long j8 = vz4.j;
        ujy ujyVar2 = (i3 & 4096) != 0 ? null : ujyVar;
        int i4 = (32768 & i3) != 0 ? 0 : i;
        long j9 = (131072 & i3) != 0 ? qoy.c : j4;
        xfq xfqVar2 = (524288 & i3) != 0 ? null : xfqVar;
        tbi tbiVar2 = (1048576 & i3) != 0 ? null : tbiVar;
        int i5 = (i3 & 4194304) != 0 ? 0 : i2;
        xfq xfqVar3 = xfqVar2;
        this(new nvw(j5, j6, grdVar2, crdVar2, (drd) null, gqdVar2, str, j7, (s73) null, (xly) null, (w7j) null, j8, ujyVar2, (fwv) null, (hzg) null), new n2p(i4, 0, j9, null, xfqVar3 != null ? xfqVar3.a : null, tbiVar2, 0, i5, null), xfqVar3);
    }

    public static ioy a(ioy ioyVar, long j, long j2, grd grdVar, gqd gqdVar, long j3, long j4, xfq xfqVar, tbi tbiVar, int i) {
        wly l05Var;
        long jE = (i & 1) != 0 ? ioyVar.a.a.e() : j;
        long j5 = (i & 2) != 0 ? ioyVar.a.b : j2;
        grd grdVar2 = (i & 4) != 0 ? ioyVar.a.c : grdVar;
        nvw nvwVar = ioyVar.a;
        crd crdVar = nvwVar.d;
        drd drdVar = nvwVar.e;
        gqd gqdVar2 = (i & 32) != 0 ? nvwVar.f : gqdVar;
        String str = (i & 64) != 0 ? nvwVar.g : "ss02";
        long j6 = (i & 128) != 0 ? nvwVar.h : j3;
        s73 s73Var = nvwVar.i;
        xly xlyVar = nvwVar.j;
        w7j w7jVar = nvwVar.k;
        long j7 = nvwVar.l;
        ujy ujyVar = nvwVar.m;
        fwv fwvVar = nvwVar.n;
        vbh vbhVar = nvwVar.o;
        n2p n2pVar = ioyVar.b;
        int i2 = n2pVar.a;
        int i3 = n2pVar.b;
        long j8 = (i & 131072) != 0 ? n2pVar.c : j4;
        yly ylyVar = n2pVar.d;
        xfq xfqVar2 = (i & 524288) != 0 ? ioyVar.c : xfqVar;
        tbi tbiVar2 = (i & ByteChannelKt.CHANNEL_MAX_SIZE) != 0 ? n2pVar.f : tbiVar;
        int i4 = n2pVar.g;
        int i5 = n2pVar.h;
        nny nnyVar = n2pVar.i;
        long jE2 = nvwVar.a.e();
        int i6 = vz4.k;
        if (l610.a(jE, jE2)) {
            l05Var = nvwVar.a;
        } else {
            l05Var = jE != 16 ? new l05(jE) : jy9.I;
        }
        return new ioy(new nvw(l05Var, j5, grdVar2, crdVar, drdVar, gqdVar2, str, j6, s73Var, xlyVar, w7jVar, j7, ujyVar, fwvVar, null, vbhVar), new n2p(i2, i3, j8, ylyVar, xfqVar2 != null ? xfqVar2.a : null, tbiVar2, i4, i5, nnyVar), xfqVar2);
    }

    public static ioy e(ioy ioyVar, long j, long j2, grd grdVar, gqd gqdVar, long j3, int i, long j4, int i2) {
        long j5 = (i2 & 1) != 0 ? vz4.j : j;
        long j6 = (i2 & 2) != 0 ? qoy.c : j2;
        grd grdVar2 = (i2 & 4) != 0 ? null : grdVar;
        gqd gqdVar2 = (i2 & 32) != 0 ? null : gqdVar;
        long j7 = (i2 & 128) != 0 ? qoy.c : j3;
        long j8 = vz4.j;
        int i3 = (32768 & i2) != 0 ? 0 : i;
        long j9 = (i2 & 131072) != 0 ? qoy.c : j4;
        nvw nvwVarA = ovw.a(ioyVar.a, j5, null, Float.NaN, j6, grdVar2, null, null, gqdVar2, null, j7, null, null, null, j8, null, null, null, null);
        n2p n2pVarA = o2p.a(ioyVar.b, i3, 0, j9, null, null, null, 0, 0, null);
        return (ioyVar.a == nvwVarA && ioyVar.b == n2pVarA) ? ioyVar : new ioy(nvwVarA, n2pVarA);
    }

    public final long b() {
        return this.a.a.e();
    }

    public final boolean c(ioy ioyVar) {
        if (this != ioyVar) {
            return Intrinsics.f(this.b, ioyVar.b) && this.a.a(ioyVar.a);
        }
        return true;
    }

    public final ioy d(ioy ioyVar) {
        return (ioyVar == null || ioyVar.equals(d)) ? this : new ioy(this.a.c(ioyVar.a), this.b.a(ioyVar.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ioy)) {
            return false;
        }
        ioy ioyVar = (ioy) obj;
        return Intrinsics.f(this.a, ioyVar.a) && Intrinsics.f(this.b, ioyVar.b) && Intrinsics.f(this.c, ioyVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        xfq xfqVar = this.c;
        return iHashCode + (xfqVar != null ? xfqVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) vz4.i(b()));
        sb.append(", brush=");
        nvw nvwVar = this.a;
        sb.append(nvwVar.a.r());
        sb.append(", alpha=");
        sb.append(nvwVar.a.b());
        sb.append(", fontSize=");
        sb.append((Object) qoy.d(nvwVar.b));
        sb.append(", fontWeight=");
        sb.append(nvwVar.c);
        sb.append(", fontStyle=");
        sb.append(nvwVar.d);
        sb.append(", fontSynthesis=");
        sb.append(nvwVar.e);
        sb.append(", fontFamily=");
        sb.append(nvwVar.f);
        sb.append(", fontFeatureSettings=");
        sb.append(nvwVar.g);
        sb.append(", letterSpacing=");
        sb.append((Object) qoy.d(nvwVar.h));
        sb.append(", baselineShift=");
        sb.append(nvwVar.i);
        sb.append(", textGeometricTransform=");
        sb.append(nvwVar.j);
        sb.append(", localeList=");
        sb.append(nvwVar.k);
        sb.append(", background=");
        coi.u(sb, ", textDecoration=", nvwVar.l);
        sb.append(nvwVar.m);
        sb.append(", shadow=");
        sb.append(nvwVar.n);
        sb.append(", drawStyle=");
        sb.append(nvwVar.o);
        sb.append(", textAlign=");
        n2p n2pVar = this.b;
        sb.append((Object) uhy.a(n2pVar.a));
        sb.append(", textDirection=");
        sb.append((Object) yjy.a(n2pVar.b));
        sb.append(", lineHeight=");
        sb.append((Object) qoy.d(n2pVar.c));
        sb.append(", textIndent=");
        sb.append(n2pVar.d);
        sb.append(", platformStyle=");
        sb.append(this.c);
        sb.append(", lineHeightStyle=");
        sb.append(n2pVar.f);
        sb.append(", lineBreak=");
        sb.append((Object) r9i.a(n2pVar.g));
        sb.append(", hyphens=");
        sb.append((Object) y5g.a(n2pVar.h));
        sb.append(", textMotion=");
        sb.append(n2pVar.i);
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ioy(nvw nvwVar, n2p n2pVar) {
        nvwVar.getClass();
        kfq kfqVar = n2pVar.e;
        this(nvwVar, n2pVar, kfqVar != null ? new xfq(null, kfqVar) : null);
    }

    public ioy(nvw nvwVar, n2p n2pVar, xfq xfqVar) {
        this.a = nvwVar;
        this.b = n2pVar;
        this.c = xfqVar;
    }
}
