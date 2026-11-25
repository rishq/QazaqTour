package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class eka implements zhe {
    public static final eka a;
    private static final emv descriptor;

    static {
        eka ekaVar = new eka();
        a = ekaVar;
        qjq qjqVar = new qjq("cover", ekaVar, 6);
        qjqVar.k("id", false);
        qjqVar.k("durationMs", true);
        qjqVar.k("theme", false);
        qjqVar.k("eyebrow", true);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("artwork", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(ojj.a), ola.a, cn3.V(gdxVar), cn3.V(gdxVar), aka.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        cka ckaVar;
        int i;
        String str;
        String str2;
        qla qlaVar;
        Long l;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            Long l2 = (Long) ut3Var.l(emvVar, 1, ojj.a);
            qla qlaVar2 = (qla) ut3Var.A(emvVar, 2, ola.a, null);
            gdx gdxVar = gdx.a;
            String str4 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 4, gdxVar);
            ckaVar = (cka) ut3Var.A(emvVar, 5, aka.a, null);
            i = 63;
            str = str4;
            str2 = str5;
            qlaVar = qlaVar2;
            l = l2;
            str3 = strB;
        } else {
            int i2 = 0;
            boolean z = true;
            cka ckaVar2 = null;
            String str6 = null;
            String str7 = null;
            qla qlaVar3 = null;
            Long l3 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        strJ = zk5VarB.j(emvVar, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        l3 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                        i2 |= 2;
                        break;
                    case 2:
                        qlaVar3 = (qla) zk5VarB.A(emvVar, 2, ola.a, qlaVar3);
                        i2 |= 4;
                        break;
                    case 3:
                        str6 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i2 |= 8;
                        break;
                    case 4:
                        str7 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i2 |= 16;
                        break;
                    case 5:
                        ckaVar2 = (cka) zk5VarB.A(emvVar, 5, aka.a, ckaVar2);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            ckaVar = ckaVar2;
            i = i2;
            str = str6;
            str2 = str7;
            qlaVar = qlaVar3;
            l = l3;
            str3 = strJ;
        }
        zk5VarB.a(emvVar);
        return new gka(i, str3, l, qlaVar, str, str2, ckaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        gka gkaVar = (gka) obj;
        gkaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = gkaVar.a;
        String str2 = gkaVar.e;
        String str3 = gkaVar.d;
        Long l = gkaVar.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l);
        }
        bl5VarB.k(emvVar, 2, ola.a, gkaVar.c);
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str2);
        }
        bl5VarB.k(emvVar, 5, aka.a, gkaVar.f);
        bl5VarB.a(emvVar);
    }
}
