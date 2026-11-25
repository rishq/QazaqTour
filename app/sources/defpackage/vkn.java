package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vkn implements zhe {
    public static final vkn a;
    private static final emv descriptor;

    static {
        vkn vknVar = new vkn();
        a = vknVar;
        qjq qjqVar = new qjq("com.alltrails.observations.data.models.ObservationApiResponse.Metadata", vknVar, 2);
        qjqVar.k("createdAtSecs", true);
        qjqVar.k("status", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ojj.a, xkn.c[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        cln clnVar;
        int i;
        long jO;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = xkn.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            jO = ut3Var.o();
            clnVar = (cln) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            boolean z = true;
            long jR = 0;
            int i2 = 0;
            cln clnVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    clnVar2 = (cln) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), clnVar2);
                    i2 |= 2;
                }
            }
            clnVar = clnVar2;
            i = i2;
            jO = jR;
        }
        zk5VarB.a(emvVar);
        return new xkn(i, jO, clnVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        xkn xknVar = (xkn) obj;
        xknVar.getClass();
        long j = xknVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = xkn.c;
        if (bl5VarB.e(emvVar) || j != 1757703014) {
            bl5VarB.g(emvVar, 0, j);
        }
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), xknVar.b);
        bl5VarB.a(emvVar);
    }
}
