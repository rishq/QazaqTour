package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fo1 implements zhe {
    public static final fo1 a;
    private static final emv descriptor;

    static {
        fo1 fo1Var = new fo1();
        a = fo1Var;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.config.remote.AppExitInfoConfig", fo1Var, 3);
        qjqVar.k("app_exit_info_traces_limit", true);
        qjqVar.k("pct_aei_enabled_v2", true);
        qjqVar.k("aei_max_num", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        sug sugVar = sug.a;
        return new egh[]{cn3.V(sugVar), cn3.V(fcd.a), cn3.V(sugVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Integer num;
        int i;
        Float f;
        Integer num2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            sug sugVar = sug.a;
            ut3 ut3Var = (ut3) zk5VarB;
            num2 = (Integer) ut3Var.l(emvVar, 0, sugVar);
            f = (Float) ut3Var.l(emvVar, 1, fcd.a);
            num = (Integer) ut3Var.l(emvVar, 2, sugVar);
            i = 7;
        } else {
            Integer num3 = null;
            Float f2 = null;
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
                } else if (iY == 1) {
                    f2 = (Float) zk5VarB.l(emvVar, 1, fcd.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    num3 = (Integer) zk5VarB.l(emvVar, 2, sug.a);
                    i2 |= 4;
                }
            }
            num = num3;
            i = i2;
            f = f2;
            num2 = num4;
        }
        zk5VarB.a(emvVar);
        return new ho1(i, num2, f, num);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ho1 ho1Var = (ho1) obj;
        ho1Var.getClass();
        Integer num = ho1Var.c;
        Float f = ho1Var.b;
        Integer num2 = ho1Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 0, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || f != null) {
            bl5VarB.q(emvVar, 1, fcd.a, f);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 2, sug.a, num);
        }
        bl5VarB.a(emvVar);
    }
}
