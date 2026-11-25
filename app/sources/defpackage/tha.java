package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tha implements zhe {
    public static final tha a;
    private static final emv descriptor;

    static {
        tha thaVar = new tha();
        a = thaVar;
        qjq qjqVar = new qjq("com.alltrails.infra.network.service.video.EndpointPostVideoDirectUpload.Request", thaVar, 1);
        qjqVar.k("resource_type", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{xha.b[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        wha whaVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = xha.b;
        int i = 1;
        if (zk5VarB instanceof q78) {
            whaVar = (wha) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            wha whaVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    whaVar2 = (wha) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), whaVar2);
                    i2 = 1;
                }
            }
            whaVar = whaVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new xha(i, whaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        xha xhaVar = (xha) obj;
        xhaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) xha.b[0].getValue(), xhaVar.a);
        bl5VarB.a(emvVar);
    }
}
