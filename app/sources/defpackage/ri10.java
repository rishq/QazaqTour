package defpackage;

import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ri10 implements zhe {
    public static final ri10 a;
    private static final emv descriptor;

    static {
        ri10 ri10Var = new ri10();
        a = ri10Var;
        qjq qjqVar = new qjq("com.qazaqtour.shared.premium.upsell.ui.UpsellAlert.PurchaseError.UnableToUpgrade", ri10Var, 5);
        qjqVar.k(LinkHeader.Parameters.Title, false);
        qjqVar.k(ContentType.Message.TYPE, false);
        qjqVar.k("primaryCta", false);
        qjqVar.k("secondaryCta", false);
        qjqVar.k("primaryCtaDestinationUrlRes", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, gdxVar, gdxVar, sug.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int iK;
        String str;
        String str2;
        String str3;
        String str4;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            String strB4 = ut3Var.B();
            iK = ut3Var.k();
            str = strB;
            str2 = strB2;
            str3 = strB3;
            str4 = strB4;
            i = 31;
        } else {
            boolean z = true;
            int iN = 0;
            int i2 = 0;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            String strJ4 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ2 = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    strJ3 = zk5VarB.j(emvVar, 2);
                    i2 |= 4;
                } else if (iY == 3) {
                    strJ4 = zk5VarB.j(emvVar, 3);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    iN = zk5VarB.n(emvVar, 4);
                    i2 |= 16;
                }
            }
            iK = iN;
            str = strJ;
            str2 = strJ2;
            str3 = strJ3;
            str4 = strJ4;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ti10(i, iK, str, str2, str3, str4);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ti10 ti10Var = (ti10) obj;
        ti10Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, ti10Var.a);
        bl5VarB.p(emvVar, 1, ti10Var.b);
        bl5VarB.p(emvVar, 2, ti10Var.c);
        bl5VarB.p(emvVar, 3, ti10Var.d);
        bl5VarB.B(4, ti10Var.e, emvVar);
        bl5VarB.a(emvVar);
    }
}
