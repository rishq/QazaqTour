package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r660 extends z560 implements RunnableFuture {
    public volatile h660 i;

    public r660(Callable callable) {
        this.i = new q660(this, callable);
    }

    @Override // defpackage.x460
    public final String b() {
        h660 h660Var = this.i;
        return h660Var != null ? d6e.B("task=[", h660Var.toString(), "]") : super.b();
    }

    @Override // defpackage.x460
    public final void c() {
        h660 h660Var;
        if (m() && (h660Var = this.i) != null) {
            h660Var.g();
        }
        this.i = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        h660 h660Var = this.i;
        if (h660Var != null) {
            h660Var.run();
        }
        this.i = null;
    }
}
