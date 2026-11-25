package defpackage;

import io.ktor.http.ContentType;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uqv implements zhe {
    public static final uqv a;
    private static final emv descriptor;

    static {
        uqv uqvVar = new uqv();
        a = uqvVar;
        qjq qjqVar = new qjq("com.alltrails.alltrails.util.telemetry.export.sessionData.SessionDataExport.SessionDataSession.SessionDataEvent", uqvVar, 7);
        qjqVar.k("timestamp", false);
        qjqVar.k(ContentType.Message.TYPE, false);
        qjqVar.k("metadata", true);
        qjqVar.k("logLevel", false);
        qjqVar.k("subsystem", false);
        qjqVar.k("category", false);
        qjqVar.k("sourceInfo", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V((egh) wqv.h[2].getValue());
        gdx gdxVar = gdx.a;
        return new egh[]{ojj.a, gdxVar, eghVarV, sug.a, gdxVar, gdxVar, erv.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Map map;
        grv grvVar;
        int i;
        int i2;
        long j;
        String str;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = wqv.h;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            String strB = ut3Var.B();
            Map map2 = (Map) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            int iK = ut3Var.k();
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            map = map2;
            grvVar = (grv) ut3Var.A(emvVar, 6, erv.a, null);
            i = 127;
            i2 = iK;
            j = jO;
            str = strB;
            str2 = strB2;
            str3 = strB3;
        } else {
            boolean z = true;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            int i3 = 0;
            int iN = 0;
            long jR = 0;
            Map map3 = null;
            grv grvVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        jR = zk5VarB.r(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        strJ = zk5VarB.j(emvVar, 1);
                        i3 |= 2;
                        break;
                    case 2:
                        map3 = (Map) zk5VarB.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                        i3 |= 4;
                        break;
                    case 3:
                        iN = zk5VarB.n(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        strJ2 = zk5VarB.j(emvVar, 4);
                        i3 |= 16;
                        break;
                    case 5:
                        strJ3 = zk5VarB.j(emvVar, 5);
                        i3 |= 32;
                        break;
                    case 6:
                        grvVar2 = (grv) zk5VarB.A(emvVar, 6, erv.a, grvVar2);
                        i3 |= 64;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            map = map3;
            grvVar = grvVar2;
            i = i3;
            i2 = iN;
            j = jR;
            str = strJ;
            str2 = strJ2;
            str3 = strJ3;
        }
        zk5VarB.a(emvVar);
        return new wqv(i, j, str, map, i2, str2, str3, grvVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        wqv wqvVar = (wqv) obj;
        wqvVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = wqv.h;
        long j = wqvVar.a;
        Map map = wqvVar.c;
        bl5VarB.g(emvVar, 0, j);
        bl5VarB.p(emvVar, 1, wqvVar.b);
        if (bl5VarB.e(emvVar) || map != null) {
            bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), map);
        }
        bl5VarB.B(3, wqvVar.d, emvVar);
        bl5VarB.p(emvVar, 4, wqvVar.e);
        bl5VarB.p(emvVar, 5, wqvVar.f);
        bl5VarB.k(emvVar, 6, erv.a, wqvVar.g);
        bl5VarB.a(emvVar);
    }
}
