package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rzp implements zhe {
    public static final rzp a;
    private static final emv descriptor;

    static {
        rzp rzpVar = new rzp();
        a = rzpVar;
        qjq qjqVar = new qjq("com.alltrails.permits.data.model.PermitNotificationRequestApiModel", rzpVar, 3);
        qjqVar.k("permitId", false);
        qjqVar.k("tripDate", false);
        qjqVar.k("added_from_trail_id", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ojj ojjVar = ojj.a;
        return new egh[]{ojjVar, gdx.a, ojjVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strJ;
        int i;
        long j;
        long jO;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO2 = ut3Var.o();
            strJ = ut3Var.B();
            i = 7;
            j = jO2;
            jO = ut3Var.o();
        } else {
            boolean z = true;
            long jR = 0;
            long jR2 = 0;
            strJ = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    jR2 = zk5VarB.r(emvVar, 2);
                    i2 |= 4;
                }
            }
            i = i2;
            j = jR;
            jO = jR2;
        }
        String str = strJ;
        zk5VarB.a(emvVar);
        return new tzp(i, j, jO, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        tzp tzpVar = (tzp) obj;
        tzpVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.g(emvVar, 0, tzpVar.a);
        bl5VarB.p(emvVar, 1, tzpVar.b);
        bl5VarB.g(emvVar, 2, tzpVar.c);
        bl5VarB.a(emvVar);
    }
}
