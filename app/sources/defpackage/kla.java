package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kla implements zhe {
    public static final kla a;
    private static final emv descriptor;

    static {
        kla klaVar = new kla();
        a = klaVar;
        descriptor = new qjq("com.qazaqtour.feature.yearinreview.data.service.EndpointReelsActiveSlides.Response.Slide.Unknown", klaVar, 0);
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[0];
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int iY;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if ((zk5VarB instanceof q78) || (iY = zk5VarB.y(emvVar)) == -1) {
            zk5VarB.a(emvVar);
            return new mla();
        }
        lr6.g(iY);
        return null;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ((mla) obj).getClass();
        emv emvVar = descriptor;
        taaVar.b(emvVar).a(emvVar);
    }
}
