package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class jal extends szr {
    public final Object p = new Object();
    public int q = 0;
    public final ArrayList r = new ArrayList();
    public final String n = getClass().getSimpleName();
    public final fpr o = new fpr();

    public final void W() {
        synchronized (this.p) {
            y.a(this.n, "Ending notification batch");
            this.q--;
            X();
        }
    }

    public final void X() {
        synchronized (this.p) {
            try {
                if (this.q == 0) {
                    y.g(this.n, "Flushing notification batch");
                    Iterator it = this.r.iterator();
                    while (it.hasNext()) {
                        this.o.g(it.next());
                    }
                    this.r.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Y(Object obj) {
        synchronized (this.p) {
            try {
                if (this.q > 0) {
                    y.g(getClass().getSimpleName(), "Batching notification: " + obj.toString());
                    this.r.add(obj);
                } else {
                    y.g(getClass().getSimpleName(), "notifyChange: " + obj.toString());
                    this.o.g(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Z() {
        synchronized (this.p) {
            y.a(this.n, "Starting notification batch");
            this.q++;
        }
    }
}
