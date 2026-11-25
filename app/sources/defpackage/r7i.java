package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r7i implements k8i, i04 {
    public final l8i c;
    public final i54 d;
    public final Object b = new Object();
    public boolean e = false;
    public ov9 f = null;

    public r7i(l8i l8iVar, i54 i54Var) {
        this.c = l8iVar;
        this.d = i54Var;
        if (l8iVar.getLifecycle().b().isAtLeast(k7i.STARTED)) {
            i54Var.p();
        } else {
            i54Var.s();
        }
        l8iVar.getLifecycle().a(this);
    }

    @Override // defpackage.i04
    public final i34 a() {
        return this.d.b.c;
    }

    public final void c(ov9 ov9Var) {
        synchronized (this.b) {
            try {
                if (this.f == null) {
                    this.f = ov9Var;
                } else {
                    ArrayList arrayList = new ArrayList((List) this.f.g);
                    arrayList.addAll((List) ov9Var.g);
                    this.f = new ov9(arrayList, (List) ov9Var.b);
                }
                synchronized (this.d.l) {
                }
                i54 i54Var = this.d;
                List list = (List) ov9Var.b;
                synchronized (i54Var.l) {
                    i54Var.i = list;
                }
                synchronized (this.d.l) {
                }
                i54 i54Var2 = this.d;
                Range range = (Range) ov9Var.c;
                synchronized (i54Var2.l) {
                    i54Var2.j = range;
                }
                i34 i34VarA = a();
                i34VarA.getClass();
                xi50 xi50VarT = pw5.t(i34VarA, ov9Var);
                ((ScheduledExecutorService) ov9Var.e).execute(new om8(xi50VarT, ov9Var, (byte) 29));
                this.d.c((List) ov9Var.g, xi50VarT);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final l8i i() {
        l8i l8iVar;
        synchronized (this.b) {
            l8iVar = this.c;
        }
        return l8iVar;
    }

    public final List j() {
        List listUnmodifiableList;
        synchronized (this.b) {
            listUnmodifiableList = Collections.unmodifiableList(this.d.w());
        }
        return listUnmodifiableList;
    }

    @h5o(j7i.ON_DESTROY)
    public void onDestroy(l8i l8iVar) {
        synchronized (this.b) {
            i54 i54Var = this.d;
            i54Var.z((ArrayList) i54Var.w());
        }
    }

    @h5o(j7i.ON_PAUSE)
    public void onPause(l8i l8iVar) {
        this.d.b.f(false);
    }

    @h5o(j7i.ON_RESUME)
    public void onResume(l8i l8iVar) {
        this.d.b.f(true);
    }

    @h5o(j7i.ON_START)
    public void onStart(l8i l8iVar) {
        synchronized (this.b) {
            try {
                if (!this.e) {
                    this.d.p();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @h5o(j7i.ON_STOP)
    public void onStop(l8i l8iVar) {
        synchronized (this.b) {
            try {
                if (!this.e) {
                    this.d.s();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p() {
        synchronized (this.b) {
            try {
                if (this.e) {
                    return;
                }
                onStop(this.c);
                this.e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q() {
        synchronized (this.b) {
            try {
                if (this.e) {
                    this.e = false;
                    if (this.c.getLifecycle().b().isAtLeast(k7i.STARTED)) {
                        onStart(this.c);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
