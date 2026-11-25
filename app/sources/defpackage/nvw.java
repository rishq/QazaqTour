package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nvw implements rf1 {
    public final wly a;
    public final long b;
    public final grd c;
    public final crd d;
    public final drd e;
    public final gqd f;
    public final String g;
    public final long h;
    public final s73 i;
    public final xly j;
    public final w7j k;
    public final long l;
    public final ujy m;
    public final fwv n;
    public final vbh o;

    public nvw(long j, long j2, grd grdVar, crd crdVar, drd drdVar, gqd gqdVar, String str, long j3, s73 s73Var, xly xlyVar, w7j w7jVar, long j4, ujy ujyVar, fwv fwvVar, int i) {
        this((i & 1) != 0 ? vz4.j : j, (i & 2) != 0 ? qoy.c : j2, (i & 4) != 0 ? null : grdVar, (i & 8) != 0 ? null : crdVar, (i & 16) != 0 ? null : drdVar, (i & 32) != 0 ? null : gqdVar, (i & 64) != 0 ? null : str, (i & 128) != 0 ? qoy.c : j3, (i & 256) != 0 ? null : s73Var, (i & 512) != 0 ? null : xlyVar, (i & 1024) != 0 ? null : w7jVar, (i & 2048) != 0 ? vz4.j : j4, (i & 4096) != 0 ? null : ujyVar, (i & 8192) != 0 ? null : fwvVar, (hzg) null);
    }

    public final boolean a(nvw nvwVar) {
        if (this == nvwVar) {
            return true;
        }
        if (!qoy.a(this.b, nvwVar.b) || !Intrinsics.f(this.c, nvwVar.c) || !Intrinsics.f(this.d, nvwVar.d) || !Intrinsics.f(this.e, nvwVar.e) || !Intrinsics.f(this.f, nvwVar.f) || !Intrinsics.f(this.g, nvwVar.g) || !qoy.a(this.h, nvwVar.h) || !Intrinsics.f(this.i, nvwVar.i) || !Intrinsics.f(this.j, nvwVar.j) || !Intrinsics.f(this.k, nvwVar.k)) {
            return false;
        }
        long j = nvwVar.l;
        int i = vz4.k;
        return l610.a(this.l, j) && Intrinsics.f(null, null);
    }

    public final boolean b(nvw nvwVar) {
        return Intrinsics.f(this.a, nvwVar.a) && Intrinsics.f(this.m, nvwVar.m) && Intrinsics.f(this.n, nvwVar.n) && Intrinsics.f(this.o, nvwVar.o);
    }

    public final nvw c(nvw nvwVar) {
        if (nvwVar == null) {
            return this;
        }
        wly wlyVar = nvwVar.a;
        return ovw.a(this, wlyVar.e(), wlyVar.r(), wlyVar.b(), nvwVar.b, nvwVar.c, nvwVar.d, nvwVar.e, nvwVar.f, nvwVar.g, nvwVar.h, nvwVar.i, nvwVar.j, nvwVar.k, nvwVar.l, nvwVar.m, nvwVar.n, null, nvwVar.o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nvw)) {
            return false;
        }
        nvw nvwVar = (nvw) obj;
        return a(nvwVar) && b(nvwVar);
    }

    public final int hashCode() {
        wly wlyVar = this.a;
        long jE = wlyVar.e();
        int i = vz4.k;
        k610 k610Var = l610.c;
        int iHashCode = Long.hashCode(jE) * 31;
        yl3 yl3VarR = wlyVar.r();
        int iHashCode2 = (Float.hashCode(wlyVar.b()) + ((iHashCode + (yl3VarR != null ? yl3VarR.hashCode() : 0)) * 31)) * 31;
        soy[] soyVarArr = qoy.b;
        int iB = u.b(iHashCode2, 31, this.b);
        grd grdVar = this.c;
        int i2 = (iB + (grdVar != null ? grdVar.b : 0)) * 31;
        crd crdVar = this.d;
        int iHashCode3 = (i2 + (crdVar != null ? Integer.hashCode(crdVar.a) : 0)) * 31;
        drd drdVar = this.e;
        int iHashCode4 = (iHashCode3 + (drdVar != null ? Integer.hashCode(drdVar.a) : 0)) * 31;
        gqd gqdVar = this.f;
        int iHashCode5 = (iHashCode4 + (gqdVar != null ? gqdVar.hashCode() : 0)) * 31;
        String str = this.g;
        int iB2 = u.b((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.h);
        s73 s73Var = this.i;
        int iHashCode6 = (iB2 + (s73Var != null ? Float.hashCode(s73Var.a) : 0)) * 31;
        xly xlyVar = this.j;
        int iHashCode7 = (iHashCode6 + (xlyVar != null ? xlyVar.hashCode() : 0)) * 31;
        w7j w7jVar = this.k;
        int iB3 = u.b((iHashCode7 + (w7jVar != null ? w7jVar.b.hashCode() : 0)) * 31, 31, this.l);
        ujy ujyVar = this.m;
        int i3 = (iB3 + (ujyVar != null ? ujyVar.a : 0)) * 31;
        fwv fwvVar = this.n;
        int iHashCode8 = (((i3 + (fwvVar != null ? fwvVar.hashCode() : 0)) * 31) + 0) * 31;
        vbh vbhVar = this.o;
        return iHashCode8 + (vbhVar != null ? vbhVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        wly wlyVar = this.a;
        sb.append((Object) vz4.i(wlyVar.e()));
        sb.append(", brush=");
        sb.append(wlyVar.r());
        sb.append(", alpha=");
        sb.append(wlyVar.b());
        sb.append(", fontSize=");
        sb.append((Object) qoy.d(this.b));
        sb.append(", fontWeight=");
        sb.append(this.c);
        sb.append(", fontStyle=");
        sb.append(this.d);
        sb.append(", fontSynthesis=");
        sb.append(this.e);
        sb.append(", fontFamily=");
        sb.append(this.f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.g);
        sb.append(", letterSpacing=");
        sb.append((Object) qoy.d(this.h));
        sb.append(", baselineShift=");
        sb.append(this.i);
        sb.append(", textGeometricTransform=");
        sb.append(this.j);
        sb.append(", localeList=");
        sb.append(this.k);
        sb.append(", background=");
        coi.u(sb, ", textDecoration=", this.l);
        sb.append(this.m);
        sb.append(", shadow=");
        sb.append(this.n);
        sb.append(", platformStyle=");
        sb.append((Object) null);
        sb.append(", drawStyle=");
        sb.append(this.o);
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }

    public nvw(wly wlyVar, long j, grd grdVar, crd crdVar, drd drdVar, gqd gqdVar, String str, long j2, s73 s73Var, xly xlyVar, w7j w7jVar, long j3, ujy ujyVar, fwv fwvVar, hzg hzgVar, vbh vbhVar) {
        this.a = wlyVar;
        this.b = j;
        this.c = grdVar;
        this.d = crdVar;
        this.e = drdVar;
        this.f = gqdVar;
        this.g = str;
        this.h = j2;
        this.i = s73Var;
        this.j = xlyVar;
        this.k = w7jVar;
        this.l = j3;
        this.m = ujyVar;
        this.n = fwvVar;
        this.o = vbhVar;
    }

    public nvw(long j, long j2, grd grdVar, crd crdVar, drd drdVar, gqd gqdVar, String str, long j3, s73 s73Var, xly xlyVar, w7j w7jVar, long j4, ujy ujyVar, fwv fwvVar, hzg hzgVar) {
        wly l05Var;
        if (j != 16) {
            l05Var = new l05(j);
        } else {
            l05Var = jy9.I;
        }
        this(l05Var, j2, grdVar, crdVar, drdVar, gqdVar, str, j3, s73Var, xlyVar, w7jVar, j4, ujyVar, fwvVar, hzgVar, null);
    }
}
