package defpackage;

import com.qazaqtour.model.MapIdentifier;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class npm {
    public final boolean a;
    public final boolean b;
    public final ifv c;
    public final tfg d;
    public final tfg e;
    public final sgm f;
    public final wgj g;
    public final boolean h;
    public final n2f i;
    public final MapIdentifier j;
    public final f7w k;
    public final boolean l;
    public final boolean m;
    public final xom n;
    public final e2m o;
    public final boolean p;
    public final ab9 q;
    public final boolean r;
    public final mpm s;
    public final boolean t;
    public final boolean u;
    public final boolean v;

    public npm(boolean z, boolean z2, ifv ifvVar, tfg tfgVar, tfg tfgVar2, sgm sgmVar, wgj wgjVar, boolean z3, n2f n2fVar, MapIdentifier mapIdentifier, f7w f7wVar, boolean z4, boolean z5, xom xomVar, e2m e2mVar, boolean z6, ab9 ab9Var, boolean z7, mpm mpmVar, boolean z8, boolean z9) {
        sgmVar.getClass();
        n2fVar.getClass();
        mapIdentifier.getClass();
        xomVar.getClass();
        e2mVar.getClass();
        ab9Var.getClass();
        mpmVar.getClass();
        this.a = z;
        this.b = z2;
        this.c = ifvVar;
        this.d = tfgVar;
        this.e = tfgVar2;
        this.f = sgmVar;
        this.g = wgjVar;
        this.h = z3;
        this.i = n2fVar;
        this.j = mapIdentifier;
        this.k = f7wVar;
        this.l = z4;
        this.m = z5;
        this.n = xomVar;
        this.o = e2mVar;
        this.p = z6;
        this.q = ab9Var;
        this.r = z7;
        this.s = mpmVar;
        this.t = z8;
        this.u = z9;
        this.v = sgmVar == sgm.NAVIGATOR_NEARBY_TRAILS_PIN || sgmVar == sgm.NAVIGATOR_SUGGESTED_TRAIL_PILL;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof npm)) {
            return false;
        }
        npm npmVar = (npm) obj;
        return this.a == npmVar.a && this.b == npmVar.b && Intrinsics.f(this.c, npmVar.c) && this.d.equals(npmVar.d) && this.e.equals(npmVar.e) && this.f == npmVar.f && this.g.equals(npmVar.g) && this.h == npmVar.h && this.i == npmVar.i && Intrinsics.f(this.j, npmVar.j) && this.k == npmVar.k && this.l == npmVar.l && this.m == npmVar.m && this.n == npmVar.n && Intrinsics.f(this.o, npmVar.o) && this.p == npmVar.p && Intrinsics.f(this.q, npmVar.q) && this.r == npmVar.r && this.s == npmVar.s && this.t == npmVar.t && this.u == npmVar.u;
    }

    public final int hashCode() {
        int iB = jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b);
        ifv ifvVar = this.c;
        int iHashCode = (this.j.hashCode() + ((this.i.hashCode() + jg3.b((this.g.hashCode() + ((this.f.hashCode() + fbu.b(fbu.b((iB + (ifvVar == null ? 0 : ifvVar.hashCode())) * 31, 31, this.d.b), 31, this.e.b)) * 31)) * 31, 31, this.h)) * 31)) * 31;
        f7w f7wVar = this.k;
        return Boolean.hashCode(this.u) + jg3.b((this.s.hashCode() + jg3.b((this.q.hashCode() + jg3.b((this.o.hashCode() + ((this.n.hashCode() + jg3.b(jg3.b((iHashCode + (f7wVar != null ? f7wVar.hashCode() : 0)) * 31, 31, this.l), 31, this.m)) * 31)) * 31, 31, this.p)) * 31, 31, this.r)) * 31, 31, this.t);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("NavigatorSheetViewState(isRecording=", this.a, ", isPaused=", this.b, ", selectedRoute=");
        sbE.append(this.c);
        sbE.append(", statList=");
        sbE.append(this.d);
        sbE.append(", actionList=");
        sbE.append(this.e);
        sbE.append(", mapLoadSource=");
        sbE.append(this.f);
        sbE.append(", showMapContentSelection=");
        sbE.append(this.g);
        sbE.append(", showOffRouteDialog=");
        sbE.append(this.h);
        sbE.append(", gpsStatus=");
        sbE.append(this.i);
        sbE.append(", mapIdentifier=");
        sbE.append(this.j);
        sbE.append(", requestedSheetState=");
        sbE.append(this.k);
        sbE.append(", showFinishConfirmationDialog=");
        sbE.append(this.l);
        sbE.append(", showShareLoading=");
        sbE.append(this.m);
        sbE.append(", sheetPage=");
        sbE.append(this.n);
        sbE.append(", alertDialog=");
        sbE.append(this.o);
        sbE.append(", showSharePrivacyAlert=");
        sbE.append(this.p);
        sbE.append(", deviceIntegrationNavigatorState=");
        sbE.append(this.q);
        sbE.append(", showAutoPauseNewBadge=");
        sbE.append(this.r);
        sbE.append(", routePreview=");
        sbE.append(this.s);
        sbE.append(", hasCurrentRoute=");
        sbE.append(this.t);
        sbE.append(", isPostStartStatsEnabled=");
        return u.m(")", sbE, this.u);
    }
}
