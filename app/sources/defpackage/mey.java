package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mey {
    public static final mey h = new mey(new c6j(new oa20(u.p(new StringBuilder(), ua20.h, " TaskRunner"), true)));
    public static final Logger i;
    public final c6j a;
    public boolean c;
    public long d;
    public int b = 10000;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final v31 g = new v31(this, 8);

    static {
        Logger logger = Logger.getLogger(mey.class.getName());
        logger.getClass();
        i = logger;
    }

    public mey(c6j c6jVar) {
        this.a = c6jVar;
    }

    public final void a(dey deyVar, long j) {
        byte[] bArr = ua20.a;
        ley leyVar = deyVar.c;
        leyVar.getClass();
        if (leyVar.d != deyVar) {
            k530.f("Check failed.");
            return;
        }
        boolean z = leyVar.f;
        leyVar.f = false;
        leyVar.d = null;
        this.e.remove(leyVar);
        if (j != -1 && !z && !leyVar.c) {
            leyVar.e(deyVar, j, true);
        }
        if (leyVar.e.isEmpty()) {
            return;
        }
        this.f.add(leyVar);
    }

    public final dey b() {
        boolean z;
        byte[] bArr = ua20.a;
        while (true) {
            ArrayList arrayList = this.f;
            if (arrayList.isEmpty()) {
                break;
            }
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            dey deyVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                dey deyVar2 = (dey) ((ley) it.next()).e.get(0);
                long jMax = Math.max(0L, deyVar2.d - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (deyVar != null) {
                        z = true;
                        break;
                    }
                    deyVar = deyVar2;
                }
            }
            ArrayList arrayList2 = this.e;
            if (deyVar != null) {
                byte[] bArr2 = ua20.a;
                deyVar.d = -1L;
                ley leyVar = deyVar.c;
                leyVar.getClass();
                leyVar.e.remove(deyVar);
                arrayList.remove(leyVar);
                leyVar.d = deyVar;
                arrayList2.add(leyVar);
                if (z || (!this.c && !arrayList.isEmpty())) {
                    ((ThreadPoolExecutor) this.a.c).execute(this.g);
                }
                return deyVar;
            }
            if (this.c) {
                if (jMin >= this.d - jNanoTime) {
                    break;
                }
                notify();
                break;
            }
            this.c = true;
            this.d = jNanoTime + jMin;
            try {
                try {
                    long j = jMin / 1000000;
                    long j2 = jMin - (1000000 * j);
                    if (j > 0 || jMin > 0) {
                        wait(j, (int) j2);
                    }
                } catch (InterruptedException unused) {
                    for (int size = arrayList2.size() - 1; -1 < size; size--) {
                        ((ley) arrayList2.get(size)).b();
                    }
                    for (int size2 = arrayList.size() - 1; -1 < size2; size2--) {
                        ley leyVar2 = (ley) arrayList.get(size2);
                        leyVar2.b();
                        if (leyVar2.e.isEmpty()) {
                            arrayList.remove(size2);
                        }
                    }
                }
                this.c = false;
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
        return null;
    }

    public final void c(ley leyVar) {
        leyVar.getClass();
        byte[] bArr = ua20.a;
        if (leyVar.d == null) {
            boolean zIsEmpty = leyVar.e.isEmpty();
            ArrayList arrayList = this.f;
            if (zIsEmpty) {
                arrayList.remove(leyVar);
            } else if (!arrayList.contains(leyVar)) {
                arrayList.add(leyVar);
            }
        }
        if (this.c) {
            notify();
        } else {
            ((ThreadPoolExecutor) this.a.c).execute(this.g);
        }
    }

    public final ley d() {
        int i2;
        synchronized (this) {
            i2 = this.b;
            this.b = i2 + 1;
        }
        return new ley(this, fbu.f(i2, "Q"));
    }

    public final void e(dey deyVar) {
        byte[] bArr = ua20.a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(deyVar.a);
        try {
            long jA = deyVar.a();
            synchronized (this) {
                a(deyVar, jA);
                Unit unit = Unit.a;
            }
        } finally {
            synchronized (this) {
                a(deyVar, -1L);
                Unit unit2 = Unit.a;
                threadCurrentThread.setName(name);
            }
        }
    }
}
