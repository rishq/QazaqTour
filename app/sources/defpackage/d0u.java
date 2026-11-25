package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d0u implements zhe {
    public static final d0u a;
    private static final emv descriptor;

    static {
        d0u d0uVar = new d0u();
        a = d0uVar;
        qjq qjqVar = new qjq("com.qazaqtour.route.directions.data.model.RouteDirectionsResponseApiModel", d0uVar, 5);
        qjqVar.k("trailId", true);
        qjqVar.k("atMapId", false);
        qjqVar.k("routeType", true);
        qjqVar.k("method", false);
        qjqVar.k("cues", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ojj ojjVar = ojj.a;
        egh eghVarV = cn3.V(ojjVar);
        gdx gdxVar = gdx.a;
        return new egh[]{eghVarV, ojjVar, cn3.V(gdxVar), gdxVar, q17.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Long l;
        s17 s17Var;
        String str;
        String str2;
        int i;
        long j;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Long l2 = (Long) ut3Var.l(emvVar, 0, ojj.a);
            long jO = ut3Var.o();
            String str3 = (String) ut3Var.l(emvVar, 2, gdx.a);
            String strB = ut3Var.B();
            l = l2;
            s17Var = (s17) ut3Var.A(emvVar, 4, q17.a, null);
            str = str3;
            str2 = strB;
            i = 31;
            j = jO;
        } else {
            boolean z = true;
            int i2 = 0;
            String str4 = null;
            String strJ = null;
            long jR = 0;
            Long l3 = null;
            s17 s17Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                obj = obj;
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    l3 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    jR = zk5VarB.r(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    str4 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else if (iY == 3) {
                    strJ = zk5VarB.j(emvVar, 3);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return obj;
                    }
                    s17Var2 = (s17) zk5VarB.A(emvVar, 4, q17.a, s17Var2);
                    i2 |= 16;
                }
            }
            l = l3;
            s17Var = s17Var2;
            str = str4;
            str2 = strJ;
            i = i2;
            j = jR;
        }
        zk5VarB.a(emvVar);
        return new f0u(i, l, j, str, str2, s17Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        f0u f0uVar = (f0u) obj;
        f0uVar.getClass();
        Long l = f0uVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l);
        }
        long j = f0uVar.b;
        String str = f0uVar.c;
        bl5VarB.g(emvVar, 1, j);
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        bl5VarB.p(emvVar, 3, f0uVar.d);
        bl5VarB.k(emvVar, 4, q17.a, f0uVar.e);
        bl5VarB.a(emvVar);
    }
}
