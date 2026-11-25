package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class swa implements zhe {
    public static final swa a;
    private static final emv descriptor;

    static {
        swa swaVar = new swa();
        a = swaVar;
        qjq qjqVar = new qjq("com.alltrails.feature.hike.together.data.model.EventAttendeeApiModel", swaVar, 1);
        qjqVar.k("user", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(uya.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        wya wyaVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            wyaVar = (wya) ((ut3) zk5VarB).l(emvVar, 0, uya.a);
        } else {
            wya wyaVar2 = null;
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
                    wyaVar2 = (wya) zk5VarB.l(emvVar, 0, uya.a);
                    i2 = 1;
                }
            }
            wyaVar = wyaVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new uwa(i, wyaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        uwa uwaVar = (uwa) obj;
        uwaVar.getClass();
        wya wyaVar = uwaVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || wyaVar != null) {
            bl5VarB.q(emvVar, 0, uya.a, wyaVar);
        }
        bl5VarB.a(emvVar);
    }
}
