package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u8u implements zhe {
    public static final u8u a;
    private static final emv descriptor;

    static {
        u8u u8uVar = new u8u();
        a = u8uVar;
        qjq qjqVar = new qjq("com.alltrails.byot.data.model.response.RoutingInfoResponseApiModel.CostingOptions.Option", u8uVar, 3);
        qjqVar.k("default", true);
        qjqVar.k("maximum", true);
        qjqVar.k("minimum", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        sug sugVar = sug.a;
        return new egh[]{sugVar, sugVar, sugVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int iK;
        int iK2;
        int iK3;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            iK2 = ut3Var.k();
            iK3 = ut3Var.k();
            iK = ut3Var.k();
            i = 7;
        } else {
            boolean z = true;
            int iN = 0;
            int iN2 = 0;
            int iN3 = 0;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    iN2 = zk5VarB.n(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    iN3 = zk5VarB.n(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    iN = zk5VarB.n(emvVar, 2);
                    i2 |= 4;
                }
            }
            iK = iN;
            iK2 = iN2;
            iK3 = iN3;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new w8u(i, iK2, iK3, iK);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        w8u w8uVar = (w8u) obj;
        w8uVar.getClass();
        int i = w8uVar.c;
        int i2 = w8uVar.b;
        int i3 = w8uVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || i3 != -1) {
            bl5VarB.B(0, i3, emvVar);
        }
        if (bl5VarB.e(emvVar) || i2 != -1) {
            bl5VarB.B(1, i2, emvVar);
        }
        if (bl5VarB.e(emvVar) || i != -1) {
            bl5VarB.B(2, i, emvVar);
        }
        bl5VarB.a(emvVar);
    }
}
