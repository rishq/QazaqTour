package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xux implements zhe {
    public static final xux a;
    private static final emv descriptor;

    static {
        xux xuxVar = new xux();
        a = xuxVar;
        qjq qjqVar = new qjq("com.qazaqtour.overlays.data.model.SurfaceTypesApiModel", xuxVar, 1);
        qjqVar.k("surfaceTypes", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cvx.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        kvx kvxVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            kvxVar = (kvx) ((ut3) zk5VarB).A(emvVar, 0, cvx.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            kvxVar = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    kvxVar = (kvx) zk5VarB.A(emvVar, 0, cvx.a, kvxVar);
                    i2 = 1;
                }
            }
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new lvx(i, kvxVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        lvx lvxVar = (lvx) obj;
        lvxVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, cvx.a, lvxVar.a);
        bl5VarB.a(emvVar);
    }
}
