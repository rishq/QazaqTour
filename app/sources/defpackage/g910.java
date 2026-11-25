package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g910 implements zhe {
    public static final g910 a;
    private static final emv descriptor;

    static {
        g910 g910Var = new g910();
        a = g910Var;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.config.remote.UiRemoteConfig", g910Var, 4);
        qjqVar.k("breadcrumbs", true);
        qjqVar.k("taps", true);
        qjqVar.k("web_views", true);
        qjqVar.k("fragments", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        sug sugVar = sug.a;
        return new egh[]{cn3.V(sugVar), cn3.V(sugVar), cn3.V(sugVar), cn3.V(sugVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Integer num;
        int i;
        Integer num2;
        Integer num3;
        Integer num4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            sug sugVar = sug.a;
            ut3 ut3Var = (ut3) zk5VarB;
            Integer num5 = (Integer) ut3Var.l(emvVar, 0, sugVar);
            Integer num6 = (Integer) ut3Var.l(emvVar, 1, sugVar);
            Integer num7 = (Integer) ut3Var.l(emvVar, 2, sugVar);
            num = (Integer) ut3Var.l(emvVar, 3, sugVar);
            i = 15;
            num2 = num7;
            num3 = num6;
            num4 = num5;
        } else {
            Integer num8 = null;
            Integer num9 = null;
            Integer num10 = null;
            Integer num11 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    num11 = (Integer) zk5VarB.l(emvVar, 0, sug.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    num10 = (Integer) zk5VarB.l(emvVar, 1, sug.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    num9 = (Integer) zk5VarB.l(emvVar, 2, sug.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    num8 = (Integer) zk5VarB.l(emvVar, 3, sug.a);
                    i2 |= 8;
                }
            }
            num = num8;
            i = i2;
            num2 = num9;
            num3 = num10;
            num4 = num11;
        }
        zk5VarB.a(emvVar);
        return new i910(i, num4, num3, num2, num);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        i910 i910Var = (i910) obj;
        i910Var.getClass();
        Integer num = i910Var.d;
        Integer num2 = i910Var.c;
        Integer num3 = i910Var.b;
        Integer num4 = i910Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || num4 != null) {
            bl5VarB.q(emvVar, 0, sug.a, num4);
        }
        if (bl5VarB.e(emvVar) || num3 != null) {
            bl5VarB.q(emvVar, 1, sug.a, num3);
        }
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 2, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 3, sug.a, num);
        }
        bl5VarB.a(emvVar);
    }
}
