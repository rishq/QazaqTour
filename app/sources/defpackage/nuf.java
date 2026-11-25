package defpackage;

import android.net.ConnectivityManager;
import com.qazaqtour.qazaqtour.ui.explore.TrailDetailsActivity;
import com.qazaqtour.parks.download.alert.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class nuf extends z13 {
    public boolean q = false;

    public nuf() {
        addOnContextAvailableListener(new luf((TrailDetailsActivity) this, (byte) 4));
    }

    @Override // defpackage.z13
    public final void t() {
        if (this.q) {
            return;
        }
        this.q = true;
        amz amzVar = (amz) C();
        TrailDetailsActivity trailDetailsActivity = (TrailDetailsActivity) this;
        lx7 lx7Var = (lx7) amzVar;
        p28 p28Var = lx7Var.c;
        trailDetailsActivity.h = (ast) p28Var.n6.get();
        trailDetailsActivity.k = (ofy) p28Var.c3.get();
        trailDetailsActivity.l = (ConnectivityManager) p28Var.W2.get();
        trailDetailsActivity.m = (s0o) p28Var.N3.get();
        trailDetailsActivity.n = lx7Var.b();
        trailDetailsActivity.s = (ti00) p28Var.r5.get();
        trailDetailsActivity.t = (x710) p28Var.Ac.get();
        trailDetailsActivity.u = (xyb) p28Var.ea.get();
        il9.a(p28Var.W3);
        trailDetailsActivity.v = lx7Var.g();
        trailDetailsActivity.w = (hi8) lx7Var.J.get();
        trailDetailsActivity.x = (lce) lx7Var.d.g.get();
        trailDetailsActivity.y = (akz) p28Var.od.get();
        trailDetailsActivity.z = (baw) p28Var.S8.get();
        trailDetailsActivity.A = (s9) p28Var.V2.get();
        trailDetailsActivity.B = (jht) lx7Var.L.get();
        trailDetailsActivity.C = (tlz) p28Var.h3.get();
        ast astVar = (ast) p28Var.n6.get();
        sfk sfkVar = (sfk) p28Var.E5.get();
        vyx vyxVar = (vyx) p28Var.W3.get();
        astVar.getClass();
        sfkVar.getClass();
        vyxVar.getClass();
        trailDetailsActivity.D = new d810((q810) p28Var.M7.get(), (ofy) p28Var.c3.get(), new vu4((ofy) p28Var.c3.get(), new qdf((hz0) p28Var.T2.get(), (byte) 1)), new a((ofy) p28Var.c3.get(), (ybp) p28Var.E7.get(), (to6) p28Var.L2.get(), (l9p) lx7Var.M.get()), new com.qazaqtour.area.download.ui.alert.a((sz1) lx7Var.N.get()));
        trailDetailsActivity.E = (io6) p28Var.M2.get();
        trailDetailsActivity.F = (io6) p28Var.x8.get();
    }
}
