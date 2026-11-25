package defpackage;

import com.qazaqtour.shared.premium.upsell.ui.embedded.EmbeddedUpsell;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b38 implements wgc {
    public final /* synthetic */ k28 a;

    public b38(k28 k28Var) {
        this.a = k28Var;
    }

    @Override // defpackage.wgc
    public final xgc a(EmbeddedUpsell.FeatureManaged featureManaged) {
        k28 k28Var = this.a;
        p28 p28Var = k28Var.b;
        j6b j6bVar = (j6b) p28Var.r3.get();
        hz0 hz0Var = (hz0) p28Var.T2.get();
        c38 c38Var = (c38) k28Var.d;
        return new xgc(featureManaged, j6bVar, hz0Var, (s5a) c38Var.C.get(), (ctx) p28Var.Mb.get(), c38Var.a());
    }
}
