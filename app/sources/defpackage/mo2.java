package defpackage;

import io.ktor.http.ContentDisposition;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mo2 implements fgn {
    public static final mo2 a = new mo2();
    public static final evc b = evc.a("baseAddress");
    public static final evc c = evc.a(ContentDisposition.Parameters.Size);
    public static final evc d = evc.a("name");
    public static final evc e = evc.a("uuid");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        mq6 mq6Var = (mq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.g(b, ((as2) mq6Var).a);
        as2 as2Var = (as2) mq6Var;
        ggnVar.g(c, as2Var.b);
        ggnVar.a(d, as2Var.c);
        String str = as2Var.d;
        ggnVar.a(e, str != null ? str.getBytes(dr6.a) : null);
    }
}
