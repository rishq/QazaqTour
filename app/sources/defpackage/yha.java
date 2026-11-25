package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yha implements zhe {
    public static final yha a;
    private static final emv descriptor;

    static {
        yha yhaVar = new yha();
        a = yhaVar;
        qjq qjqVar = new qjq("com.alltrails.infra.network.service.video.EndpointPostVideoDirectUpload.Response", yhaVar, 3);
        qjqVar.k("id", false);
        qjqVar.k("uploadUrl", false);
        qjqVar.k("uploadId", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{ojj.a, gdxVar, gdxVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strJ;
        String strB;
        long j;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            strJ = ut3Var.B();
            strB = ut3Var.B();
            j = jO;
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            long jR = 0;
            String strJ2 = null;
            strJ = null;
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
                    strJ2 = zk5VarB.j(emvVar, 2);
                    i2 |= 4;
                }
            }
            strB = strJ2;
            j = jR;
            i = i2;
        }
        String str = strJ;
        zk5VarB.a(emvVar);
        return new aia(j, str, strB, i);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        aia aiaVar = (aia) obj;
        aiaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.g(emvVar, 0, aiaVar.a);
        bl5VarB.p(emvVar, 1, aiaVar.b);
        bl5VarB.p(emvVar, 2, aiaVar.c);
        bl5VarB.a(emvVar);
    }
}
