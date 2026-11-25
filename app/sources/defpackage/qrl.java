package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qrl implements zhe {
    public static final qrl a;
    private static final emv descriptor;

    static {
        qrl qrlVar = new qrl();
        a = qrlVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.NavigationEntry.Explore", qrlVar, 4);
        qjqVar.k("startupDelayedUpsell", false);
        qjqVar.k("homepageLauncherOrigin", false);
        qjqVar.k("child", false);
        qjqVar.k("isForegroundDestination", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = srl.f;
        return new egh[]{cn3.V((egh) xvhVarArr[0].getValue()), xvhVarArr[1].getValue(), xvhVarArr[2].getValue(), ig3.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        vib vibVar;
        v4x v4xVar;
        boolean zV;
        ezf ezfVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = srl.f;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            v4x v4xVar2 = (v4x) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            ezf ezfVar2 = (ezf) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            vibVar = (vib) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            v4xVar = v4xVar2;
            zV = ut3Var.v();
            ezfVar = ezfVar2;
            i = 15;
        } else {
            boolean z = true;
            boolean zE = false;
            int i2 = 0;
            vib vibVar2 = null;
            v4x v4xVar3 = null;
            ezf ezfVar3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    v4xVar3 = (v4x) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else if (iY == 1) {
                    ezfVar3 = (ezf) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), ezfVar3);
                    i2 |= 2;
                } else if (iY == 2) {
                    vibVar2 = (vib) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), vibVar2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    zE = zk5VarB.E(emvVar, 3);
                    i2 |= 8;
                }
            }
            vibVar = vibVar2;
            v4xVar = v4xVar3;
            zV = zE;
            ezfVar = ezfVar3;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new srl(i, v4xVar, ezfVar, vibVar, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        srl srlVar = (srl) obj;
        srlVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = srl.f;
        bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), srlVar.b);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), srlVar.c);
        bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), srlVar.d);
        bl5VarB.j(emvVar, 3, srlVar.e);
        bl5VarB.a(emvVar);
    }
}
