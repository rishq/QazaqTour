package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oo2 implements fgn {
    public static final oo2 a = new oo2();
    public static final evc b = evc.a(LinkHeader.Parameters.Type);
    public static final evc c = evc.a("reason");
    public static final evc d = evc.a("frames");
    public static final evc e = evc.a("causedBy");
    public static final evc f = evc.a("overflowCount");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        nq6 nq6Var = (nq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((bs2) nq6Var).a);
        bs2 bs2Var = (bs2) nq6Var;
        ggnVar.a(c, bs2Var.b);
        ggnVar.a(d, bs2Var.c);
        ggnVar.a(e, bs2Var.d);
        ggnVar.e(f, bs2Var.e);
    }
}
