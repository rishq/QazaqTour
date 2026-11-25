package defpackage;

import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class li10 implements zhe {
    public static final li10 a;
    private static final emv descriptor;

    static {
        li10 li10Var = new li10();
        a = li10Var;
        qjq qjqVar = new qjq("com.qazaqtour.shared.premium.upsell.ui.UpsellAlert.PurchaseError.CrossPlatform", li10Var, 6);
        qjqVar.k(LinkHeader.Parameters.Title, false);
        qjqVar.k(ContentType.Message.TYPE, false);
        qjqVar.k("primaryCta", false);
        qjqVar.k("secondaryCta", false);
        qjqVar.k("primaryCtaDestinationUrlRes", false);
        qjqVar.k("forceExternal", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, gdxVar, gdxVar, sug.a, ig3.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        boolean zV;
        String str;
        String str2;
        String str3;
        String str4;
        int i;
        int i2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            String strB4 = ut3Var.B();
            int iK = ut3Var.k();
            zV = ut3Var.v();
            str = strB;
            str2 = strB2;
            str3 = strB3;
            str4 = strB4;
            i = iK;
            i2 = 63;
        } else {
            boolean z = true;
            boolean zE = false;
            int iN = 0;
            int i3 = 0;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            String strJ4 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        strJ = zk5VarB.j(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        strJ2 = zk5VarB.j(emvVar, 1);
                        i3 |= 2;
                        break;
                    case 2:
                        strJ3 = zk5VarB.j(emvVar, 2);
                        i3 |= 4;
                        break;
                    case 3:
                        strJ4 = zk5VarB.j(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        iN = zk5VarB.n(emvVar, 4);
                        i3 |= 16;
                        break;
                    case 5:
                        zE = zk5VarB.E(emvVar, 5);
                        i3 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            zV = zE;
            str = strJ;
            str2 = strJ2;
            str3 = strJ3;
            str4 = strJ4;
            i = iN;
            i2 = i3;
        }
        zk5VarB.a(emvVar);
        return new ni10(i2, i, str, str2, str3, str4, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ni10 ni10Var = (ni10) obj;
        ni10Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = ni10Var.a;
        boolean z = ni10Var.f;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.p(emvVar, 1, ni10Var.b);
        bl5VarB.p(emvVar, 2, ni10Var.c);
        bl5VarB.p(emvVar, 3, ni10Var.d);
        bl5VarB.B(4, ni10Var.e, emvVar);
        if (bl5VarB.e(emvVar) || z) {
            bl5VarB.j(emvVar, 5, z);
        }
        bl5VarB.a(emvVar);
    }
}
