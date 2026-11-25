package defpackage;

import com.alltrails.alltrails.apiclient.IAllTrailsService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f2b implements vpi, pe5, uin {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f2b(ihq ihqVar, int i) {
        this.c = ihqVar;
        this.b = i;
    }

    @Override // defpackage.pe5
    public void d(ee5 ee5Var) {
        z420 z420Var = (z420) this.c;
        hvp hvpVar = new hvp("UserProfileWorker", "updateMe");
        IAllTrailsService iAllTrailsService = z420Var.w;
        boolean z = this.b;
        cn1.k0(ln1.l0(z ? iAllTrailsService.me(syx.a) : iAllTrailsService.getMe()), new woi(ee5Var, (byte) 2), null, new u81((Object) z420Var, z, (Object) hvpVar, (Object) ee5Var, (byte) 12), 2);
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        wq10 wq10Var;
        ba20 ba20Var = (ba20) this.c;
        hm2 hm2Var = ba20Var.u;
        if (hm2Var.k.t() && (wq10Var = (wq10) ba20Var.c0(hm2Var.k.p()).e(null)) != null) {
            boolean z = this.b;
            wq10Var.setMetric(z);
            wq10Var.setMarkedForSync(true);
            m930 m930Var = hm2Var.l;
            fhz.p((m930) m930Var.c, new le2((Object) m930Var, z, (byte) 0));
            ba20Var.i0(wq10Var).e(null);
        }
        ihnVar.a();
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        avy avyVar = ((ihq) this.c).a;
        ((xhq) obj).l(this.b ? 1 : 0);
    }

    public /* synthetic */ f2b(ba20 ba20Var, boolean z) {
        this.c = ba20Var;
        this.b = z;
    }

    public /* synthetic */ f2b(boolean z, z420 z420Var) {
        this.b = z;
        this.c = z420Var;
    }
}
