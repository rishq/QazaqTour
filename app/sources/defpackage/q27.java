package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q27 implements zhe {
    public static final q27 a;
    private static final emv descriptor;

    static {
        q27 q27Var = new q27();
        a = q27Var;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.data.subscription.CurrentSubscriptionResponseApiModel", q27Var, 20);
        qjqVar.k("platform", false);
        qjqVar.k("subscriptionTier", false);
        qjqVar.k("autorenewable", false);
        qjqVar.k("status", false);
        qjqVar.k("inFreeTrial", false);
        qjqVar.k("inPromotionalPeriod", false);
        qjqVar.k("autorenewing", false);
        qjqVar.k("unitAmount", false);
        qjqVar.k("lastPaidPrice", false);
        qjqVar.k("currency", false);
        qjqVar.k("activatedAt", false);
        qjqVar.k("currentPeriodStartDate", false);
        qjqVar.k("currentPeriodEndDate", false);
        qjqVar.k("productId", false);
        qjqVar.k("periodLengthUnit", false);
        qjqVar.k("periodLengthAmount", false);
        qjqVar.k("lastPaidCoupon", true);
        qjqVar.k("lastAppliedCouponCode", true);
        qjqVar.k("renewalInfo", false);
        qjqVar.k("expiresAt", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = y27.u;
        gdx gdxVar = gdx.a;
        ig3 ig3Var = ig3.a;
        ql9 ql9Var = ql9.a;
        return new egh[]{xvhVarArr[0].getValue(), gdxVar, ig3Var, gdxVar, ig3Var, ig3Var, ig3Var, ql9Var, ql9Var, gdxVar, gdxVar, gdxVar, gdxVar, gdxVar, xvhVarArr[14].getValue(), ojj.a, cn3.V(ki1.a), cn3.V(gdxVar), cn3.V(u27.a), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        t27 t27Var;
        smx smxVar;
        String str;
        w27 w27Var;
        String str2;
        mi1 mi1Var;
        String str3;
        boolean z;
        String str4;
        boolean z2;
        boolean z3;
        boolean z4;
        double d;
        double d2;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        long j;
        int i2;
        int i3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = y27.u;
        int i4 = 19;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            smx smxVar2 = (smx) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            String strB = ut3Var.B();
            boolean zV = ut3Var.v();
            String strB2 = ut3Var.B();
            boolean zV2 = ut3Var.v();
            boolean zV3 = ut3Var.v();
            boolean zV4 = ut3Var.v();
            double dS = ut3Var.s();
            double dS2 = ut3Var.s();
            String strB3 = ut3Var.B();
            String strB4 = ut3Var.B();
            String strB5 = ut3Var.B();
            String strB6 = ut3Var.B();
            String strB7 = ut3Var.B();
            t27 t27Var2 = (t27) ut3Var.A(emvVar, 14, (egh) xvhVarArr[14].getValue(), null);
            long jO = ut3Var.o();
            mi1 mi1Var2 = (mi1) ut3Var.l(emvVar, 16, ki1.a);
            gdx gdxVar = gdx.a;
            String str10 = (String) ut3Var.l(emvVar, 17, gdxVar);
            w27 w27Var2 = (w27) ut3Var.l(emvVar, 18, u27.a);
            t27Var = t27Var2;
            smxVar = smxVar2;
            str = (String) ut3Var.l(emvVar, 19, gdxVar);
            w27Var = w27Var2;
            str2 = str10;
            mi1Var = mi1Var2;
            i = 1048575;
            str3 = strB;
            z = zV;
            str4 = strB2;
            z2 = zV2;
            z3 = zV3;
            z4 = zV4;
            d = dS;
            d2 = dS2;
            str5 = strB3;
            str6 = strB4;
            str7 = strB5;
            str8 = strB6;
            str9 = strB7;
            j = jO;
        } else {
            boolean z5 = true;
            boolean zE = false;
            boolean zE2 = false;
            boolean zE3 = false;
            boolean zE4 = false;
            String str11 = null;
            mi1 mi1Var3 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            String strJ4 = null;
            String strJ5 = null;
            String strJ6 = null;
            String strJ7 = null;
            double dG = 0.0d;
            double dG2 = 0.0d;
            long jR = 0;
            int i5 = 0;
            t27 t27Var3 = null;
            smx smxVar3 = null;
            String str12 = null;
            w27 w27Var3 = null;
            while (z5) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z5 = false;
                        break;
                    case 0:
                        smxVar3 = (smx) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), smxVar3);
                        i5 |= 1;
                        i4 = 19;
                        break;
                    case 1:
                        strJ = zk5VarB.j(emvVar, 1);
                        i5 |= 2;
                        i4 = 19;
                        break;
                    case 2:
                        zE = zk5VarB.E(emvVar, 2);
                        i5 |= 4;
                        i4 = 19;
                        break;
                    case 3:
                        strJ2 = zk5VarB.j(emvVar, 3);
                        i5 |= 8;
                        i4 = 19;
                        break;
                    case 4:
                        zE2 = zk5VarB.E(emvVar, 4);
                        i5 |= 16;
                        i4 = 19;
                        break;
                    case 5:
                        zE3 = zk5VarB.E(emvVar, 5);
                        i5 |= 32;
                        i4 = 19;
                        break;
                    case 6:
                        zE4 = zk5VarB.E(emvVar, 6);
                        i5 |= 64;
                        i4 = 19;
                        break;
                    case 7:
                        dG = zk5VarB.G(emvVar, 7);
                        i5 |= 128;
                        i4 = 19;
                        break;
                    case 8:
                        dG2 = zk5VarB.G(emvVar, 8);
                        i5 |= 256;
                        i4 = 19;
                        break;
                    case 9:
                        strJ3 = zk5VarB.j(emvVar, 9);
                        i5 |= 512;
                        i4 = 19;
                        break;
                    case 10:
                        strJ4 = zk5VarB.j(emvVar, 10);
                        i5 |= 1024;
                        i4 = 19;
                        break;
                    case 11:
                        strJ5 = zk5VarB.j(emvVar, 11);
                        i5 |= 2048;
                        i4 = 19;
                        break;
                    case 12:
                        strJ6 = zk5VarB.j(emvVar, 12);
                        i5 |= 4096;
                        i4 = 19;
                        break;
                    case 13:
                        strJ7 = zk5VarB.j(emvVar, 13);
                        i5 |= 8192;
                        i4 = 19;
                        break;
                    case 14:
                        t27Var3 = (t27) zk5VarB.A(emvVar, 14, (egh) xvhVarArr[14].getValue(), t27Var3);
                        i5 |= 16384;
                        i4 = 19;
                        break;
                    case 15:
                        jR = zk5VarB.r(emvVar, 15);
                        i3 = 32768;
                        i5 |= i3;
                        i4 = 19;
                        break;
                    case 16:
                        mi1Var3 = (mi1) zk5VarB.l(emvVar, 16, ki1.a);
                        i3 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        i5 |= i3;
                        i4 = 19;
                        break;
                    case 17:
                        str11 = (String) zk5VarB.l(emvVar, 17, gdx.a);
                        i2 = 131072;
                        i5 |= i2;
                        break;
                    case 18:
                        w27Var3 = (w27) zk5VarB.l(emvVar, 18, u27.a);
                        i2 = 262144;
                        i5 |= i2;
                        break;
                    case 19:
                        str12 = (String) zk5VarB.l(emvVar, i4, gdx.a);
                        i2 = 524288;
                        i5 |= i2;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            i = i5;
            t27Var = t27Var3;
            smxVar = smxVar3;
            str = str12;
            w27Var = w27Var3;
            str2 = str11;
            mi1Var = mi1Var3;
            str3 = strJ;
            z = zE;
            str4 = strJ2;
            z2 = zE2;
            z3 = zE3;
            z4 = zE4;
            d = dG;
            d2 = dG2;
            str5 = strJ3;
            str6 = strJ4;
            str7 = strJ5;
            str8 = strJ6;
            str9 = strJ7;
            j = jR;
        }
        zk5VarB.a(emvVar);
        return new y27(i, smxVar, str3, z, str4, z2, z3, z4, d, d2, str5, str6, str7, str8, str9, t27Var, j, mi1Var, str2, w27Var, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        y27 y27Var = (y27) obj;
        y27Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = y27.u;
        egh eghVar = (egh) xvhVarArr[0].getValue();
        smx smxVar = y27Var.a;
        String str = y27Var.r;
        mi1 mi1Var = y27Var.q;
        bl5VarB.k(emvVar, 0, eghVar, smxVar);
        bl5VarB.p(emvVar, 1, y27Var.b);
        bl5VarB.j(emvVar, 2, y27Var.c);
        bl5VarB.p(emvVar, 3, y27Var.d);
        bl5VarB.j(emvVar, 4, y27Var.e);
        bl5VarB.j(emvVar, 5, y27Var.f);
        bl5VarB.j(emvVar, 6, y27Var.g);
        bl5VarB.l(emvVar, 7, y27Var.h);
        bl5VarB.l(emvVar, 8, y27Var.i);
        bl5VarB.p(emvVar, 9, y27Var.j);
        bl5VarB.p(emvVar, 10, y27Var.k);
        bl5VarB.p(emvVar, 11, y27Var.l);
        bl5VarB.p(emvVar, 12, y27Var.m);
        bl5VarB.p(emvVar, 13, y27Var.n);
        bl5VarB.k(emvVar, 14, (egh) xvhVarArr[14].getValue(), y27Var.o);
        bl5VarB.g(emvVar, 15, y27Var.p);
        if (bl5VarB.e(emvVar) || mi1Var != null) {
            bl5VarB.q(emvVar, 16, ki1.a, mi1Var);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 17, gdx.a, str);
        }
        bl5VarB.q(emvVar, 18, u27.a, y27Var.s);
        bl5VarB.q(emvVar, 19, gdx.a, y27Var.t);
        bl5VarB.a(emvVar);
    }
}
