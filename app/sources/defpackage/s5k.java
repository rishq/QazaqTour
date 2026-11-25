package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s5k {
    public final Object a = new Object();
    public final ArrayList b = new ArrayList();

    public final void a(hvp hvpVar, long j) {
        if (j == 0) {
            return;
        }
        int i = 0;
        while (true) {
            if (this.b.contains(Long.valueOf(j))) {
                hvpVar.e("Waiting for creation available -  " + j);
                i++;
                if (i > 100) {
                    r01.d(s39.z("MapModificationLock_Stalled"), null);
                    i = 0;
                }
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                }
            } else {
                synchronized (this.a) {
                    if (!this.b.contains(Long.valueOf(j))) {
                        hvpVar.e("Lock obtained  " + j);
                        this.b.add(Long.valueOf(j));
                        return;
                    }
                    hvpVar.e("Lock obtained but map creation already in process " + j);
                    Unit unit = Unit.a;
                }
            }
        }
    }

    public final void b(hvp hvpVar, ArrayList arrayList) {
        boolean z;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Number) obj).longValue() > 0) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        int i = 0;
        loop1: while (true) {
            synchronized (this.a) {
                ArrayList arrayList3 = this.b;
                if (arrayList3.isEmpty()) {
                    z = false;
                    break;
                }
                Iterator it = arrayList3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (arrayList2.contains(Long.valueOf(((Number) it.next()).longValue()))) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            }
            int i2 = i;
            while (z) {
                hvpVar.e("Waiting for creation available - [" + CollectionsKt.b0(arrayList2, ", ", null, null, null, 62) + "]");
                i2++;
                if (i2 > 100) {
                    r01.d(s39.z("MapModificationLock_Stalled"), null);
                    i2 = 0;
                }
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                }
                synchronized (this.a) {
                    ArrayList arrayList4 = this.b;
                    if (arrayList4.isEmpty()) {
                        z = false;
                        break;
                    }
                    Iterator it2 = arrayList4.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (arrayList2.contains(Long.valueOf(((Number) it2.next()).longValue()))) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                            break;
                        }
                    }
                }
            }
            synchronized (this.a) {
                try {
                    ArrayList arrayList5 = this.b;
                    if (arrayList5.isEmpty()) {
                        break;
                    }
                    Iterator it3 = arrayList5.iterator();
                    do {
                        if (!it3.hasNext()) {
                            break loop1;
                        }
                    } while (!arrayList2.contains(Long.valueOf(((Number) it3.next()).longValue())));
                    ArrayList arrayList6 = this.b;
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj2 : arrayList6) {
                        if (arrayList2.contains(Long.valueOf(((Number) obj2).longValue()))) {
                            arrayList7.add(obj2);
                        }
                    }
                    hvpVar.e("Lock obtained but map creation already in process [" + CollectionsKt.b0(arrayList7, ", ", null, null, null, 62) + "]");
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            i = i2;
        }
        hvpVar.e("Lock obtained [" + CollectionsKt.b0(arrayList2, ", ", null, null, null, 62) + "]");
        this.b.addAll(arrayList2);
    }

    public final void c(hvp hvpVar, long j) {
        hvpVar.getClass();
        if (j == 0) {
            return;
        }
        synchronized (this.a) {
            try {
                if (!this.b.remove(Long.valueOf(j))) {
                    y.c("MapModificationLockProvider", "releaseModificationLock called for map " + j + " but map was not locked", true);
                }
                hvpVar.e("Lock released " + j);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(hvp hvpVar, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Number) obj).longValue() > 0) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        synchronized (this.a) {
            try {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    long jLongValue = ((Number) it.next()).longValue();
                    if (!this.b.remove(Long.valueOf(jLongValue))) {
                        y.c("MapModificationLockProvider", "releaseModificationLock called for map " + jLongValue + " but map was not locked", true);
                    }
                    hvpVar.e("Lock released " + jLongValue);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
