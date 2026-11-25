package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class aew implements zhe {
    public static final aew a;
    private static final emv descriptor;

    static {
        aew aewVar = new aew();
        a = aewVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.SingleCommunityFeedPostFragmentLaunchConfiguration.FromDeepLink", aewVar, 1);
        qjqVar.k("deepLink", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{fnc.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        hnc hncVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            hncVar = (hnc) ((ut3) zk5VarB).A(emvVar, 0, fnc.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            hncVar = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    hncVar = (hnc) zk5VarB.A(emvVar, 0, fnc.a, hncVar);
                    i2 = 1;
                }
            }
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new cew(i, hncVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        cew cewVar = (cew) obj;
        cewVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, fnc.a, cewVar.b);
        bl5VarB.a(emvVar);
    }
}
