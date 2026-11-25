package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pb7 implements zhe {
    public static final pb7 a;
    private static final emv descriptor;

    static {
        pb7 pb7Var = new pb7();
        a = pb7Var;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.navtypes.CustomRouteEditorAction.InitWith.TapAnywhereWithOutAndBack", pb7Var, 2);
        qjqVar.k("mapLocalId", false);
        qjqVar.k("outAndBackDestination", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{b40.c.a.INSTANCE, tie.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        b40.c cVar;
        vie vieVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            cVar = (b40.c) ut3Var.A(emvVar, 0, b40.c.a.INSTANCE, null);
            vieVar = (vie) ut3Var.A(emvVar, 1, tie.a, null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            cVar = null;
            vie vieVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    cVar = (b40.c) zk5VarB.A(emvVar, 0, b40.c.a.INSTANCE, cVar);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    vieVar2 = (vie) zk5VarB.A(emvVar, 1, tie.a, vieVar2);
                    i2 |= 2;
                }
            }
            vieVar = vieVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new rb7(i, cVar, vieVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        rb7 rb7Var = (rb7) obj;
        rb7Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, b40.c.a.INSTANCE, b40.c.m29boximpl(rb7Var.c));
        bl5VarB.k(emvVar, 1, tie.a, rb7Var.d);
        bl5VarB.a(emvVar);
    }
}
