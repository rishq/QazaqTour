package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mig implements zhe {
    public static final mig a;
    private static final emv descriptor;

    static {
        mig migVar = new mig();
        a = migVar;
        qjq qjqVar = new qjq("qazaqtour.kmp.model.location.IndexedLocation", migVar, 2);
        qjqVar.k("index", false);
        qjqVar.k("location", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{sug.a, oig.c[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        f8j f8jVar;
        int i;
        int iK;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = oig.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            iK = ut3Var.k();
            f8jVar = (f8j) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            int i2 = 0;
            int iN = 0;
            boolean z = true;
            f8j f8jVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    iN = zk5VarB.n(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    f8jVar2 = (f8j) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), f8jVar2);
                    i2 |= 2;
                }
            }
            f8jVar = f8jVar2;
            i = i2;
            iK = iN;
        }
        zk5VarB.a(emvVar);
        return new oig(i, iK, f8jVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        oig oigVar = (oig) obj;
        oigVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = oig.c;
        bl5VarB.B(0, oigVar.a, emvVar);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), oigVar.b);
        bl5VarB.a(emvVar);
    }

    @Override // defpackage.zhe
    public final egh[] typeParametersSerializers() {
        return isg.f;
    }
}
