package defpackage;

import com.qazaqtour.debug.drawer.toolboxes.experiments.ExperimentType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m6b implements zhe {
    public static final m6b a;
    private static final emv descriptor;

    static {
        m6b m6bVar = new m6b();
        a = m6bVar;
        qjq qjqVar = new qjq("com.qazaqtour.debug.drawer.toolboxes.experiments.ExperimentsToolboxDestination.Details", m6bVar, 2);
        qjqVar.k("expKey", false);
        qjqVar.k("expType", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a, o6b.c[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ExperimentType experimentType;
        int i;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = o6b.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            experimentType = (ExperimentType) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            int i2 = 0;
            boolean z = true;
            ExperimentType experimentType2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    experimentType2 = (ExperimentType) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), experimentType2);
                    i2 |= 2;
                }
            }
            experimentType = experimentType2;
            i = i2;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new o6b(i, strB, experimentType);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        o6b o6bVar = (o6b) obj;
        o6bVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = o6b.c;
        bl5VarB.p(emvVar, 0, o6bVar.a);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), o6bVar.b);
        bl5VarB.a(emvVar);
    }
}
