package defpackage;

import io.ktor.http.ContentType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cfa implements zhe {
    public static final cfa a;
    private static final emv descriptor;

    static {
        cfa cfaVar = new cfa();
        a = cfaVar;
        qjq qjqVar = new qjq("com.alltrails.infra.network.service.video.EndpointGetMapVideos.Response.MapVideo", cfaVar, 3);
        qjqVar.k("id", false);
        qjqVar.k("mapId", false);
        qjqVar.k(ContentType.Video.TYPE, false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ojj ojjVar = ojj.a;
        return new egh[]{ojjVar, ojjVar, ffa.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        hfa hfaVar;
        int i;
        long j;
        long j2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            long jO2 = ut3Var.o();
            hfaVar = (hfa) ut3Var.A(emvVar, 2, ffa.a, null);
            i = 7;
            j = jO;
            j2 = jO2;
        } else {
            boolean z = true;
            long jR = 0;
            long jR2 = 0;
            hfa hfaVar2 = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    jR2 = zk5VarB.r(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    hfaVar2 = (hfa) zk5VarB.A(emvVar, 2, ffa.a, hfaVar2);
                    i2 |= 4;
                }
            }
            hfaVar = hfaVar2;
            i = i2;
            j = jR;
            j2 = jR2;
        }
        zk5VarB.a(emvVar);
        return new efa(i, j, j2, hfaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        efa efaVar = (efa) obj;
        efaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.g(emvVar, 0, efaVar.a);
        bl5VarB.g(emvVar, 1, efaVar.b);
        bl5VarB.k(emvVar, 2, ffa.a, efaVar.c);
        bl5VarB.a(emvVar);
    }
}
