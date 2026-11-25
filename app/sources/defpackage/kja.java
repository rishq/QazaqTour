package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kja implements zhe {
    public static final kja a;
    private static final emv descriptor;

    static {
        kja kjaVar = new kja();
        a = kjaVar;
        qjq qjqVar = new qjq("com.qazaqtour.feature.yearinreview.data.service.EndpointReelsActive.Response.EntryCard", kjaVar, 7);
        qjqVar.k(LinkHeader.Parameters.Title, false);
        qjqVar.k("subtitle", false);
        qjqVar.k("ctaLabel", false);
        qjqVar.k("badgeImageLight", false);
        qjqVar.k("badgeImageDark", false);
        qjqVar.k("backgroundColor", true);
        qjqVar.k("backgroundImage", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        nja njaVar = nja.a;
        return new egh[]{gdxVar, gdxVar, gdxVar, njaVar, njaVar, cn3.V(gdxVar), cn3.V(njaVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        pja pjaVar;
        int i;
        String str;
        pja pjaVar2;
        pja pjaVar3;
        String str2;
        String str3;
        String str4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i2 = 6;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            nja njaVar = nja.a;
            pja pjaVar4 = (pja) ut3Var.A(emvVar, 3, njaVar, null);
            pja pjaVar5 = (pja) ut3Var.A(emvVar, 4, njaVar, null);
            String str5 = (String) ut3Var.l(emvVar, 5, gdx.a);
            pjaVar = (pja) ut3Var.l(emvVar, 6, njaVar);
            i = 127;
            str = str5;
            pjaVar2 = pjaVar4;
            pjaVar3 = pjaVar5;
            str2 = strB;
            str3 = strB2;
            str4 = strB3;
        } else {
            boolean z = true;
            pja pjaVar6 = null;
            String str6 = null;
            pja pjaVar7 = null;
            pja pjaVar8 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            int i3 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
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
                        pjaVar7 = (pja) zk5VarB.A(emvVar, 3, nja.a, pjaVar7);
                        i3 |= 8;
                        break;
                    case 4:
                        pjaVar8 = (pja) zk5VarB.A(emvVar, 4, nja.a, pjaVar8);
                        i3 |= 16;
                        break;
                    case 5:
                        str6 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i3 |= 32;
                        continue;
                    case 6:
                        pjaVar6 = (pja) zk5VarB.l(emvVar, i2, nja.a);
                        i3 |= 64;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 6;
            }
            pjaVar = pjaVar6;
            i = i3;
            str = str6;
            pjaVar2 = pjaVar7;
            pjaVar3 = pjaVar8;
            str2 = strJ;
            str3 = strJ2;
            str4 = strJ3;
        }
        zk5VarB.a(emvVar);
        return new mja(i, str2, str3, str4, pjaVar2, pjaVar3, str, pjaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mja mjaVar = (mja) obj;
        mjaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = mjaVar.a;
        pja pjaVar = mjaVar.g;
        String str2 = mjaVar.f;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.p(emvVar, 1, mjaVar.b);
        bl5VarB.p(emvVar, 2, mjaVar.c);
        nja njaVar = nja.a;
        bl5VarB.k(emvVar, 3, njaVar, mjaVar.d);
        bl5VarB.k(emvVar, 4, njaVar, mjaVar.e);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || pjaVar != null) {
            bl5VarB.q(emvVar, 6, njaVar, pjaVar);
        }
        bl5VarB.a(emvVar);
    }
}
