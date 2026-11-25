package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hka implements zhe {
    public static final hka a;
    private static final emv descriptor;

    static {
        hka hkaVar = new hka();
        a = hkaVar;
        qjq qjqVar = new qjq("illustrated", hkaVar, 7);
        qjqVar.k("id", false);
        qjqVar.k("durationMs", true);
        qjqVar.k("theme", false);
        qjqVar.k("illustration", false);
        qjqVar.k("eyebrow", true);
        qjqVar.k("headline", true);
        qjqVar.k("body", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(ojj.a), ola.a, aka.a, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        String str2;
        cka ckaVar;
        String str3;
        qla qlaVar;
        Long l;
        String str4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i2 = 6;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            Long l2 = (Long) ut3Var.l(emvVar, 1, ojj.a);
            qla qlaVar2 = (qla) ut3Var.A(emvVar, 2, ola.a, null);
            cka ckaVar2 = (cka) ut3Var.A(emvVar, 3, aka.a, null);
            gdx gdxVar = gdx.a;
            String str5 = (String) ut3Var.l(emvVar, 4, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 5, gdxVar);
            str = (String) ut3Var.l(emvVar, 6, gdxVar);
            i = 127;
            str2 = str6;
            ckaVar = ckaVar2;
            str3 = str5;
            qlaVar = qlaVar2;
            l = l2;
            str4 = strB;
        } else {
            int i3 = 0;
            boolean z = true;
            String str7 = null;
            String str8 = null;
            cka ckaVar3 = null;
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
                        ckaVar3 = (cka) zk5VarB.A(emvVar, 3, aka.a, ckaVar3);
                        i3 |= 8;
                        break;
                    case 4:
                        str9 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i3 |= 16;
                        continue;
                    case 5:
                        str8 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i3 |= 32;
                        continue;
                    case 6:
                        str7 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i3 |= 64;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 6;
            }
            str = str7;
            i = i3;
            str2 = str8;
            ckaVar = ckaVar3;
            str3 = str9;
            qlaVar = qlaVar3;
            l = l3;
            str4 = strJ;
        }
        zk5VarB.a(emvVar);
        return new jka(i, str4, l, qlaVar, ckaVar, str3, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        jka jkaVar = (jka) obj;
        jkaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = jkaVar.a;
        String str2 = jkaVar.g;
        String str3 = jkaVar.f;
        String str4 = jkaVar.e;
        Long l = jkaVar.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l);
        }
        bl5VarB.k(emvVar, 2, ola.a, jkaVar.c);
        bl5VarB.k(emvVar, 3, aka.a, jkaVar.d);
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 6, gdx.a, str2);
        }
        bl5VarB.a(emvVar);
    }
}
