package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k1u implements zhe {
    public static final k1u a;
    private static final emv descriptor;

    static {
        k1u k1uVar = new k1u();
        a = k1uVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.response.RouteHeroProfilePhotoTourResponseApiModel", k1uVar, 2);
        qjqVar.k("profile_photo", false);
        qjqVar.k("count", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(m1u.a), sug.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        o1u o1uVar;
        int iK;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            o1uVar = (o1u) ut3Var.l(emvVar, 0, m1u.a);
            iK = ut3Var.k();
            i = 3;
        } else {
            boolean z = true;
            int iN = 0;
            int i2 = 0;
            o1u o1uVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    o1uVar2 = (o1u) zk5VarB.l(emvVar, 0, m1u.a);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    iN = zk5VarB.n(emvVar, 1);
                    i2 |= 2;
                }
            }
            o1uVar = o1uVar2;
            iK = iN;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new p1u(i, o1uVar, iK);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        p1u p1uVar = (p1u) obj;
        p1uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.q(emvVar, 0, m1u.a, p1uVar.a);
        bl5VarB.B(1, p1uVar.b, emvVar);
        bl5VarB.a(emvVar);
    }
}
