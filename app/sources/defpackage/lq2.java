package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lq2 implements fgn {
    public static final lq2 a = new lq2();
    public static final evc b = evc.a("eventType");
    public static final evc c = evc.a("sessionData");
    public static final evc d = evc.a("applicationInfo");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        qrv qrvVar = (qrv) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, qrvVar.a);
        ggnVar.a(c, qrvVar.b);
        ggnVar.a(d, qrvVar.c);
    }
}
