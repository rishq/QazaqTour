package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l4q implements zhe {
    public static final l4q a;
    private static final emv descriptor;

    static {
        l4q l4qVar = new l4q();
        a = l4qVar;
        qjq qjqVar = new qjq("com.qazaqtour.feature.pets.data.retrofit.PetProfileResponse", l4qVar, 1);
        qjqVar.k("pet", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{utc.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        wtc wtcVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            wtcVar = (wtc) ((ut3) zk5VarB).A(emvVar, 0, utc.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            wtcVar = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    wtcVar = (wtc) zk5VarB.A(emvVar, 0, utc.a, wtcVar);
                    i2 = 1;
                }
            }
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new n4q(i, wtcVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        n4q n4qVar = (n4q) obj;
        n4qVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, utc.a, n4qVar.a);
        bl5VarB.a(emvVar);
    }
}
