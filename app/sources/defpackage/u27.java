package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u27 implements zhe {
    public static final u27 a;
    private static final emv descriptor;

    static {
        u27 u27Var = new u27();
        a = u27Var;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.data.subscription.CurrentSubscriptionResponseApiModel.RenewalInfo", u27Var, 8);
        qjqVar.k("price", false);
        qjqVar.k("currency", false);
        qjqVar.k("unitAmount", false);
        qjqVar.k("subscriptionTier", false);
        qjqVar.k("renewalDate", false);
        qjqVar.k("periodLengthUnit", false);
        qjqVar.k("periodLengthAmount", false);
        qjqVar.k("coupon", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = w27.i;
        ql9 ql9Var = ql9.a;
        gdx gdxVar = gdx.a;
        return new egh[]{ql9Var, gdxVar, ql9Var, gdxVar, gdxVar, xvhVarArr[5].getValue(), ojj.a, cn3.V(ki1.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        t27 t27Var;
        mi1 mi1Var;
        int i;
        long j;
        double d;
        String str;
        double d2;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = w27.i;
        int i2 = 7;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            double dS = ut3Var.s();
            String strB = ut3Var.B();
            double dS2 = ut3Var.s();
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            t27 t27Var2 = (t27) ut3Var.A(emvVar, 5, (egh) xvhVarArr[5].getValue(), null);
            long jO = ut3Var.o();
            t27Var = t27Var2;
            mi1Var = (mi1) ut3Var.l(emvVar, 7, ki1.a);
            i = 255;
            j = jO;
            d = dS;
            str = strB;
            d2 = dS2;
            str2 = strB2;
            str3 = strB3;
        } else {
            boolean z = true;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            double dG = 0.0d;
            double dG2 = 0.0d;
            long jR = 0;
            t27 t27Var3 = null;
            mi1 mi1Var2 = null;
            int i3 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        dG = zk5VarB.G(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        strJ = zk5VarB.j(emvVar, 1);
                        i3 |= 2;
                        break;
                    case 2:
                        dG2 = zk5VarB.G(emvVar, 2);
                        i3 |= 4;
                        break;
                    case 3:
                        strJ2 = zk5VarB.j(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        strJ3 = zk5VarB.j(emvVar, 4);
                        i3 |= 16;
                        break;
                    case 5:
                        t27Var3 = (t27) zk5VarB.A(emvVar, 5, (egh) xvhVarArr[5].getValue(), t27Var3);
                        i3 |= 32;
                        break;
                    case 6:
                        jR = zk5VarB.r(emvVar, 6);
                        i3 |= 64;
                        continue;
                    case 7:
                        mi1Var2 = (mi1) zk5VarB.l(emvVar, i2, ki1.a);
                        i3 |= 128;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 7;
            }
            t27Var = t27Var3;
            mi1Var = mi1Var2;
            i = i3;
            j = jR;
            d = dG;
            str = strJ;
            d2 = dG2;
            str2 = strJ2;
            str3 = strJ3;
        }
        zk5VarB.a(emvVar);
        return new w27(i, d, str, d2, str2, str3, t27Var, j, mi1Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        w27 w27Var = (w27) obj;
        w27Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = w27.i;
        double d = w27Var.a;
        mi1 mi1Var = w27Var.h;
        bl5VarB.l(emvVar, 0, d);
        bl5VarB.p(emvVar, 1, w27Var.b);
        bl5VarB.l(emvVar, 2, w27Var.c);
        bl5VarB.p(emvVar, 3, w27Var.d);
        bl5VarB.p(emvVar, 4, w27Var.e);
        bl5VarB.k(emvVar, 5, (egh) xvhVarArr[5].getValue(), w27Var.f);
        bl5VarB.g(emvVar, 6, w27Var.g);
        if (bl5VarB.e(emvVar) || mi1Var != null) {
            bl5VarB.q(emvVar, 7, ki1.a, mi1Var);
        }
        bl5VarB.a(emvVar);
    }
}
