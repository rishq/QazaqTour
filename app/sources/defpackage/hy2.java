package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hy2 implements zhe {
    public static final hy2 a;
    private static final emv descriptor;

    static {
        hy2 hy2Var = new hy2();
        a = hy2Var;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.config.remote.BackgroundActivityRemoteConfig", hy2Var, 1);
        qjqVar.k("threshold", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(fcd.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Float f;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            f = (Float) ((ut3) zk5VarB).l(emvVar, 0, fcd.a);
        } else {
            Float f2 = null;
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
                    f2 = (Float) zk5VarB.l(emvVar, 0, fcd.a);
                    i2 = 1;
                }
            }
            f = f2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new jy2(i, f);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        jy2 jy2Var = (jy2) obj;
        jy2Var.getClass();
        Float f = jy2Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || f != null) {
            bl5VarB.q(emvVar, 0, fcd.a, f);
        }
        bl5VarB.a(emvVar);
    }
}
