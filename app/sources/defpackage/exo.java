package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class exo implements zhe {
    public static final exo a;
    private static final emv descriptor;

    static {
        exo exoVar = new exo();
        a = exoVar;
        qjq qjqVar = new qjq("header-content", exoVar, 6);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("titleHtml", true);
        qjqVar.k("paragraph", true);
        qjqVar.k("sponsoredCta", true);
        qjqVar.k("sectionId", true);
        qjqVar.k("eventProperties", true);
        qjqVar.l(new kb0((byte) 4));
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(yyw.a), cn3.V(gdxVar), cn3.V(v8v.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        x8v x8vVar;
        azw azwVar;
        int i;
        String str2;
        String str3;
        String str4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str5 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str7 = (String) ut3Var.l(emvVar, 2, gdxVar);
            azw azwVar2 = (azw) ut3Var.l(emvVar, 3, yyw.a);
            str = (String) ut3Var.l(emvVar, 4, gdxVar);
            x8vVar = (x8v) ut3Var.l(emvVar, 5, v8v.a);
            azwVar = azwVar2;
            i = 63;
            str2 = str7;
            str3 = str6;
            str4 = str5;
        } else {
            String str8 = null;
            x8v x8vVar2 = null;
            azw azwVar3 = null;
            String str9 = null;
            String str10 = null;
            String str11 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        str11 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i2 |= 1;
                        break;
                    case 1:
                        str10 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i2 |= 2;
                        break;
                    case 2:
                        str9 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                        break;
                    case 3:
                        azwVar3 = (azw) zk5VarB.l(emvVar, 3, yyw.a);
                        i2 |= 8;
                        break;
                    case 4:
                        str8 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i2 |= 16;
                        break;
                    case 5:
                        x8vVar2 = (x8v) zk5VarB.l(emvVar, 5, v8v.a);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            str = str8;
            x8vVar = x8vVar2;
            azwVar = azwVar3;
            i = i2;
            str2 = str9;
            str3 = str10;
            str4 = str11;
        }
        zk5VarB.a(emvVar);
        return new gxo(i, str4, str3, str2, azwVar, str, x8vVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        gxo gxoVar = (gxo) obj;
        gxoVar.getClass();
        x8v x8vVar = gxoVar.f;
        String str = gxoVar.e;
        azw azwVar = gxoVar.d;
        String str2 = gxoVar.c;
        String str3 = gxoVar.b;
        String str4 = gxoVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || azwVar != null) {
            bl5VarB.q(emvVar, 3, yyw.a, azwVar);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || x8vVar != null) {
            bl5VarB.q(emvVar, 5, v8v.a, x8vVar);
        }
        bl5VarB.a(emvVar);
    }
}
