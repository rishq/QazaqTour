package defpackage;

import io.ktor.http.ContentType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uka implements zhe {
    public static final uka a;
    private static final emv descriptor;

    static {
        uka ukaVar = new uka();
        a = ukaVar;
        qjq qjqVar = new qjq("com.qazaqtour.feature.yearinreview.data.service.EndpointReelsActiveSlides.Response.Slide.StampGrid.Stamp", ukaVar, 1);
        qjqVar.k(ContentType.Image.TYPE, false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{aka.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        cka ckaVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            ckaVar = (cka) ((ut3) zk5VarB).A(emvVar, 0, aka.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            ckaVar = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    ckaVar = (cka) zk5VarB.A(emvVar, 0, aka.a, ckaVar);
                    i2 = 1;
                }
            }
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new wka(i, ckaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        wka wkaVar = (wka) obj;
        wkaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, aka.a, wkaVar.a);
        bl5VarB.a(emvVar);
    }
}
