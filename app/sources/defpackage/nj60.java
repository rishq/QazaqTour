package defpackage;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nj60 implements e070, l7o, b5o, n4o {
    public final /* synthetic */ byte b;
    public final Executor c;
    public final Object d;
    public Object e;

    public nj60(Executor executor, n4o n4oVar) {
        this.b = (byte) 0;
        this.d = new Object();
        this.c = executor;
        this.e = n4oVar;
    }

    @Override // defpackage.e070
    public final void a(Task task) {
        byte b = 14;
        byte b2 = 18;
        boolean z = false;
        switch (this.b) {
            case 0:
                if (task.isCanceled()) {
                    synchronized (this.d) {
                        try {
                            if (((n4o) this.e) != null) {
                                this.c.execute(new kd50(this, b2));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
            case 1:
                synchronized (this.d) {
                    try {
                        if (((OnCompleteListener) this.e) == null) {
                            return;
                        }
                        this.c.execute(new g050(this, task, z, b));
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                if (task.isSuccessful() || task.isCanceled()) {
                    return;
                }
                synchronized (this.d) {
                    try {
                        if (((b5o) this.e) != null) {
                            this.c.execute(new m650(this, task, z, b));
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
            case 3:
                if (task.isSuccessful()) {
                    synchronized (this.d) {
                        try {
                            if (((l7o) this.e) != null) {
                                this.c.execute(new g050(this, task, z, (byte) 16));
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    return;
                }
                return;
            default:
                this.c.execute(new g050(this, task, z, b2));
                return;
        }
    }

    @Override // defpackage.n4o
    public void e() {
        ((w470) this.e).d();
    }

    @Override // defpackage.e070
    public final void g() {
        switch (this.b) {
            case 0:
                synchronized (this.d) {
                    this.e = null;
                    break;
                }
                return;
            case 1:
                synchronized (this.d) {
                    this.e = null;
                    break;
                }
                return;
            case 2:
                synchronized (this.d) {
                    this.e = null;
                    break;
                }
                return;
            case 3:
                synchronized (this.d) {
                    this.e = null;
                    break;
                }
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.l7o
    public void onSuccess(Object obj) {
        ((w470) this.e).a(obj);
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        ((w470) this.e).c(exc);
    }

    public nj60(Executor executor, b5o b5oVar) {
        this.b = (byte) 2;
        this.d = new Object();
        this.c = executor;
        this.e = b5oVar;
    }

    public nj60(Executor executor, l7o l7oVar) {
        this.b = (byte) 3;
        this.d = new Object();
        this.c = executor;
        this.e = l7oVar;
    }

    public nj60(Executor executor, pox poxVar, w470 w470Var) {
        this.b = (byte) 4;
        this.c = executor;
        this.d = poxVar;
        this.e = w470Var;
    }

    public nj60(Executor executor, OnCompleteListener onCompleteListener) {
        this.b = (byte) 1;
        this.d = new Object();
        this.c = executor;
        this.e = onCompleteListener;
    }
}
