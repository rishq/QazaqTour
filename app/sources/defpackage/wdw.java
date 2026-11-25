package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wdw implements zhe {
    public static final wdw a;
    private static final emv descriptor;

    static {
        wdw wdwVar = new wdw();
        a = wdwVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.SingleCommunityFeedPostFragmentLaunchConfiguration.ByUrl", wdwVar, 4);
        qjqVar.k("analyticsPost", false);
        qjqVar.k("showKeyboard", false);
        qjqVar.k("initialScrollPosition", false);
        qjqVar.k("postUrl", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(nz0.a), ig3.a, ydw.f[2].getValue(), gdx.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        wyu wyuVar;
        pz0 pz0Var;
        String strB;
        boolean z;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ydw.f;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            pz0 pz0Var2 = (pz0) ut3Var.l(emvVar, 0, nz0.a);
            boolean zV = ut3Var.v();
            wyuVar = (wyu) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            pz0Var = pz0Var2;
            strB = ut3Var.B();
            z = zV;
            i = 15;
        } else {
            boolean z2 = true;
            boolean zE = false;
            int i2 = 0;
            wyu wyuVar2 = null;
            pz0 pz0Var3 = null;
            String strJ = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z2 = false;
                } else if (iY == 0) {
                    pz0Var3 = (pz0) zk5VarB.l(emvVar, 0, nz0.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    zE = zk5VarB.E(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    wyuVar2 = (wyu) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), wyuVar2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 3);
                    i2 |= 8;
                }
            }
            wyuVar = wyuVar2;
            pz0Var = pz0Var3;
            strB = strJ;
            z = zE;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ydw(i, pz0Var, z, wyuVar, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ydw ydwVar = (ydw) obj;
        ydwVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = ydw.f;
        bl5VarB.q(emvVar, 0, nz0.a, ydwVar.b);
        bl5VarB.j(emvVar, 1, ydwVar.c);
        bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), ydwVar.d);
        bl5VarB.p(emvVar, 3, ydwVar.e);
        bl5VarB.a(emvVar);
    }
}
