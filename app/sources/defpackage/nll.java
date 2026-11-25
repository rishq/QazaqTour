package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class nll implements zhe {
    public static final nll a;
    private static final emv descriptor;

    static {
        nll nllVar = new nll();
        a = nllVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.payload.NativeCrashData", nllVar, 6);
        qjqVar.k("report_id", false);
        qjqVar.k("sid", true);
        qjqVar.k("usid", true);
        qjqVar.k("ts", false);
        qjqVar.k("crash", false);
        qjqVar.k("symbols", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = pll.g;
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, gdxVar, ojj.a, cn3.V(gdxVar), cn3.V((egh) xvhVarArr[5].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Map map;
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        long j;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = pll.g;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            long jO = ut3Var.o();
            String str5 = (String) ut3Var.l(emvVar, 4, gdx.a);
            map = (Map) ut3Var.l(emvVar, 5, (egh) xvhVarArr[5].getValue());
            i = 63;
            str = str5;
            str2 = strB;
            str3 = strB2;
            str4 = strB3;
            j = jO;
        } else {
            boolean z = true;
            String str6 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            long jR = 0;
            int i2 = 0;
            Map map2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        strJ = zk5VarB.j(emvVar, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        strJ2 = zk5VarB.j(emvVar, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        strJ3 = zk5VarB.j(emvVar, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        jR = zk5VarB.r(emvVar, 3);
                        i2 |= 8;
                        break;
                    case 4:
                        str6 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i2 |= 16;
                        break;
                    case 5:
                        map2 = (Map) zk5VarB.l(emvVar, 5, (egh) xvhVarArr[5].getValue());
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            map = map2;
            i = i2;
            str = str6;
            str2 = strJ;
            str3 = strJ2;
            str4 = strJ3;
            j = jR;
        }
        zk5VarB.a(emvVar);
        return new pll(i, str2, str3, str4, j, str, map);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        pll pllVar = (pll) obj;
        pllVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = pll.g;
        String str = pllVar.a;
        String str2 = pllVar.c;
        String str3 = pllVar.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || !Intrinsics.f(str3, "")) {
            bl5VarB.p(emvVar, 1, str3);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(str2, "")) {
            bl5VarB.p(emvVar, 2, str2);
        }
        bl5VarB.g(emvVar, 3, pllVar.d);
        bl5VarB.q(emvVar, 4, gdx.a, pllVar.e);
        bl5VarB.q(emvVar, 5, (egh) xvhVarArr[5].getValue(), pllVar.f);
        bl5VarB.a(emvVar);
    }
}
