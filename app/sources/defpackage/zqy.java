package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zqy implements rsv {
    public final cr4 b;
    public final Thread c;
    public final int d;
    public final int e;
    public final int f;
    public final AtomicReference g;
    public final AtomicReference h;

    public zqy(cr4 cr4Var, Thread thread, int i, int i2, int i3) {
        thread.getClass();
        this.b = cr4Var;
        this.c = thread;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = new AtomicReference(new CopyOnWriteArrayList());
        this.h = new AtomicReference(null);
    }

    public static ArrayList c(e7 e7Var) {
        List<sry> listM0 = CollectionsKt.M0((CopyOnWriteArrayList) e7Var.e);
        ArrayList arrayList = new ArrayList(jz4.q(10, listM0));
        rry rryVar = null;
        for (sry sryVar : listM0) {
            rry rryVar2 = sryVar.a;
            arrayList.add(new wqy(sryVar.b, Intrinsics.f(rryVar, rryVar2) ? null : rryVar2, Long.valueOf(sryVar.c), Integer.valueOf(rryVar2 == null ? 1 : 0)));
            rryVar = rryVar2;
        }
        return arrayList;
    }

    @Override // defpackage.rsv
    public final void a() {
        AtomicReference atomicReference = this.g;
        Object obj = atomicReference.get();
        obj.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            if (((sqy) obj2).c == null) {
                arrayList.add(obj2);
            }
        }
        atomicReference.set(new CopyOnWriteArrayList(arrayList));
    }

    public final ArrayList b() {
        Object obj = this.g.get();
        obj.getClass();
        ArrayList arrayList = new ArrayList((Collection) obj);
        AtomicReference atomicReference = this.h;
        xqy xqyVar = (xqy) atomicReference.get();
        if (xqyVar != null && atomicReference.get() == xqyVar) {
            arrayList.add(new sqy(xqyVar.b, Long.valueOf(this.b.d()), (Long) null, c(xqyVar.a), 20));
        }
        return arrayList;
    }

    public final void d(rqy rqyVar, long j) {
        Object next;
        rqyVar.getClass();
        int i = yqy.a[rqyVar.ordinal()];
        AtomicReference atomicReference = this.h;
        if (i == 1) {
            Thread thread = this.c;
            thread.getClass();
            e7 e7Var = new e7();
            e7Var.c = this.b;
            e7Var.d = thread;
            e7Var.a = this.e;
            e7Var.b = this.f;
            e7Var.e = new CopyOnWriteArrayList();
            atomicReference.set(new xqy(e7Var, j));
            return;
        }
        rry rryVarI = null;
        if (i == 2) {
            xqy xqyVar = (xqy) atomicReference.get();
            if (xqyVar != null) {
                e7 e7Var2 = xqyVar.a;
                cr4 cr4Var = (cr4) e7Var2.c;
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) e7Var2.e;
                if (copyOnWriteArrayList.size() < 1000) {
                    long jD = cr4Var.d();
                    if (copyOnWriteArrayList.size() < e7Var2.a) {
                        Thread thread2 = (Thread) e7Var2.d;
                        StackTraceElement[] stackTrace = thread2.getStackTrace();
                        stackTrace.getClass();
                        rryVarI = y7.i(thread2, stackTrace, e7Var2.b);
                    }
                    copyOnWriteArrayList.add(new sry(rryVarI, jD, jD - cr4Var.d()));
                    return;
                }
                return;
            }
            return;
        }
        if (i != 3) {
            k530.a();
            return;
        }
        xqy xqyVar2 = (xqy) atomicReference.get();
        if (xqyVar2 != null) {
            CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) this.g.get();
            if (copyOnWriteArrayList2.size() < 100) {
                copyOnWriteArrayList2.add(new sqy(xqyVar2.b, (Long) null, Long.valueOf(j), c(xqyVar2.a), 18));
                while (true) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : copyOnWriteArrayList2) {
                        Integer num = ((sqy) obj).e;
                        if (num == null || num.intValue() != 1) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.size() <= this.d) {
                        break;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : copyOnWriteArrayList2) {
                        Integer num2 = ((sqy) obj2).e;
                        if (num2 == null || num2.intValue() != 1) {
                            arrayList2.add(obj2);
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        if (it.hasNext()) {
                            sqy sqyVar = (sqy) next;
                            Long l = sqyVar.c;
                            if (l == null) {
                                l = sqyVar.b;
                            }
                            long jLongValue = l == null ? -1L : l.longValue() - sqyVar.a;
                            do {
                                Object next2 = it.next();
                                sqy sqyVar2 = (sqy) next2;
                                Long l2 = sqyVar2.c;
                                if (l2 == null) {
                                    l2 = sqyVar2.b;
                                }
                                long jLongValue2 = l2 == null ? -1L : l2.longValue() - sqyVar2.a;
                                if (jLongValue > jLongValue2) {
                                    next = next2;
                                    jLongValue = jLongValue2;
                                }
                            } while (it.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    sqy sqyVar3 = (sqy) next;
                    if (sqyVar3 == null) {
                        break;
                    } else {
                        copyOnWriteArrayList2.set(copyOnWriteArrayList2.indexOf(sqyVar3), new sqy(sqyVar3.a, sqyVar3.b, sqyVar3.c, (List) null, (Integer) 1));
                    }
                }
            }
            atomicReference.set(null);
        }
    }
}
