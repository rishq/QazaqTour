package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dt00 implements zhe {
    public static final dt00 a;
    private static final emv descriptor;

    static {
        dt00 dt00Var = new dt00();
        a = dt00Var;
        qjq qjqVar = new qjq("com.alltrails.shared.trip.assistant.analytics.TripAssistantAnalyticsContext", dt00Var, 3);
        qjqVar.k("entryPoint", false);
        qjqVar.k("parkId", true);
        qjqVar.k("locationId", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ojj ojjVar = ojj.a;
        return new egh[]{ft00.d[0].getValue(), cn3.V(ojjVar), cn3.V(ojjVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ot00 ot00Var;
        Long l;
        int i;
        Long l2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ft00.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            ot00Var = (ot00) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            ojj ojjVar = ojj.a;
            l2 = (Long) ut3Var.l(emvVar, 1, ojjVar);
            l = (Long) ut3Var.l(emvVar, 2, ojjVar);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            ot00 ot00Var2 = null;
            Long l3 = null;
            Long l4 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    ot00Var2 = (ot00) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), ot00Var2);
                    i2 |= 1;
                } else if (iY == 1) {
                    l4 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    l3 = (Long) zk5VarB.l(emvVar, 2, ojj.a);
                    i2 |= 4;
                }
            }
            ot00Var = ot00Var2;
            l = l3;
            i = i2;
            l2 = l4;
        }
        zk5VarB.a(emvVar);
        return new ft00(i, ot00Var, l2, l);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ft00 ft00Var = (ft00) obj;
        ft00Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        egh eghVar = (egh) ft00.d[0].getValue();
        ot00 ot00Var = ft00Var.a;
        Long l = ft00Var.c;
        Long l2 = ft00Var.b;
        bl5VarB.k(emvVar, 0, eghVar, ot00Var);
        if (bl5VarB.e(emvVar) || l2 != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l2);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 2, ojj.a, l);
        }
        bl5VarB.a(emvVar);
    }
}
