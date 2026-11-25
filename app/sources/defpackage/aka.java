package defpackage;

import io.netty.handler.codec.rtsp.RtspHeaders;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class aka implements zhe {
    public static final aka a;
    private static final emv descriptor;

    static {
        aka akaVar = new aka();
        a = akaVar;
        qjq qjqVar = new qjq("com.qazaqtour.feature.yearinreview.data.service.EndpointReelsActiveSlides.Response.Image", akaVar, 2);
        qjqVar.k(RtspHeaders.Values.URL, false);
        qjqVar.k("accessibilityLabel", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            str = (String) ut3Var.l(emvVar, 1, gdx.a);
            i = 3;
        } else {
            int i2 = 0;
            boolean z = true;
            String str2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    str2 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                }
            }
            str = str2;
            i = i2;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new cka(i, strB, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        cka ckaVar = (cka) obj;
        ckaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = ckaVar.a;
        String str2 = ckaVar.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        bl5VarB.a(emvVar);
    }
}
