package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nya implements zhe {
    public static final nya a;
    private static final emv descriptor;

    static {
        nya nyaVar = new nya();
        a = nyaVar;
        qjq qjqVar = new qjq("com.alltrails.feature.hike.together.data.model.EventResponse", nyaVar, 1);
        qjqVar.k("event", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(pwa.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        rwa rwaVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            rwaVar = (rwa) ((ut3) zk5VarB).l(emvVar, 0, pwa.a);
        } else {
            rwa rwaVar2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    rwaVar2 = (rwa) zk5VarB.l(emvVar, 0, pwa.a);
                    i2 = 1;
                }
            }
            rwaVar = rwaVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new pya(i, rwaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        pya pyaVar = (pya) obj;
        pyaVar.getClass();
        rwa rwaVar = pyaVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || rwaVar != null) {
            bl5VarB.q(emvVar, 0, pwa.a, rwaVar);
        }
        bl5VarB.a(emvVar);
    }
}
