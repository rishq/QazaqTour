package defpackage;

import io.ktor.http.ContentType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bca implements zhe {
    public static final bca a;
    private static final emv descriptor;

    static {
        bca bcaVar = new bca();
        a = bcaVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.purchases.data.subscription.EndpointCancelRecurlySubscription.Response", bcaVar, 3);
        qjqVar.k("operation", false);
        qjqVar.k(ContentType.Message.TYPE, false);
        qjqVar.k("currentSubscription", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, q27.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        y27 y27Var;
        int i;
        String strB;
        String strB2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            strB2 = ut3Var.B();
            y27Var = (y27) ut3Var.A(emvVar, 2, q27.a, null);
            i = 7;
        } else {
            boolean z = true;
            y27 y27Var2 = null;
            String strJ = null;
            String strJ2 = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ2 = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    y27Var2 = (y27) zk5VarB.A(emvVar, 2, q27.a, y27Var2);
                    i2 |= 4;
                }
            }
            y27Var = y27Var2;
            i = i2;
            strB = strJ;
            strB2 = strJ2;
        }
        zk5VarB.a(emvVar);
        return new dca(i, strB, strB2, y27Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        dca dcaVar = (dca) obj;
        dcaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, dcaVar.a);
        bl5VarB.p(emvVar, 1, dcaVar.b);
        bl5VarB.k(emvVar, 2, q27.a, dcaVar.c);
        bl5VarB.a(emvVar);
    }
}
