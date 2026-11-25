package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vl3 extends lx2 {
    public d74 a;
    public Function1 b;

    @Override // defpackage.lx2
    public final void a() {
        this.b = null;
        this.a = null;
    }

    @Override // defpackage.lx2
    public final void b(Throwable th) {
        d74 d74Var = this.a;
        if (d74Var != null) {
            ect ectVar = gct.c;
            d74Var.resumeWith(hzg.p(th));
        }
    }
}
