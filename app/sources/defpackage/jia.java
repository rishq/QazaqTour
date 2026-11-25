package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jia implements zhe {
    public static final jia a;
    private static final emv descriptor;

    static {
        jia jiaVar = new jia();
        a = jiaVar;
        qjq qjqVar = new qjq("com.qazaqtour.explore.search.data.service.EndpointQuerySuggestions.MetaApiModel", jiaVar, 1);
        qjqVar.k("count", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(sug.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Integer num;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            num = (Integer) ((ut3) zk5VarB).l(emvVar, 0, sug.a);
        } else {
            Integer num2 = null;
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
                    num2 = (Integer) zk5VarB.l(emvVar, 0, sug.a);
                    i2 = 1;
                }
            }
            num = num2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new lia(num, i);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        lia liaVar = (lia) obj;
        liaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.q(emvVar, 0, sug.a, liaVar.a);
        bl5VarB.a(emvVar);
    }
}
