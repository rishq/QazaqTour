package defpackage;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class aa1 extends io6 {
    public static final v2y l = myh.b(p41.n);
    public static final y91 m = new y91(0);
    public final Choreographer b;
    public final Handler c;
    public boolean h;
    public boolean i;
    public final da1 k;
    public final Object d = new Object();
    public final x42 e = new x42();
    public ArrayList f = new ArrayList();
    public ArrayList g = new ArrayList();
    public final z91 j = new z91(this);

    public aa1(Choreographer choreographer, Handler handler) {
        this.b = choreographer;
        this.c = handler;
        this.k = new da1(choreographer, this);
    }

    @Override // defpackage.io6
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        synchronized (this.d) {
            try {
                this.e.addLast(runnable);
                if (!this.h) {
                    this.h = true;
                    this.c.post(this.j);
                    if (!this.i) {
                        this.i = true;
                        this.b.postFrameCallback(this.j);
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r() {
        Runnable runnable;
        boolean z;
        do {
            synchronized (this.d) {
                x42 x42Var = this.e;
                runnable = (Runnable) (x42Var.isEmpty() ? null : x42Var.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (this.d) {
                    x42 x42Var2 = this.e;
                    runnable = (Runnable) (x42Var2.isEmpty() ? null : x42Var2.removeFirst());
                }
            }
            synchronized (this.d) {
                if (this.e.isEmpty()) {
                    z = false;
                    this.h = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }
}
