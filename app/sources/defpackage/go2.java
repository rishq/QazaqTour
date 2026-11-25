package defpackage;

import io.ktor.http.ContentDisposition;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class go2 implements fgn {
    public static final go2 a = new go2();
    public static final evc b = evc.a(ContentDisposition.Parameters.FileName);
    public static final evc c = evc.a("contents");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        hq6 hq6Var = (hq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((pr2) hq6Var).a);
        ggnVar.a(c, ((pr2) hq6Var).b);
    }
}
