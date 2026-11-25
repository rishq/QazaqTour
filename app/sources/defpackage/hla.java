package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hla implements zhe {
    public static final hla a;
    private static final emv descriptor;

    static {
        hla hlaVar = new hla();
        a = hlaVar;
        qjq qjqVar = new qjq("statement", hlaVar, 6);
        qjqVar.k("id", false);
        qjqVar.k("durationMs", true);
        qjqVar.k("theme", false);
        qjqVar.k("eyebrow", true);
        qjqVar.k("headline", true);
        qjqVar.k("body", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(ojj.a), ola.a, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        String str2;
        String str3;
        qla qlaVar;
        Long l;
        String str4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i2 = 5;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            Long l2 = (Long) ut3Var.l(emvVar, 1, ojj.a);
            qla qlaVar2 = (qla) ut3Var.A(emvVar, 2, ola.a, null);
            gdx gdxVar = gdx.a;
            String str5 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 4, gdxVar);
            str = (String) ut3Var.l(emvVar, 5, gdxVar);
            i = 63;
            str2 = str5;
            str3 = str6;
            qlaVar = qlaVar2;
            l = l2;
            str4 = strB;
        } else {
            int i3 = 0;
            boolean z = true;
            String str7 = null;
            String str8 = null;
            String str9 = null;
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
                        i3 |= 1;
                        break;
                    case 1:
                        l3 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                        i3 |= 2;
                        break;
                    case 2:
                        qlaVar3 = (qla) zk5VarB.A(emvVar, 2, ola.a, qlaVar3);
                        i3 |= 4;
                        break;
                    case 3:
                        str8 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i3 |= 8;
                        continue;
                    case 4:
                        str9 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i3 |= 16;
                        continue;
                    case 5:
                        str7 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i3 |= 32;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 5;
            }
            str = str7;
            i = i3;
            str2 = str8;
            str3 = str9;
            qlaVar = qlaVar3;
            l = l3;
            str4 = strJ;
        }
        zk5VarB.a(emvVar);
        return new jla(i, str4, l, qlaVar, str2, str3, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        jla jlaVar = (jla) obj;
        jlaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = jlaVar.a;
        String str2 = jlaVar.f;
        String str3 = jlaVar.e;
        String str4 = jlaVar.d;
        Long l = jlaVar.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l);
        }
        bl5VarB.k(emvVar, 2, ola.a, jlaVar.c);
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str2);
        }
        bl5VarB.a(emvVar);
    }
}
