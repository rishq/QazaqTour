package defpackage;

import com.alltrails.shared.premium.upsell.ui.embedded.EmbeddedUpsell;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a18 implements ghv {
    public final /* synthetic */ kx7 a;

    public a18(kx7 kx7Var) {
        this.a = kx7Var;
    }

    @Override // defpackage.ghv
    public final jhv a(EmbeddedUpsell.SelfManaged selfManaged) {
        kx7 kx7Var = this.a;
        zoe zoeVar = (zoe) ((y08) kx7Var.d).V1.get();
        p28 p28Var = kx7Var.b;
        return new jhv(selfManaged, zoeVar, (j6b) p28Var.r3.get(), (hz0) p28Var.T2.get(), ((d18) kx7Var.e).d());
    }
}
