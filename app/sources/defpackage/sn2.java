package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sn2 implements fgn {
    public static final sn2 a = new sn2();
    public static final evc b = evc.a("networkType");
    public static final evc c = evc.a("mobileSubtype");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        dxm dxmVar = (dxm) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((eu2) dxmVar).a);
        ggnVar.a(c, ((eu2) dxmVar).b);
    }
}
