package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m1u implements zhe {
    public static final m1u a;
    private static final emv descriptor;

    static {
        m1u m1uVar = new m1u();
        a = m1uVar;
        qjq qjqVar = new qjq("com.alltrails.byot.data.model.response.RouteHeroProfilePhotoTourResponseApiModel.ProfilePhotoResponseApiModel", m1uVar, 2);
        qjqVar.k("id", false);
        qjqVar.k("photoHash", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ojj.a, gdx.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        String strB;
        long jO;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            jO = ut3Var.o();
            strB = ut3Var.B();
            i = 3;
        } else {
            boolean z = true;
            long jR = 0;
            String strJ = null;
            i = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 1);
                    i |= 2;
                }
            }
            strB = strJ;
            jO = jR;
        }
        zk5VarB.a(emvVar);
        return new o1u(i, jO, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        o1u o1uVar = (o1u) obj;
        o1uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.g(emvVar, 0, o1uVar.a);
        bl5VarB.p(emvVar, 1, o1uVar.b);
        bl5VarB.a(emvVar);
    }
}
