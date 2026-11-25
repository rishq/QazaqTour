package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wgi implements lpi {
    public ArrayList b;
    public ArrayList c;
    public final boolean d;
    public final AtomicInteger e;
    public final ww3 f = dl5.G(new ecf((Object) this, (byte) 6));
    public tw3 g;

    public wgi(ArrayList arrayList, boolean z, pg9 pg9Var) {
        this.b = arrayList;
        this.c = new ArrayList(arrayList.size());
        this.d = z;
        this.e = new AtomicInteger(arrayList.size());
        k(new vd(this, (byte) 14), pg9.b());
        if (this.b.isEmpty()) {
            this.g.a(new ArrayList(this.c));
            return;
        }
        for (int i = 0; i < this.b.size(); i++) {
            this.c.add(null);
        }
        ArrayList arrayList2 = this.b;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            lpi lpiVar = (lpi) arrayList2.get(i2);
            lpiVar.k(new hm1((Object) this, i2, (Object) lpiVar, (byte) 4), pg9Var);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((lpi) it.next()).cancel(z);
            }
        }
        return this.f.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        ArrayList<lpi> arrayList = this.b;
        if (arrayList != null && !isDone()) {
            loop0: for (lpi lpiVar : arrayList) {
                while (!lpiVar.isDone()) {
                    try {
                        lpiVar.get();
                    } catch (Error e) {
                        throw e;
                    } catch (InterruptedException e2) {
                        throw e2;
                    } catch (Throwable unused) {
                        if (this.d) {
                            return (List) this.f.c.get();
                        }
                    }
                }
            }
        }
        return (List) this.f.c.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f.c.isDone();
    }

    @Override // defpackage.lpi
    public final void k(Runnable runnable, Executor executor) {
        this.f.c.k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return (List) this.f.c.get(j, timeUnit);
    }
}
