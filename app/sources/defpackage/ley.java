package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ley {
    public final mey a;
    public final String b;
    public boolean c;
    public dey d;
    public final ArrayList e = new ArrayList();
    public boolean f;

    public ley(mey meyVar, String str) {
        this.a = meyVar;
        this.b = str;
    }

    public final void a() {
        byte[] bArr = ua20.a;
        synchronized (this.a) {
            try {
                if (b()) {
                    this.a.c(this);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        dey deyVar = this.d;
        if (deyVar != null && deyVar.b) {
            this.f = true;
        }
        ArrayList arrayList = this.e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((dey) arrayList.get(size)).b) {
                dey deyVar2 = (dey) arrayList.get(size);
                if (mey.i.isLoggable(Level.FINE)) {
                    bti.H(deyVar2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(dey deyVar, long j) {
        deyVar.getClass();
        synchronized (this.a) {
            if (!this.c) {
                if (e(deyVar, j, false)) {
                    this.a.c(this);
                }
                Unit unit = Unit.a;
            } else if (deyVar.b) {
                if (mey.i.isLoggable(Level.FINE)) {
                    bti.H(deyVar, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (mey.i.isLoggable(Level.FINE)) {
                    bti.H(deyVar, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[LOOP:0: B:23:0x0062->B:28:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x007a A[EDGE_INSN: B:40:0x007a->B:30:0x007a BREAK  A[LOOP:0: B:23:0x0062->B:28:0x0076], SYNTHETIC] */
    public final boolean e(dey deyVar, long j, boolean z) {
        Iterator it;
        int size;
        String strConcat;
        deyVar.getClass();
        ley leyVar = deyVar.c;
        if (leyVar != this) {
            if (leyVar != null) {
                k530.f("task is in multiple queues");
                return false;
            }
            deyVar.c = this;
        }
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime + j;
        ArrayList arrayList = this.e;
        int iIndexOf = arrayList.indexOf(deyVar);
        if (iIndexOf == -1) {
            deyVar.d = j2;
            if (mey.i.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(bti.O(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(bti.O(j2 - jNanoTime));
                }
                bti.H(deyVar, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((dey) it.next()).d - jNanoTime > j) {
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, deyVar);
            if (size == 0) {
                return true;
            }
        } else if (deyVar.d > j2) {
            arrayList.remove(iIndexOf);
            deyVar.d = j2;
            if (mey.i.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(bti.O(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(bti.O(j2 - jNanoTime));
                }
                bti.H(deyVar, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((dey) it.next()).d - jNanoTime > j) {
                    break;
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, deyVar);
            if (size == 0) {
                return true;
            }
        } else if (mey.i.isLoggable(Level.FINE)) {
            bti.H(deyVar, this, "already scheduled");
            return false;
        }
        return false;
    }

    public final void f() {
        byte[] bArr = ua20.a;
        synchronized (this.a) {
            try {
                this.c = true;
                if (b()) {
                    this.a.c(this);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
