package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nz0 implements zhe {
    public static final nz0 a;
    private static final emv descriptor;

    static {
        nz0 nz0Var = new nz0();
        a = nz0Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.AnalyticsPost.Feed", nz0Var, 13);
        qjqVar.k("id", false);
        qjqVar.k("index", false);
        qjqVar.k("numLikes", false);
        qjqVar.k("numComments", false);
        qjqVar.k("isPro", false);
        qjqVar.k("postContentType", false);
        qjqVar.k("remoteId", false);
        qjqVar.k("postType", false);
        qjqVar.k("mapType", true);
        qjqVar.k("location", false);
        qjqVar.k("userRemoteId", false);
        qjqVar.k("subContentRemoteId", true);
        qjqVar.k("subContentCount", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = pz0.p;
        ojj ojjVar = ojj.a;
        return new egh[]{gdx.a, ojjVar, ojjVar, ojjVar, ig3.a, xvhVarArr[5].getValue(), ojjVar, xvhVarArr[7].getValue(), cn3.V((egh) xvhVarArr[8].getValue()), xvhVarArr[9].getValue(), ojjVar, cn3.V(ojjVar), cn3.V(sug.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        qf0 qf0Var;
        af0 af0Var;
        Integer num;
        int i;
        of0 of0Var;
        Long l;
        ol0 ol0Var;
        long j;
        String str;
        long j2;
        long j3;
        long j4;
        boolean z;
        long j5;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = pz0.p;
        qf0 qf0Var2 = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            long jO = ut3Var.o();
            long jO2 = ut3Var.o();
            long jO3 = ut3Var.o();
            boolean zV = ut3Var.v();
            of0 of0Var2 = (of0) ut3Var.A(emvVar, 5, (egh) xvhVarArr[5].getValue(), null);
            long jO4 = ut3Var.o();
            qf0 qf0Var3 = (qf0) ut3Var.A(emvVar, 7, (egh) xvhVarArr[7].getValue(), null);
            ol0 ol0Var2 = (ol0) ut3Var.l(emvVar, 8, (egh) xvhVarArr[8].getValue());
            af0 af0Var2 = (af0) ut3Var.A(emvVar, 9, (egh) xvhVarArr[9].getValue(), null);
            long jO5 = ut3Var.o();
            Long l2 = (Long) ut3Var.l(emvVar, 11, ojj.a);
            af0Var = af0Var2;
            num = (Integer) ut3Var.l(emvVar, 12, sug.a);
            i = 8191;
            of0Var = of0Var2;
            l = l2;
            qf0Var = qf0Var3;
            ol0Var = ol0Var2;
            j = jO5;
            str = strB;
            j2 = jO;
            j3 = jO2;
            j4 = jO3;
            z = zV;
            j5 = jO4;
        } else {
            boolean z2 = true;
            of0 of0Var3 = null;
            Long l3 = null;
            ol0 ol0Var3 = null;
            String strJ = null;
            long jR = 0;
            long jR2 = 0;
            long jR3 = 0;
            long jR4 = 0;
            long jR5 = 0;
            int i2 = 0;
            boolean zE = false;
            af0 af0Var3 = null;
            Integer num2 = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z2 = false;
                        break;
                    case 0:
                        strJ = zk5VarB.j(emvVar, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        jR2 = zk5VarB.r(emvVar, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        jR3 = zk5VarB.r(emvVar, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        jR4 = zk5VarB.r(emvVar, 3);
                        i2 |= 8;
                        break;
                    case 4:
                        zE = zk5VarB.E(emvVar, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        of0Var3 = (of0) zk5VarB.A(emvVar, 5, (egh) xvhVarArr[5].getValue(), of0Var3);
                        i2 |= 32;
                        break;
                    case 6:
                        jR5 = zk5VarB.r(emvVar, 6);
                        i2 |= 64;
                        break;
                    case 7:
                        qf0Var2 = (qf0) zk5VarB.A(emvVar, 7, (egh) xvhVarArr[7].getValue(), qf0Var2);
                        i2 |= 128;
                        break;
                    case 8:
                        ol0Var3 = (ol0) zk5VarB.l(emvVar, 8, (egh) xvhVarArr[8].getValue());
                        i2 |= 256;
                        break;
                    case 9:
                        af0Var3 = (af0) zk5VarB.A(emvVar, 9, (egh) xvhVarArr[9].getValue(), af0Var3);
                        i2 |= 512;
                        break;
                    case 10:
                        jR = zk5VarB.r(emvVar, 10);
                        i2 |= 1024;
                        break;
                    case 11:
                        l3 = (Long) zk5VarB.l(emvVar, 11, ojj.a);
                        i2 |= 2048;
                        break;
                    case 12:
                        num2 = (Integer) zk5VarB.l(emvVar, 12, sug.a);
                        i2 |= 4096;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            qf0Var = qf0Var2;
            af0Var = af0Var3;
            num = num2;
            i = i2;
            of0Var = of0Var3;
            l = l3;
            ol0Var = ol0Var3;
            j = jR;
            str = strJ;
            j2 = jR2;
            j3 = jR3;
            j4 = jR4;
            z = zE;
            j5 = jR5;
        }
        zk5VarB.a(emvVar);
        return new pz0(i, str, j2, j3, j4, z, of0Var, j5, qf0Var, ol0Var, af0Var, j, l, num);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        pz0 pz0Var = (pz0) obj;
        pz0Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = pz0.p;
        String str = pz0Var.c;
        Integer num = pz0Var.o;
        Long l = pz0Var.n;
        ol0 ol0Var = pz0Var.k;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.g(emvVar, 1, pz0Var.d);
        bl5VarB.g(emvVar, 2, pz0Var.e);
        bl5VarB.g(emvVar, 3, pz0Var.f);
        bl5VarB.j(emvVar, 4, pz0Var.g);
        bl5VarB.k(emvVar, 5, (egh) xvhVarArr[5].getValue(), pz0Var.h);
        bl5VarB.g(emvVar, 6, pz0Var.i);
        bl5VarB.k(emvVar, 7, (egh) xvhVarArr[7].getValue(), pz0Var.j);
        if (bl5VarB.e(emvVar) || ol0Var != null) {
            bl5VarB.q(emvVar, 8, (egh) xvhVarArr[8].getValue(), ol0Var);
        }
        bl5VarB.k(emvVar, 9, (egh) xvhVarArr[9].getValue(), pz0Var.l);
        bl5VarB.g(emvVar, 10, pz0Var.m);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 11, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 12, sug.a, num);
        }
        bl5VarB.a(emvVar);
    }
}
