package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class frl implements zhe {
    public static final frl a;
    private static final emv descriptor;

    static {
        frl frlVar = new frl();
        a = frlVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.NavigationEntry.CropRecording", frlVar, 1);
        qjqVar.k("identifier", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{hrl.c[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        tcs tcsVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = hrl.c;
        int i = 1;
        if (zk5VarB instanceof q78) {
            tcsVar = (tcs) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            tcs tcsVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    tcsVar2 = (tcs) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), tcsVar2);
                    i2 = 1;
                }
            }
            tcsVar = tcsVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new hrl(i, tcsVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        hrl hrlVar = (hrl) obj;
        hrlVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) hrl.c[0].getValue(), hrlVar.b);
        bl5VarB.a(emvVar);
    }
}
