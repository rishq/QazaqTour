package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u2u implements zhe {
    public static final u2u a;
    private static final emv descriptor;

    static {
        u2u u2uVar = new u2u();
        a = u2uVar;
        qjq qjqVar = new qjq("com.alltrails.custom.route.details.data.model.response.RoutePhotosCarouselResponseApiModel.PhotoResponseApiModel", u2uVar, 1);
        qjqVar.k("id", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ojj.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        long jR;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            jR = ((ut3) zk5VarB).o();
        } else {
            jR = 0;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    jR = zk5VarB.r(emvVar, 0);
                    i2 = 1;
                }
            }
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new w2u(i, jR);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        w2u w2uVar = (w2u) obj;
        w2uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.g(emvVar, 0, w2uVar.a);
        bl5VarB.a(emvVar);
    }
}
