package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ypm implements s63 {
    public final y44 a;
    public final dl6 b;
    public final t0a c;
    public final n2f d;
    public final boolean e;
    public final b3j f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final f7w k;
    public final boolean l;
    public final boolean m;
    public final e2m n;
    public final boolean o;
    public final Boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;

    public ypm(y44 y44Var, dl6 dl6Var, t0a t0aVar, n2f n2fVar, boolean z, b3j b3jVar, boolean z2, boolean z3, boolean z4, boolean z5, f7w f7wVar, boolean z6, boolean z7, e2m e2mVar, boolean z8, Boolean bool, boolean z9, boolean z10, boolean z11, boolean z12) {
        y44Var.getClass();
        n2fVar.getClass();
        e2mVar.getClass();
        this.a = y44Var;
        this.b = dl6Var;
        this.c = t0aVar;
        this.d = n2fVar;
        this.e = z;
        this.f = b3jVar;
        this.g = z2;
        this.h = z3;
        this.i = z4;
        this.j = z5;
        this.k = f7wVar;
        this.l = z6;
        this.m = z7;
        this.n = e2mVar;
        this.o = z8;
        this.p = bool;
        this.q = z9;
        this.r = z10;
        this.s = z11;
        this.t = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ypm)) {
            return false;
        }
        ypm ypmVar = (ypm) obj;
        return this.a == ypmVar.a && this.b.equals(ypmVar.b) && this.c.equals(ypmVar.c) && this.d == ypmVar.d && this.e == ypmVar.e && this.f.equals(ypmVar.f) && this.g == ypmVar.g && this.h == ypmVar.h && this.i == ypmVar.i && this.j == ypmVar.j && this.k == ypmVar.k && this.l == ypmVar.l && this.m == ypmVar.m && Intrinsics.f(this.n, ypmVar.n) && this.o == ypmVar.o && Intrinsics.f(this.p, ypmVar.p) && this.q == ypmVar.q && this.r == ypmVar.r && this.s == ypmVar.s && this.t == ypmVar.t;
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b(jg3.b(jg3.b((this.f.hashCode() + jg3.b((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.e)) * 31, 31, this.g), 31, this.h), 31, this.i), 31, this.j);
        f7w f7wVar = this.k;
        int iB2 = jg3.b((this.n.hashCode() + jg3.b(jg3.b((iB + (f7wVar == null ? 0 : f7wVar.hashCode())) * 31, 31, this.l), 31, this.m)) * 31, 31, this.o);
        Boolean bool = this.p;
        return Boolean.hashCode(this.t) + jg3.b(jg3.b(jg3.b((iB2 + (bool != null ? bool.hashCode() : 0)) * 31, 31, this.q), 31, this.r), 31, this.s);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorState(mapCameraStateMgmtType=");
        sb.append(this.a);
        sb.append(", controlsBottomSheetViewState=");
        sb.append(this.b);
        sb.append(", elevationGainBottomSheetViewState=");
        sb.append(this.c);
        sb.append(", gpsStatus=");
        sb.append(this.d);
        sb.append(", isRouteSelected=");
        sb.append(this.e);
        sb.append(", mapContentSelection=");
        sb.append(this.f);
        sb.append(", showNoRoute=");
        cy3.r(", isFullScreen=", ", isLiveShareEnabled=", sb, this.g, this.h);
        cy3.r(", isKeepScreenOnEnabled=", ", requestedSheetState=", sb, this.i, this.j);
        sb.append(this.k);
        sb.append(", showFinishConfirmation=");
        sb.append(this.l);
        sb.append(", showShareLoading=");
        sb.append(this.m);
        sb.append(", alertDialog=");
        sb.append(this.n);
        sb.append(", showSharePrivacyAlert=");
        sb.append(this.o);
        sb.append(", isRouteDownloaded=");
        sb.append(this.p);
        sb.append(", isTurnByTurnEnabled=");
        cy3.r(", isWrongTurnAlertEnabled=", ", isAudioAlertsEnabled=", sb, this.q, this.r);
        return rr4.m(", isAutoPauseEnabled=", ")", sb, this.s, this.t);
    }
}
