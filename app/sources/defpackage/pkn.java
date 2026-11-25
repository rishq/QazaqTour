package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pkn implements zhe {
    public static final pkn a;
    private static final emv descriptor;

    static {
        pkn pknVar = new pkn();
        a = pknVar;
        qjq qjqVar = new qjq("com.alltrails.observations.data.models.ObservationApiResponse.Details", pknVar, 4);
        qjqVar.k("trail", true);
        qjqVar.k("location", true);
        qjqVar.k("elevation", true);
        qjqVar.k("datetime", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(jln.a), cn3.V(bkn.a), cn3.V(ql9.a), ojj.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        lln llnVar;
        Double d;
        dkn dknVar;
        long jO;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            lln llnVar2 = (lln) ut3Var.l(emvVar, 0, jln.a);
            dkn dknVar2 = (dkn) ut3Var.l(emvVar, 1, bkn.a);
            llnVar = llnVar2;
            d = (Double) ut3Var.l(emvVar, 2, ql9.a);
            dknVar = dknVar2;
            jO = ut3Var.o();
            i = 15;
        } else {
            dkn dknVar3 = null;
            boolean z = true;
            int i2 = 0;
            long jR = 0;
            lln llnVar3 = null;
            Double d2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    llnVar3 = (lln) zk5VarB.l(emvVar, 0, jln.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    dknVar3 = (dkn) zk5VarB.l(emvVar, 1, bkn.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    d2 = (Double) zk5VarB.l(emvVar, 2, ql9.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    jR = zk5VarB.r(emvVar, 3);
                    i2 |= 8;
                }
            }
            llnVar = llnVar3;
            d = d2;
            dknVar = dknVar3;
            jO = jR;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new rkn(i, llnVar, dknVar, d, jO);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        rkn rknVar = (rkn) obj;
        rknVar.getClass();
        Double d = rknVar.c;
        dkn dknVar = rknVar.b;
        lln llnVar = rknVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || llnVar != null) {
            bl5VarB.q(emvVar, 0, jln.a, llnVar);
        }
        if (bl5VarB.e(emvVar) || dknVar != null) {
            bl5VarB.q(emvVar, 1, bkn.a, dknVar);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 2, ql9.a, d);
        }
        bl5VarB.g(emvVar, 3, rknVar.d);
        bl5VarB.a(emvVar);
    }
}
