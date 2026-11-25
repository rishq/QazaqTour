package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xxb implements zhe {
    public static final xxb a;
    private static final emv descriptor;

    static {
        xxb xxbVar = new xxb();
        a = xxbVar;
        qjq qjqVar = new qjq("com.alltrails.explore.search.data.model.response.ExploreSuggestionsResponseApiModel.HighlightResult", xxbVar, 1);
        qjqVar.k("name", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(zxb.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        byb bybVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            bybVar = (byb) ((ut3) zk5VarB).l(emvVar, 0, zxb.a);
        } else {
            byb bybVar2 = null;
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
                    bybVar2 = (byb) zk5VarB.l(emvVar, 0, zxb.a);
                    i2 = 1;
                }
            }
            bybVar = bybVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new cyb(i, bybVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        cyb cybVar = (cyb) obj;
        cybVar.getClass();
        byb bybVar = cybVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || bybVar != null) {
            bl5VarB.q(emvVar, 0, zxb.a, bybVar);
        }
        bl5VarB.a(emvVar);
    }
}
