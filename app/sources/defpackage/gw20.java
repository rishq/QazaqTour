package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gw20 implements zhe {
    public static final gw20 a;
    private static final emv descriptor;

    static {
        gw20 gw20Var = new gw20();
        a = gw20Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.wear.schema.WearSchemaImpl", gw20Var, 12);
        qjqVar.k("trackRecorderStatus", false);
        qjqVar.k(b40.PRESENTATION_TYPE_MAP, true);
        qjqVar.k("trail", true);
        qjqVar.k("stats", true);
        qjqVar.k("location", true);
        qjqVar.k("estimatedDistanceRemaining", true);
        qjqVar.k("activityType", true);
        qjqVar.k("polylines", true);
        qjqVar.k("userProgress", true);
        qjqVar.k("offRoute", true);
        qjqVar.k("offRouteAlert", true);
        qjqVar.k("elapsedTimeInfo", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = iw20.m;
        egh eghVarV = cn3.V(jw20.a);
        egh eghVarV2 = cn3.V(fx20.a);
        egh eghVarV3 = cn3.V(zw20.a);
        egh eghVarV4 = cn3.V(cx20.a);
        ql9 ql9Var = ql9.a;
        egh eghVarV5 = cn3.V(ql9Var);
        egh eghVarV6 = cn3.V(ix20.a);
        egh eghVarV7 = cn3.V((egh) xvhVarArr[7].getValue());
        egh eghVarV8 = cn3.V(ql9Var);
        egh eghVarV9 = cn3.V(aw20.a);
        ig3 ig3Var = ig3.a;
        return new egh[]{gdx.a, eghVarV, eghVarV2, eghVarV3, eghVarV4, eghVarV5, eghVarV6, eghVarV7, eghVarV8, ig3Var, ig3Var, eghVarV9};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        List list;
        cw20 cw20Var;
        kx20 kx20Var;
        Double d;
        bx20 bx20Var;
        Double d2;
        ex20 ex20Var;
        hx20 hx20Var;
        boolean z;
        lw20 lw20Var;
        String str;
        boolean z2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = iw20.m;
        int i2 = 11;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            lw20 lw20Var2 = (lw20) ut3Var.l(emvVar, 1, jw20.a);
            hx20 hx20Var2 = (hx20) ut3Var.l(emvVar, 2, fx20.a);
            bx20 bx20Var2 = (bx20) ut3Var.l(emvVar, 3, zw20.a);
            ex20 ex20Var2 = (ex20) ut3Var.l(emvVar, 4, cx20.a);
            ql9 ql9Var = ql9.a;
            Double d3 = (Double) ut3Var.l(emvVar, 5, ql9Var);
            kx20 kx20Var2 = (kx20) ut3Var.l(emvVar, 6, ix20.a);
            List list2 = (List) ut3Var.l(emvVar, 7, (egh) xvhVarArr[7].getValue());
            Double d4 = (Double) ut3Var.l(emvVar, 8, ql9Var);
            boolean zV = ut3Var.v();
            boolean zV2 = ut3Var.v();
            list = list2;
            cw20Var = (cw20) ut3Var.l(emvVar, 11, aw20.a);
            i = 4095;
            kx20Var = kx20Var2;
            d = d3;
            bx20Var = bx20Var2;
            d2 = d4;
            ex20Var = ex20Var2;
            hx20Var = hx20Var2;
            z = zV;
            lw20Var = lw20Var2;
            str = strB;
            z2 = zV2;
        } else {
            int i3 = 0;
            boolean zE = false;
            boolean zE2 = false;
            boolean z3 = true;
            List list3 = null;
            cw20 cw20Var2 = null;
            kx20 kx20Var3 = null;
            Double d5 = null;
            bx20 bx20Var3 = null;
            Double d6 = null;
            ex20 ex20Var3 = null;
            hx20 hx20Var3 = null;
            lw20 lw20Var3 = null;
            String strJ = null;
            while (z3) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z3 = false;
                        continue;
                    case 0:
                        strJ = zk5VarB.j(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        lw20Var3 = (lw20) zk5VarB.l(emvVar, 1, jw20.a);
                        i3 |= 2;
                        break;
                    case 2:
                        hx20Var3 = (hx20) zk5VarB.l(emvVar, 2, fx20.a);
                        i3 |= 4;
                        break;
                    case 3:
                        bx20Var3 = (bx20) zk5VarB.l(emvVar, 3, zw20.a);
                        i3 |= 8;
                        break;
                    case 4:
                        ex20Var3 = (ex20) zk5VarB.l(emvVar, 4, cx20.a);
                        i3 |= 16;
                        break;
                    case 5:
                        d5 = (Double) zk5VarB.l(emvVar, 5, ql9.a);
                        i3 |= 32;
                        break;
                    case 6:
                        kx20Var3 = (kx20) zk5VarB.l(emvVar, 6, ix20.a);
                        i3 |= 64;
                        break;
                    case 7:
                        list3 = (List) zk5VarB.l(emvVar, 7, (egh) xvhVarArr[7].getValue());
                        i3 |= 128;
                        break;
                    case 8:
                        d6 = (Double) zk5VarB.l(emvVar, 8, ql9.a);
                        i3 |= 256;
                        break;
                    case 9:
                        zE = zk5VarB.E(emvVar, 9);
                        i3 |= 512;
                        break;
                    case 10:
                        zE2 = zk5VarB.E(emvVar, 10);
                        i3 |= 1024;
                        break;
                    case 11:
                        cw20Var2 = (cw20) zk5VarB.l(emvVar, i2, aw20.a);
                        i3 |= 2048;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 11;
            }
            i = i3;
            list = list3;
            cw20Var = cw20Var2;
            kx20Var = kx20Var3;
            d = d5;
            bx20Var = bx20Var3;
            d2 = d6;
            ex20Var = ex20Var3;
            hx20Var = hx20Var3;
            z = zE;
            lw20Var = lw20Var3;
            str = strJ;
            z2 = zE2;
        }
        zk5VarB.a(emvVar);
        return new iw20(i, str, lw20Var, hx20Var, bx20Var, ex20Var, d, kx20Var, list, d2, z, z2, cw20Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        iw20 iw20Var = (iw20) obj;
        iw20Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = iw20.m;
        String str = iw20Var.a;
        cw20 cw20Var = iw20Var.l;
        boolean z = iw20Var.k;
        boolean z2 = iw20Var.j;
        Double d = iw20Var.i;
        List list = iw20Var.h;
        kx20 kx20Var = iw20Var.g;
        Double d2 = iw20Var.f;
        ex20 ex20Var = iw20Var.e;
        bx20 bx20Var = iw20Var.d;
        hx20 hx20Var = iw20Var.c;
        lw20 lw20Var = iw20Var.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || lw20Var != null) {
            bl5VarB.q(emvVar, 1, jw20.a, lw20Var);
        }
        if (bl5VarB.e(emvVar) || hx20Var != null) {
            bl5VarB.q(emvVar, 2, fx20.a, hx20Var);
        }
        if (bl5VarB.e(emvVar) || bx20Var != null) {
            bl5VarB.q(emvVar, 3, zw20.a, bx20Var);
        }
        if (bl5VarB.e(emvVar) || ex20Var != null) {
            bl5VarB.q(emvVar, 4, cx20.a, ex20Var);
        }
        if (bl5VarB.e(emvVar) || d2 != null) {
            bl5VarB.q(emvVar, 5, ql9.a, d2);
        }
        if (bl5VarB.e(emvVar) || kx20Var != null) {
            bl5VarB.q(emvVar, 6, ix20.a, kx20Var);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 7, (egh) xvhVarArr[7].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 8, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || z2) {
            bl5VarB.j(emvVar, 9, z2);
        }
        if (bl5VarB.e(emvVar) || z) {
            bl5VarB.j(emvVar, 10, z);
        }
        if (bl5VarB.e(emvVar) || cw20Var != null) {
            bl5VarB.q(emvVar, 11, aw20.a, cw20Var);
        }
        bl5VarB.a(emvVar);
    }
}
