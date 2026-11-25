package defpackage;

import com.alltrails.shared.premium.upsell.ui.embedded.EmbeddedUpsell;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kz7 implements wgc {
    public final /* synthetic */ kx7 a;

    public kz7(kx7 kx7Var) {
        this.a = kx7Var;
    }

    @Override // defpackage.wgc
    public final xgc a(EmbeddedUpsell.FeatureManaged featureManaged) {
        kx7 kx7Var = this.a;
        p28 p28Var = kx7Var.b;
        j6b j6bVar = (j6b) p28Var.r3.get();
        hz0 hz0Var = (hz0) p28Var.T2.get();
        lz7 lz7Var = (lz7) kx7Var.e;
        return new xgc(featureManaged, j6bVar, hz0Var, (s5a) lz7Var.p.get(), (ctx) p28Var.Mb.get(), lz7Var.c());
    }
}
