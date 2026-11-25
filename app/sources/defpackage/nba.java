package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nba implements zhe {
    public static final nba a;
    private static final emv descriptor;

    static {
        nba nbaVar = new nba();
        a = nbaVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.network.service.video.EndpointAttachMapVideo.Request", nbaVar, 4);
        qjqVar.k("video_id", false);
        qjqVar.k("latitude", true);
        qjqVar.k("longitude", true);
        qjqVar.k("recorded_at", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ql9 ql9Var = ql9.a;
        return new egh[]{ojj.a, cn3.V(ql9Var), cn3.V(ql9Var), cn3.V(gdx.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        Double d;
        Double d2;
        long j;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            ql9 ql9Var = ql9.a;
            Double d3 = (Double) ut3Var.l(emvVar, 1, ql9Var);
            Double d4 = (Double) ut3Var.l(emvVar, 2, ql9Var);
            str = (String) ut3Var.l(emvVar, 3, gdx.a);
            i = 15;
            d = d4;
            d2 = d3;
            j = jO;
        } else {
            boolean z = true;
            long jR = 0;
            String str2 = null;
            Double d5 = null;
            Double d6 = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    d6 = (Double) zk5VarB.l(emvVar, 1, ql9.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    d5 = (Double) zk5VarB.l(emvVar, 2, ql9.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    str2 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i2 |= 8;
                }
            }
            str = str2;
            i = i2;
            d = d5;
            d2 = d6;
            j = jR;
        }
        zk5VarB.a(emvVar);
        return new pba(i, j, d2, d, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        pba pbaVar = (pba) obj;
        pbaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        long j = pbaVar.a;
        String str = pbaVar.d;
        Double d = pbaVar.c;
        Double d2 = pbaVar.b;
        bl5VarB.g(emvVar, 0, j);
        if (bl5VarB.e(emvVar) || d2 != null) {
            bl5VarB.q(emvVar, 1, ql9.a, d2);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 2, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
