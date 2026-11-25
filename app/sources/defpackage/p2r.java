package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p2r implements zhe {
    public static final p2r a;
    private static final emv descriptor;

    static {
        p2r p2rVar = new p2r();
        a = p2rVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.purchases.domain.subscription.PremiumOffer.Special.Discount", p2rVar, 3);
        qjqVar.k("productId", false);
        qjqVar.k("offerId", false);
        qjqVar.k("campaignId", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{o20.a, f20.a, gdx.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        String strB;
        int i;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            q20 q20Var = (q20) ut3Var.A(emvVar, 0, o20.a, null);
            str = q20Var != null ? q20Var.a : null;
            h20 h20Var = (h20) ut3Var.A(emvVar, 1, f20.a, null);
            str2 = h20Var != null ? h20Var.a : null;
            strB = ut3Var.B();
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            str = null;
            String strJ = null;
            String str3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    q20 q20Var2 = (q20) zk5VarB.A(emvVar, 0, o20.a, str != null ? new q20(str) : null);
                    str = q20Var2 != null ? q20Var2.a : null;
                    i2 |= 1;
                } else if (iY == 1) {
                    h20 h20Var2 = (h20) zk5VarB.A(emvVar, 1, f20.a, str3 != null ? new h20(str3) : null);
                    str3 = h20Var2 != null ? h20Var2.a : null;
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 2);
                    i2 |= 4;
                }
            }
            strB = strJ;
            i = i2;
            str2 = str3;
        }
        zk5VarB.a(emvVar);
        return new r2r(str, i, str2, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        r2r r2rVar = (r2r) obj;
        r2rVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        o20 o20Var = o20.a;
        String str = r2rVar.a;
        String str2 = r2rVar.c;
        bl5VarB.k(emvVar, 0, o20Var, new q20(str));
        bl5VarB.k(emvVar, 1, f20.a, new h20(r2rVar.b));
        if (bl5VarB.e(emvVar) || !Intrinsics.f(str2, "")) {
            bl5VarB.p(emvVar, 2, str2);
        }
        bl5VarB.a(emvVar);
    }
}
