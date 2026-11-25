package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.CoreConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ud20 extends ntw {
    public static final fzq B = new fzq(giv.q, vxr.q, 19);
    public final uhl A;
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

    public ud20(String str, Map map, jdx jdxVar, cdx cdxVar, ml9 ml9Var, bxu bxuVar, ujj ujjVar, ujj ujjVar2, jdx jdxVar2, fjr fjrVar, lg3 lg3Var, ujj ujjVar3, ksy ksyVar, rl9 rl9Var, ujj ujjVar4, rl9 rl9Var2, rl9 rl9Var3) {
        super(str, "vector", map);
        vlf vlfVar = vlf.t;
        this.m = b.d(jdxVar, vlfVar);
        this.n = b.d(cdxVar, vlfVar);
        this.o = b.d(ml9Var, vlfVar);
        this.p = b.d(bxuVar, vlfVar);
        this.q = b.d(ujjVar, vlfVar);
        this.r = b.d(ujjVar2, vlfVar);
        this.s = b.d(jdxVar2, vlfVar);
        this.t = b.d(fjrVar, vlfVar);
        this.u = b.d(lg3Var, vlfVar);
        this.v = b.d(ujjVar3, vlfVar);
        this.w = b.d(ksyVar, vlfVar);
        this.x = b.d(rl9Var, vlfVar);
        this.y = b.d(ujjVar4, vlfVar);
        this.z = b.d(rl9Var2, vlfVar);
        this.A = b.d(rl9Var3, vlfVar);
    }

    @Override // defpackage.ntw
    public final void a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1831049088);
        if ((i & 11) == 2 && wceVar.W()) {
            wceVar.w0();
        } else {
            uhl uhlVar = this.m;
            mth mthVar = this.k;
            s7j.a(mthVar, uhlVar, RtspHeaders.Values.URL, wceVar, 384);
            s7j.a(mthVar, this.n, "tiles", wceVar, 384);
            s7j.a(mthVar, this.o, "bounds", wceVar, 384);
            s7j.a(mthVar, this.p, "scheme", wceVar, 384);
            s7j.a(mthVar, this.q, "minzoom", wceVar, 384);
            s7j.a(mthVar, this.r, "maxzoom", wceVar, 384);
            s7j.a(mthVar, this.s, "attribution", wceVar, 384);
            s7j.a(mthVar, this.t, "promoteId", wceVar, 384);
            s7j.a(mthVar, this.u, "volatile", wceVar, 384);
            uhl uhlVar2 = this.v;
            mtw mtwVar = this.l;
            s7j.a(mtwVar, uhlVar2, "prefetch-zoom-delta", wceVar, 384);
            s7j.a(mtwVar, this.w, "tile-cache-budget", wceVar, 384);
            s7j.a(mtwVar, this.x, "minimum-tile-update-interval", wceVar, 384);
            s7j.a(mtwVar, this.y, "max-overscale-factor-for-parent-tiles", wceVar, 384);
            s7j.a(mtwVar, this.z, "tile-requests-delay", wceVar, 384);
            s7j.a(mtwVar, this.A, "tile-network-requests-delay", wceVar, 384);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new a2(this, i, (byte) 14);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ud20.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        ud20 ud20Var = (ud20) obj;
        return Intrinsics.f(this.a, ud20Var.a) && Intrinsics.f((jdx) ((nqw) this.m).getValue(), (jdx) ((nqw) ud20Var.m).getValue()) && Intrinsics.f((cdx) ((nqw) this.n).getValue(), (cdx) ((nqw) ud20Var.n).getValue()) && Intrinsics.f((ml9) ((nqw) this.o).getValue(), (ml9) ((nqw) ud20Var.o).getValue()) && Intrinsics.f((bxu) ((nqw) this.p).getValue(), (bxu) ((nqw) ud20Var.p).getValue()) && Intrinsics.f((ujj) ((nqw) this.q).getValue(), (ujj) ((nqw) ud20Var.q).getValue()) && Intrinsics.f((ujj) ((nqw) this.r).getValue(), (ujj) ((nqw) ud20Var.r).getValue()) && Intrinsics.f((jdx) ((nqw) this.s).getValue(), (jdx) ((nqw) ud20Var.s).getValue()) && Intrinsics.f((fjr) ((nqw) this.t).getValue(), (fjr) ((nqw) ud20Var.t).getValue()) && Intrinsics.f((lg3) ((nqw) this.u).getValue(), (lg3) ((nqw) ud20Var.u).getValue()) && Intrinsics.f((ujj) ((nqw) this.v).getValue(), (ujj) ((nqw) ud20Var.v).getValue()) && Intrinsics.f((ksy) ((nqw) this.w).getValue(), (ksy) ((nqw) ud20Var.w).getValue()) && Intrinsics.f((rl9) ((nqw) this.x).getValue(), (rl9) ((nqw) ud20Var.x).getValue()) && Intrinsics.f((ujj) ((nqw) this.y).getValue(), (ujj) ((nqw) ud20Var.y).getValue()) && Intrinsics.f((rl9) ((nqw) this.z).getValue(), (rl9) ((nqw) ud20Var.z).getValue()) && Intrinsics.f((rl9) ((nqw) this.A).getValue(), (rl9) ((nqw) ud20Var.A).getValue());
    }

    public final int hashCode() {
        return Objects.hash(this.a, (jdx) ((nqw) this.m).getValue(), (cdx) ((nqw) this.n).getValue(), (ml9) ((nqw) this.o).getValue(), (bxu) ((nqw) this.p).getValue(), (ujj) ((nqw) this.q).getValue(), (ujj) ((nqw) this.r).getValue(), (jdx) ((nqw) this.s).getValue(), (fjr) ((nqw) this.t).getValue(), (lg3) ((nqw) this.u).getValue(), (ujj) ((nqw) this.v).getValue(), (ksy) ((nqw) this.w).getValue(), (rl9) ((nqw) this.x).getValue(), (ujj) ((nqw) this.y).getValue(), (rl9) ((nqw) this.z).getValue(), (rl9) ((nqw) this.A).getValue());
    }

    public final String toString() {
        return "VectorSourceState(sourceId=" + this.a + ", url=" + ((jdx) ((nqw) this.m).getValue()) + ", tiles=" + ((cdx) ((nqw) this.n).getValue()) + ", bounds=" + ((ml9) ((nqw) this.o).getValue()) + ", scheme=" + ((bxu) ((nqw) this.p).getValue()) + ", minZoom=" + ((ujj) ((nqw) this.q).getValue()) + ", maxZoom=" + ((ujj) ((nqw) this.r).getValue()) + ", attribution=" + ((jdx) ((nqw) this.s).getValue()) + ", promoteId=" + ((fjr) ((nqw) this.t).getValue()) + ", volatile=" + ((lg3) ((nqw) this.u).getValue()) + ", prefetchZoomDelta=" + ((ujj) ((nqw) this.v).getValue()) + ", tileCacheBudget=" + ((ksy) ((nqw) this.w).getValue()) + ", minimumTileUpdateInterval=" + ((rl9) ((nqw) this.x).getValue()) + ", maxOverscaleFactorForParentTiles=" + ((ujj) ((nqw) this.y).getValue()) + ", tileRequestsDelay=" + ((rl9) ((nqw) this.z).getValue()) + ", tileNetworkRequestsDelay=" + ((rl9) ((nqw) this.A).getValue()) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ud20(String str) {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        jdx jdxVar = jdx.b;
        cdx cdxVar = cdx.b;
        ml9 ml9Var = ml9.b;
        bxu bxuVar = bxu.b;
        ujj ujjVar = ujj.b;
        fjr fjrVar = fjr.b;
        lg3 lg3Var = lg3.b;
        ksy ksyVar = ksy.b;
        rl9 rl9Var = rl9.b;
        this(str, aaaVar, jdxVar, cdxVar, ml9Var, bxuVar, ujjVar, ujjVar, jdxVar, fjrVar, lg3Var, ujjVar, ksyVar, rl9Var, ujjVar, rl9Var, rl9Var);
    }
}
