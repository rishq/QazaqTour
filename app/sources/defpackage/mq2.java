package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mq2 implements fgn {
    public static final mq2 a = new mq2();
    public static final evc b = evc.a("sessionId");
    public static final evc c = evc.a("firstSessionId");
    public static final evc d = evc.a("sessionIndex");
    public static final evc e = evc.a("eventTimestampUs");
    public static final evc f = evc.a("dataCollectionStatus");
    public static final evc g = evc.a("firebaseInstallationId");
    public static final evc h = evc.a("firebaseAuthenticationToken");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        bsv bsvVar = (bsv) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, bsvVar.a);
        ggnVar.a(c, bsvVar.b);
        ggnVar.e(d, bsvVar.c);
        ggnVar.g(e, bsvVar.d);
        ggnVar.a(f, bsvVar.e);
        ggnVar.a(g, bsvVar.f);
        ggnVar.a(h, bsvVar.g);
    }
}
