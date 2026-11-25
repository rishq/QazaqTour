package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DispatchException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wdv implements m64, hq20 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(wdv.class, Object.class, "state$volatile");
    public static final /* synthetic */ long h = rp.a.objectFieldOffset(wdv.class.getDeclaredField("state$volatile"));
    public final CoroutineContext b;
    public Object d;
    private volatile /* synthetic */ Object state$volatile = p45.d;
    public ArrayList c = new ArrayList(2);
    public int e = -1;
    public Object f = p45.g;

    public wdv(CoroutineContext coroutineContext) {
        this.b = coroutineContext;
    }

    public static Object d(wdv wdvVar, lwx lwxVar) {
        return rp.a.getObjectVolatile(wdvVar, h) instanceof udv ? wdvVar.c(lwxVar) : wdvVar.e(lwxVar);
    }

    @Override // defpackage.m64
    public final void a(Throwable th) {
        Object objectVolatile;
        do {
            objectVolatile = rp.a.getObjectVolatile(this, h);
            if (objectVolatile == p45.e) {
                return;
            }
        } while (!jwo.v(this, objectVolatile));
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((udv) it.next()).a();
        }
        this.f = p45.g;
        this.c = null;
    }

    @Override // defpackage.hq20
    public final void b(nbv nbvVar, int i) {
        this.d = nbvVar;
        this.e = i;
    }

    public final Object c(yk6 yk6Var) {
        Unsafe unsafe = rp.a;
        long j = h;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        objectVolatile.getClass();
        udv udvVar = (udv) objectVolatile;
        Object obj = udvVar.d;
        Object obj2 = this.f;
        ArrayList<udv> arrayList = this.c;
        if (arrayList != null) {
            for (udv udvVar2 : arrayList) {
                if (udvVar2 != udvVar) {
                    udvVar2.a();
                }
            }
            rp.a.putObjectVolatile(this, j, p45.e);
            this.f = p45.g;
            this.c = null;
        }
        Object objInvoke = udvVar.c.invoke(udvVar.a, obj, obj2);
        b4e b4eVar = udvVar.e;
        return obj == p45.h ? ((Function1) b4eVar).invoke(yk6Var) : ((Function2) b4eVar).invoke(objInvoke, yk6Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(yk6 yk6Var) throws DispatchException {
        vdv vdvVar;
        d74 d74Var;
        Unsafe unsafe;
        if (yk6Var instanceof vdv) {
            vdvVar = (vdv) yk6Var;
            int i = vdvVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vdvVar.j = i - Level.ALL_INT;
            } else {
                vdvVar = new vdv(this, yk6Var);
            }
        } else {
            vdvVar = new vdv(this, yk6Var);
        }
        vdv vdvVar2 = vdvVar;
        Object obj = vdvVar2.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = vdvVar2.j;
        if (i2 == 0) {
            hzg.W(obj);
            vdvVar2.j = 1;
            d74 d74Var2 = new d74(1, ozg.b(vdvVar2));
            d74Var2.q();
            loop0: while (true) {
                Unsafe unsafe2 = rp.a;
                long j = h;
                Object objectVolatile = unsafe2.getObjectVolatile(this, j);
                d74 d74Var3 = d74Var2;
                pq8 pq8Var = p45.d;
                if (objectVolatile == pq8Var) {
                    d74 d74Var4 = d74Var3;
                    while (true) {
                        Unsafe unsafe3 = rp.a;
                        d74Var = d74Var4;
                        if (unsafe3.compareAndSwapObject(this, h, objectVolatile, d74Var4)) {
                            d74Var.t(this);
                            break loop0;
                        }
                        if (unsafe3.getObjectVolatile(this, j) != objectVolatile) {
                            break;
                        }
                        d74Var4 = d74Var;
                    }
                    d74Var2 = d74Var;
                } else {
                    d74Var = d74Var3;
                    if (!(objectVolatile instanceof List)) {
                        if (!(objectVolatile instanceof udv)) {
                            lr6.i(objectVolatile, "unexpected state: ");
                            return null;
                        }
                        Unit unit = Unit.a;
                        udv udvVar = (udv) objectVolatile;
                        Object obj3 = this.f;
                        y3e y3eVar = udvVar.f;
                        d74Var.v(unit, y3eVar != null ? (y3e) y3eVar.invoke(this, udvVar.d, obj3) : null);
                        break;
                    }
                    do {
                        unsafe = rp.a;
                        if (unsafe.compareAndSwapObject(this, h, objectVolatile, pq8Var)) {
                            Iterator it = ((Iterable) objectVolatile).iterator();
                            while (it.hasNext()) {
                                udv udvVarF = f(it.next());
                                udvVarF.getClass();
                                udvVarF.g = null;
                                udvVarF.h = -1;
                                h(udvVarF, true);
                            }
                            break;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    d74Var2 = d74Var;
                }
            }
            Object objO = d74Var.o();
            if (objO != vo6.COROUTINE_SUSPENDED) {
                objO = Unit.a;
            }
            if (objO != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        vdvVar2.j = 2;
        Object objC = c(vdvVar2);
        return objC == obj2 ? obj2 : objC;
    }

    public final udv f(Object obj) {
        Object next;
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((udv) next).a != obj);
        udv udvVar = (udv) next;
        if (udvVar != null) {
            return udvVar;
        }
        ea20.h("Clause with object ", obj, " is not found");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(m930 m930Var, Function2 function2) {
        h(new udv(this, (sm3) m930Var.b, (y3e) m930Var.c, (y3e) m930Var.d, null, (lwx) function2, (y3e) m930Var.e), false);
    }

    public final void h(udv udvVar, boolean z) {
        Object obj = udvVar.a;
        Unsafe unsafe = rp.a;
        long j = h;
        if (unsafe.getObjectVolatile(this, j) instanceof udv) {
            return;
        }
        if (!z) {
            ArrayList arrayList = this.c;
            arrayList.getClass();
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((udv) it.next()).a == obj) {
                        k530.d(rr4.j(obj, "Cannot use select clauses on the same object: "));
                        return;
                    }
                }
            }
        }
        udvVar.b.invoke(obj, this, udvVar.d);
        if (this.f != p45.g) {
            rp.a.putObjectVolatile(this, j, udvVar);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.c;
            arrayList2.getClass();
            arrayList2.add(udvVar);
        }
        udvVar.g = this.d;
        udvVar.h = this.e;
        this.d = null;
        this.e = -1;
    }

    public final int i(Object obj, Object obj2) {
        wdv wdvVar;
        Unsafe unsafe;
        Unsafe unsafe2;
        while (true) {
            Unsafe unsafe3 = rp.a;
            long j = h;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (objectVolatile instanceof c74) {
                udv udvVarF = this.f(obj);
                if (udvVarF != null) {
                    y3e y3eVar = udvVarF.f;
                    y3e y3eVar2 = y3eVar != null ? (y3e) y3eVar.invoke(this, udvVarF.d, obj2) : null;
                    while (true) {
                        Unsafe unsafe4 = rp.a;
                        wdvVar = this;
                        if (unsafe4.compareAndSwapObject(wdvVar, h, objectVolatile, udvVarF)) {
                            c74 c74Var = (c74) objectVolatile;
                            wdvVar.f = obj2;
                            pq8 pq8VarR = c74Var.r(Unit.a, y3eVar2);
                            if (pq8VarR == null) {
                                wdvVar.f = p45.g;
                                return 2;
                            }
                            c74Var.x(pq8VarR);
                            return 0;
                        }
                        if (unsafe4.getObjectVolatile(wdvVar, j) != objectVolatile) {
                            break;
                        }
                        this = wdvVar;
                    }
                } else {
                    continue;
                }
            } else {
                wdvVar = this;
                if (Intrinsics.f(objectVolatile, p45.e) || (objectVolatile instanceof udv)) {
                    return 3;
                }
                if (Intrinsics.f(objectVolatile, p45.f)) {
                    return 2;
                }
                if (Intrinsics.f(objectVolatile, p45.d)) {
                    List listC = a.c(obj);
                    do {
                        unsafe2 = rp.a;
                        if (unsafe2.compareAndSwapObject(wdvVar, h, objectVolatile, listC)) {
                            return 1;
                        }
                    } while (unsafe2.getObjectVolatile(wdvVar, j) == objectVolatile);
                } else {
                    if (!(objectVolatile instanceof List)) {
                        lr6.i(objectVolatile, "Unexpected state: ");
                        return 0;
                    }
                    ArrayList arrayListT0 = CollectionsKt.t0((Collection) objectVolatile, obj);
                    do {
                        unsafe = rp.a;
                        if (unsafe.compareAndSwapObject(wdvVar, h, objectVolatile, arrayListT0)) {
                            return 1;
                        }
                    } while (unsafe.getObjectVolatile(wdvVar, j) == objectVolatile);
                }
            }
            this = wdvVar;
        }
    }
}
