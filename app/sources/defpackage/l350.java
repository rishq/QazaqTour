package defpackage;

import com.google.android.gms.tasks.Task;
import io.netty.handler.codec.http.HttpConstants;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l350 implements e070, l7o, b5o, n4o {
    public final /* synthetic */ byte b;
    public final Executor c;
    public final wk6 d;
    public final w470 e;

    public /* synthetic */ l350(Executor executor, wk6 wk6Var, w470 w470Var, byte b) {
        this.b = b;
        this.c = executor;
        this.d = wk6Var;
        this.e = w470Var;
    }

    @Override // defpackage.e070
    public final void a(Task task) {
        switch (this.b) {
            case 0:
                this.c.execute(new g050(this, task, false, (byte) 12));
                break;
            default:
                this.c.execute(new g050(this, task, false, HttpConstants.CR));
                break;
        }
    }

    @Override // defpackage.n4o
    public void e() {
        this.e.d();
    }

    @Override // defpackage.e070
    public final void g() {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.l7o
    public void onSuccess(Object obj) {
        this.e.a(obj);
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        this.e.c(exc);
    }
}
