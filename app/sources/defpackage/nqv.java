package defpackage;

import ch.qos.logback.core.joran.action.Action;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nqv implements zhe {
    public static final nqv a;
    private static final emv descriptor;

    static {
        nqv nqvVar = new nqv();
        a = nqvVar;
        qjq qjqVar = new qjq("com.alltrails.alltrails.util.telemetry.export.sessionData.SessionDataExport.SessionDataProperty", nqvVar, 6);
        qjqVar.k("timestamp", false);
        qjqVar.k(Action.KEY_ATTRIBUTE, false);
        qjqVar.k("value", true);
        qjqVar.k("subsystem", false);
        qjqVar.k("category", false);
        qjqVar.k("sourceInfo", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{ojj.a, gdxVar, cn3.V(gdxVar), gdxVar, gdxVar, erv.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        grv grvVar;
        int i;
        String str;
        long j;
        String str2;
        String str3;
        String str4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            String strB = ut3Var.B();
            String str5 = (String) ut3Var.l(emvVar, 2, gdx.a);
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            grvVar = (grv) ut3Var.A(emvVar, 5, erv.a, null);
            i = 63;
            str = str5;
            j = jO;
            str2 = strB;
            str3 = strB2;
            str4 = strB3;
        } else {
            boolean z = true;
            String str6 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            long jR = 0;
            grv grvVar2 = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        jR = zk5VarB.r(emvVar, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        strJ = zk5VarB.j(emvVar, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        str6 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                        break;
                    case 3:
                        strJ2 = zk5VarB.j(emvVar, 3);
                        i2 |= 8;
                        break;
                    case 4:
                        strJ3 = zk5VarB.j(emvVar, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        grvVar2 = (grv) zk5VarB.A(emvVar, 5, erv.a, grvVar2);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            grvVar = grvVar2;
            i = i2;
            str = str6;
            j = jR;
            str2 = strJ;
            str3 = strJ2;
            str4 = strJ3;
        }
        zk5VarB.a(emvVar);
        return new pqv(i, j, str2, str, str3, str4, grvVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        pqv pqvVar = (pqv) obj;
        pqvVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        long j = pqvVar.a;
        String str = pqvVar.c;
        bl5VarB.g(emvVar, 0, j);
        bl5VarB.p(emvVar, 1, pqvVar.b);
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        bl5VarB.p(emvVar, 3, pqvVar.d);
        bl5VarB.p(emvVar, 4, pqvVar.e);
        bl5VarB.k(emvVar, 5, erv.a, pqvVar.f);
        bl5VarB.a(emvVar);
    }
}
