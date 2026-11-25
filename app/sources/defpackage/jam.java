package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jam implements zhe {
    public static final jam a;
    private static final emv descriptor;

    static {
        jam jamVar = new jam();
        a = jamVar;
        qjq qjqVar = new qjq("com.alltrails.navigator.statecontainer.navigationdetection.NavigatorDetectedTrail", jamVar, 4);
        qjqVar.k("trailRemoteId", false);
        qjqVar.k("onTrailDistanceFromTrailhead", false);
        qjqVar.k("detectedEpochMillis", false);
        qjqVar.k("boundingBox", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ojj ojjVar = ojj.a;
        return new egh[]{ojjVar, ql9.a, ojjVar, sgz.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ugz ugzVar;
        int i;
        long j;
        double d;
        long j2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            double dS = ut3Var.s();
            long jO2 = ut3Var.o();
            ugzVar = (ugz) ut3Var.A(emvVar, 3, sgz.a, null);
            i = 15;
            j = jO;
            d = dS;
            j2 = jO2;
        } else {
            boolean z = true;
            long jR = 0;
            double dG = 0.0d;
            ugz ugzVar2 = null;
            int i2 = 0;
            long jR2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                obj = obj;
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR2 = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    dG = zk5VarB.G(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    jR = zk5VarB.r(emvVar, 2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return obj;
                    }
                    ugzVar2 = (ugz) zk5VarB.A(emvVar, 3, sgz.a, ugzVar2);
                    i2 |= 8;
                }
            }
            ugzVar = ugzVar2;
            i = i2;
            j = jR2;
            d = dG;
            j2 = jR;
        }
        zk5VarB.a(emvVar);
        return new lam(i, j, d, j2, ugzVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        lam lamVar = (lam) obj;
        lamVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.g(emvVar, 0, lamVar.a);
        bl5VarB.l(emvVar, 1, lamVar.b);
        bl5VarB.g(emvVar, 2, lamVar.c);
        bl5VarB.k(emvVar, 3, sgz.a, lamVar.d);
        bl5VarB.a(emvVar);
    }
}
