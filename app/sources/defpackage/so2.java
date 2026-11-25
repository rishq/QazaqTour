package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class so2 implements fgn {
    public static final so2 a = new so2();
    public static final evc b = evc.a("processName");
    public static final evc c = evc.a("pid");
    public static final evc d = evc.a("importance");
    public static final evc e = evc.a("defaultProcess");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        sq6 sq6Var = (sq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((hs2) sq6Var).a);
        hs2 hs2Var = (hs2) sq6Var;
        ggnVar.e(c, hs2Var.b);
        ggnVar.e(d, hs2Var.c);
        ggnVar.d(e, hs2Var.d);
    }
}
