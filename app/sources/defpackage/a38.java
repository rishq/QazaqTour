package defpackage;

import com.qazaqtour.shared.premium.upsell.ui.embedded.EmbeddedUpsell;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a38 implements ghv {
    public final /* synthetic */ k28 a;

    public a38(k28 k28Var) {
        this.a = k28Var;
    }

    @Override // defpackage.ghv
    public final jhv a(EmbeddedUpsell.SelfManaged selfManaged) {
        k28 k28Var = this.a;
        c38 c38Var = (c38) k28Var.d;
        zoe zoeVar = (zoe) c38Var.M.get();
        p28 p28Var = k28Var.b;
        return new jhv(selfManaged, zoeVar, (j6b) p28Var.r3.get(), (hz0) p28Var.T2.get(), c38Var.a());
    }
}
