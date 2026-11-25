package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.CoreConstants;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xje extends ntw {
    public static final fzq C = new fzq(va1.v, zoa.s, 19);
    public final uhl A;
    public final uhl B;
    public final uhl m;
    public final uhl n;
    public final uhl o;
    public final uhl p;
    public final uhl q;
    public final uhl r;
    public final uhl s;
    public final uhl t;
    public final uhl u;
    public final uhl v;
    public final uhl w;
    public final uhl x;
    public final uhl y;
    public final uhl z;

    public xje(String str, Map map, lje ljeVar, ujj ujjVar, ujj ujjVar2, jdx jdxVar, ujj ujjVar3, rl9 rl9Var, lg3 lg3Var, ujj ujjVar4, ujj ujjVar5, ujj ujjVar6, tr4 tr4Var, lg3 lg3Var2, lg3 lg3Var3, fjr fjrVar, lg3 lg3Var4, ujj ujjVar7, ksy ksyVar) {
        super(str, "geojson", map, ljeVar);
        vlf vlfVar = vlf.t;
        this.m = b.d(ujjVar, vlfVar);
        this.n = b.d(ujjVar2, vlfVar);
        this.o = b.d(jdxVar, vlfVar);
        this.p = b.d(ujjVar3, vlfVar);
        this.q = b.d(rl9Var, vlfVar);
        this.r = b.d(lg3Var, vlfVar);
        this.s = b.d(ujjVar4, vlfVar);
        this.t = b.d(ujjVar5, vlfVar);
        this.u = b.d(ujjVar6, vlfVar);
        this.v = b.d(tr4Var, vlfVar);
        this.w = b.d(lg3Var2, vlfVar);
        this.x = b.d(lg3Var3, vlfVar);
        this.y = b.d(fjrVar, vlfVar);
        this.z = b.d(lg3Var4, vlfVar);
        this.A = b.d(ujjVar7, vlfVar);
        this.B = b.d(ksyVar, vlfVar);
    }

    @Override // defpackage.ntw
    public final void a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1387984662);
        if ((i & 11) == 2 && wceVar.W()) {
            wceVar.w0();
        } else {
            uhl uhlVar = this.m;
            mth mthVar = this.k;
            s7j.a(mthVar, uhlVar, "maxzoom", wceVar, 384);
            s7j.a(mthVar, this.n, "minzoom", wceVar, 384);
            s7j.a(mthVar, this.o, "attribution", wceVar, 384);
            s7j.a(mthVar, this.p, "buffer", wceVar, 384);
            s7j.a(mthVar, this.q, "tolerance", wceVar, 384);
            s7j.a(mthVar, this.r, "cluster", wceVar, 384);
            s7j.a(mthVar, this.s, "clusterRadius", wceVar, 384);
            s7j.a(mthVar, this.t, "clusterMaxZoom", wceVar, 384);
            s7j.a(mthVar, this.u, "clusterMinPoints", wceVar, 384);
            s7j.a(mthVar, this.v, "clusterProperties", wceVar, 384);
            s7j.a(mthVar, this.w, "lineMetrics", wceVar, 384);
            s7j.a(mthVar, this.x, "generateId", wceVar, 384);
            s7j.a(mthVar, this.y, "promoteId", wceVar, 384);
            s7j.a(mthVar, this.z, "autoMaxZoom", wceVar, 384);
            uhl uhlVar2 = this.A;
            mtw mtwVar = this.l;
            s7j.a(mtwVar, uhlVar2, "prefetch-zoom-delta", wceVar, 384);
            s7j.a(mtwVar, this.B, "tile-cache-budget", wceVar, 384);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new im4(this, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!xje.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        xje xjeVar = (xje) obj;
        return Intrinsics.f(this.a, xjeVar.a) && Intrinsics.f(this.h, xjeVar.h) && Intrinsics.f((ujj) ((nqw) this.m).getValue(), (ujj) ((nqw) xjeVar.m).getValue()) && Intrinsics.f((ujj) ((nqw) this.n).getValue(), (ujj) ((nqw) xjeVar.n).getValue()) && Intrinsics.f((jdx) ((nqw) this.o).getValue(), (jdx) ((nqw) xjeVar.o).getValue()) && Intrinsics.f((ujj) ((nqw) this.p).getValue(), (ujj) ((nqw) xjeVar.p).getValue()) && Intrinsics.f((rl9) ((nqw) this.q).getValue(), (rl9) ((nqw) xjeVar.q).getValue()) && Intrinsics.f((lg3) ((nqw) this.r).getValue(), (lg3) ((nqw) xjeVar.r).getValue()) && Intrinsics.f((ujj) ((nqw) this.s).getValue(), (ujj) ((nqw) xjeVar.s).getValue()) && Intrinsics.f((ujj) ((nqw) this.t).getValue(), (ujj) ((nqw) xjeVar.t).getValue()) && Intrinsics.f((ujj) ((nqw) this.u).getValue(), (ujj) ((nqw) xjeVar.u).getValue()) && Intrinsics.f((tr4) ((nqw) this.v).getValue(), (tr4) ((nqw) xjeVar.v).getValue()) && Intrinsics.f((lg3) ((nqw) this.w).getValue(), (lg3) ((nqw) xjeVar.w).getValue()) && Intrinsics.f((lg3) ((nqw) this.x).getValue(), (lg3) ((nqw) xjeVar.x).getValue()) && Intrinsics.f((fjr) ((nqw) this.y).getValue(), (fjr) ((nqw) xjeVar.y).getValue()) && Intrinsics.f((lg3) ((nqw) this.z).getValue(), (lg3) ((nqw) xjeVar.z).getValue()) && Intrinsics.f((ujj) ((nqw) this.A).getValue(), (ujj) ((nqw) xjeVar.A).getValue()) && Intrinsics.f((ksy) ((nqw) this.B).getValue(), (ksy) ((nqw) xjeVar.B).getValue());
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.h, (ujj) ((nqw) this.m).getValue(), (ujj) ((nqw) this.n).getValue(), (jdx) ((nqw) this.o).getValue(), (ujj) ((nqw) this.p).getValue(), (rl9) ((nqw) this.q).getValue(), (lg3) ((nqw) this.r).getValue(), (ujj) ((nqw) this.s).getValue(), (ujj) ((nqw) this.t).getValue(), (ujj) ((nqw) this.u).getValue(), (tr4) ((nqw) this.v).getValue(), (lg3) ((nqw) this.w).getValue(), (lg3) ((nqw) this.x).getValue(), (fjr) ((nqw) this.y).getValue(), (lg3) ((nqw) this.z).getValue(), (ujj) ((nqw) this.A).getValue(), (ksy) ((nqw) this.B).getValue());
    }

    public final void j(lje ljeVar) {
        ljeVar.getClass();
        if (Intrinsics.f(this.h, ljeVar)) {
            return;
        }
        this.h = ljeVar;
        this.g.mo44trySendJP2dKIU(ljeVar);
    }

    public final String toString() {
        return "GeoJsonSourceState(sourceId=" + this.a + ", maxZoom=" + ((ujj) ((nqw) this.m).getValue()) + ", minZoom=" + ((ujj) ((nqw) this.n).getValue()) + ", attribution=" + ((jdx) ((nqw) this.o).getValue()) + ", buffer=" + ((ujj) ((nqw) this.p).getValue()) + ", tolerance=" + ((rl9) ((nqw) this.q).getValue()) + ", cluster=" + ((lg3) ((nqw) this.r).getValue()) + ", clusterRadius=" + ((ujj) ((nqw) this.s).getValue()) + ", clusterMaxZoom=" + ((ujj) ((nqw) this.t).getValue()) + ", clusterMinPoints=" + ((ujj) ((nqw) this.u).getValue()) + ", clusterProperties=" + ((tr4) ((nqw) this.v).getValue()) + ", lineMetrics=" + ((lg3) ((nqw) this.w).getValue()) + ", generateId=" + ((lg3) ((nqw) this.x).getValue()) + ", promoteId=" + ((fjr) ((nqw) this.y).getValue()) + ", autoMaxZoom=" + ((lg3) ((nqw) this.z).getValue()) + ", prefetchZoomDelta=" + ((ujj) ((nqw) this.A).getValue()) + ", tileCacheBudget=" + ((ksy) ((nqw) this.B).getValue()) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public xje(String str) {
        str.getClass();
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        ujj ujjVar = ujj.b;
        jdx jdxVar = jdx.b;
        rl9 rl9Var = rl9.b;
        lg3 lg3Var = lg3.b;
        this(str, aaaVar, lje.b, ujjVar, ujjVar, jdxVar, ujjVar, rl9Var, lg3Var, ujjVar, ujjVar, ujjVar, tr4.b, lg3Var, lg3Var, fjr.b, lg3Var, ujjVar, ksy.b);
    }
}
