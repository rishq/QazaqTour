package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class osl implements zhe {
    public static final osl a;
    private static final emv descriptor;

    static {
        osl oslVar = new osl();
        a = oslVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.NavigationEntry.Park", oslVar, 1);
        qjqVar.k("identifier", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{qsl.c[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        mep mepVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = qsl.c;
        int i = 1;
        if (zk5VarB instanceof q78) {
            mepVar = (mep) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            mep mepVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    mepVar2 = (mep) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), mepVar2);
                    i2 = 1;
                }
            }
            mepVar = mepVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new qsl(i, mepVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        qsl qslVar = (qsl) obj;
        qslVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) qsl.c[0].getValue(), qslVar.b);
        bl5VarB.a(emvVar);
    }
}
