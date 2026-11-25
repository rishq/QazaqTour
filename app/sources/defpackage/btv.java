package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class btv implements zhe {
    public static final btv a;
    private static final emv descriptor;

    static {
        btv btvVar = new btv();
        a = btvVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.config.remote.SessionRemoteConfig", btvVar, 1);
        qjqVar.k("enable", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(ig3.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Boolean bool;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            bool = (Boolean) ((ut3) zk5VarB).l(emvVar, 0, ig3.a);
        } else {
            Boolean bool2 = null;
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
                    bool2 = (Boolean) zk5VarB.l(emvVar, 0, ig3.a);
                    i2 = 1;
                }
            }
            bool = bool2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new dtv(i, bool);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        dtv dtvVar = (dtv) obj;
        dtvVar.getClass();
        Boolean bool = dtvVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || bool != null) {
            bl5VarB.q(emvVar, 0, ig3.a, bool);
        }
        bl5VarB.a(emvVar);
    }
}
