package defpackage;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pw3 extends sfj {
    public final m63 a;
    public final m63 b;
    public final m63 c;
    public final m63 d;

    public pw3(m63 m63Var, m63 m63Var2, m63 m63Var3, m63 m63Var4) {
        this.a = m63Var;
        this.b = m63Var2;
        this.c = m63Var3;
        this.d = m63Var4;
    }

    @Override // defpackage.sfj
    public final void a(xvv xvvVar, String str, String str2) {
        xvvVar.getClass();
        str2.getClass();
        if (str2.length() > 0) {
            str = u.j("#", str2, ServerSentEventKt.SPACE, str);
        }
        switch (ow3.a[xvvVar.ordinal()]) {
            case 1:
            case 2:
                this.a.invoke(str);
                break;
            case 3:
                this.b.invoke(str);
                break;
            case 4:
                this.c.invoke(str);
                break;
            case 5:
            case 6:
                this.d.invoke(str);
                break;
            default:
                k530.a();
                break;
        }
    }
}
