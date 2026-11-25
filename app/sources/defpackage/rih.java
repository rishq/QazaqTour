package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class rih implements zhe {
    public static final rih a;
    private static final emv descriptor;

    static {
        rih rihVar = new rih();
        a = rihVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.config.remote.KillSwitchRemoteConfig", rihVar, 2);
        qjqVar.k("sig_handler_detection", true);
        qjqVar.k("jetpack_compose", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ig3 ig3Var = ig3.a;
        return new egh[]{cn3.V(ig3Var), cn3.V(ig3Var)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Boolean bool;
        int i;
        Boolean bool2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ig3 ig3Var = ig3.a;
            ut3 ut3Var = (ut3) zk5VarB;
            bool2 = (Boolean) ut3Var.l(emvVar, 0, ig3Var);
            bool = (Boolean) ut3Var.l(emvVar, 1, ig3Var);
            i = 3;
        } else {
            Boolean bool3 = null;
            Boolean bool4 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    bool4 = (Boolean) zk5VarB.l(emvVar, 0, ig3.a);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    bool3 = (Boolean) zk5VarB.l(emvVar, 1, ig3.a);
                    i2 |= 2;
                }
            }
            bool = bool3;
            i = i2;
            bool2 = bool4;
        }
        zk5VarB.a(emvVar);
        return new tih(i, bool2, bool);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        tih tihVar = (tih) obj;
        tihVar.getClass();
        Boolean bool = tihVar.b;
        Boolean bool2 = tihVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || bool2 != null) {
            bl5VarB.q(emvVar, 0, ig3.a, bool2);
        }
        if (bl5VarB.e(emvVar) || bool != null) {
            bl5VarB.q(emvVar, 1, ig3.a, bool);
        }
        bl5VarB.a(emvVar);
    }
}
