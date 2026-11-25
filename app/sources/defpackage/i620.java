package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i620 implements zhe {
    public static final i620 a;
    private static final emv descriptor;

    static {
        i620 i620Var = new i620();
        a = i620Var;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.config.remote.UserSessionRemoteConfig", i620Var, 2);
        qjqVar.k("max_duration_seconds", true);
        qjqVar.k("inactivity_timeout_seconds", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        sug sugVar = sug.a;
        return new egh[]{cn3.V(sugVar), cn3.V(sugVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Integer num;
        int i;
        Integer num2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            sug sugVar = sug.a;
            ut3 ut3Var = (ut3) zk5VarB;
            num2 = (Integer) ut3Var.l(emvVar, 0, sugVar);
            num = (Integer) ut3Var.l(emvVar, 1, sugVar);
            i = 3;
        } else {
            Integer num3 = null;
            Integer num4 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    num4 = (Integer) zk5VarB.l(emvVar, 0, sug.a);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    num3 = (Integer) zk5VarB.l(emvVar, 1, sug.a);
                    i2 |= 2;
                }
            }
            num = num3;
            i = i2;
            num2 = num4;
        }
        zk5VarB.a(emvVar);
        return new k620(i, num2, num);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        k620 k620Var = (k620) obj;
        k620Var.getClass();
        Integer num = k620Var.b;
        Integer num2 = k620Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 0, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 1, sug.a, num);
        }
        bl5VarB.a(emvVar);
    }
}
