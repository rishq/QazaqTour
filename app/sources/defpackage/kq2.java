package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kq2 implements fgn {
    public static final kq2 a = new kq2();
    public static final evc b = evc.a("processName");
    public static final evc c = evc.a("pid");
    public static final evc d = evc.a("importance");
    public static final evc e = evc.a("defaultProcess");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        nar narVar = (nar) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, narVar.a);
        ggnVar.e(c, narVar.b);
        ggnVar.e(d, narVar.c);
        ggnVar.d(e, narVar.d);
    }
}
