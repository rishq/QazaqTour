package defpackage;

import ch.qos.logback.classic.Level;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uut extends xqi {
    public final bvt l;
    public final z930 m;
    public final kvt n;
    public final AtomicBoolean o;
    public final AtomicBoolean p;
    public final AtomicBoolean q;
    public final CoroutineContext r;
    public final w930 s;

    public uut(bvt bvtVar, z930 z930Var, String[] strArr, w930 w930Var) {
        CoroutineContext coroutineContext;
        z930Var.getClass();
        this.l = bvtVar;
        this.m = z930Var;
        this.n = new kvt(strArr, this);
        this.o = new AtomicBoolean(true);
        this.p = new AtomicBoolean(false);
        this.q = new AtomicBoolean(false);
        if (bvtVar.r()) {
            coroutineContext = bvtVar.b;
            if (coroutineContext == null) {
                Intrinsics.l("transactionContext");
                throw null;
            }
        } else {
            coroutineContext = h.b;
        }
        this.r = coroutineContext;
        this.s = w930Var;
    }

    @Override // defpackage.xqi
    public final void g() {
        z930 z930Var = this.m;
        z930Var.getClass();
        ((Set) z930Var.d).add(this);
        ln1.f0(this.l.j(), this.r, null, new jvt(this, null, (byte) 1), 2);
    }

    @Override // defpackage.xqi
    public final void h() {
        z930 z930Var = this.m;
        z930Var.getClass();
        ((Set) z930Var.d).remove(this);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bc A[Catch: all -> 0x0039, Exception -> 0x003c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x003c, blocks: (B:12:0x002f, B:44:0x00bc), top: B:61:0x002f, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9 A[LOOP:0: B:42:0x00b6->B:47:0x00c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d6 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #2 {all -> 0x0039, blocks: (B:12:0x002f, B:42:0x00b6, B:44:0x00bc, B:51:0x00d6, B:48:0x00cc, B:49:0x00d3), top: B:61:0x002f, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00b4 -> B:42:0x00b6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00e1 -> B:56:0x00e2). Please report as a decompilation issue!!! */
    public final Object l(yk6 yk6Var) {
        lvt lvtVar;
        boolean z;
        Object obj;
        Object objCall;
        if (yk6Var instanceof lvt) {
            lvtVar = (lvt) yk6Var;
            int i = lvtVar.k;
            if ((i & Level.ALL_INT) != 0) {
                lvtVar.k = i - Level.ALL_INT;
            } else {
                lvtVar = new lvt(this, yk6Var);
            }
        } else {
            lvtVar = new lvt(this, yk6Var);
        }
        Object obj2 = lvtVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lvtVar.k;
        AtomicBoolean atomicBoolean = this.o;
        Continuation continuation = null;
        AtomicBoolean atomicBoolean2 = this.p;
        byte b = 0;
        if (i2 == 0) {
            hzg.W(obj2);
            if (this.q.compareAndSet(false, true)) {
                xzg xzgVarK = this.l.k();
                kvt kvtVar = this.n;
                kvtVar.getClass();
                vv20 vv20Var = new vv20(xzgVarK, kvtVar);
                LinkedHashMap linkedHashMap = xzgVarK.c;
                ps00 ps00Var = xzgVarK.b;
                Pair pairA = ps00Var.A(vv20Var.a);
                String[] strArr = (String[]) pairA.b;
                int[] iArr = (int[]) pairA.c;
                qzn qznVar = new qzn(vv20Var, iArr, strArr);
                ReentrantLock reentrantLock = xzgVarK.d;
                reentrantLock.lock();
                try {
                    qzn qznVar2 = linkedHashMap.containsKey(vv20Var) ? (qzn) sjk.c(vv20Var, linkedHashMap) : (qzn) linkedHashMap.put(vv20Var, qznVar);
                    reentrantLock.unlock();
                    if (qznVar2 == null && ps00Var.i(iArr)) {
                        qri.U(new wzg(xzgVarK, continuation, b));
                    }
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            if (atomicBoolean2.compareAndSet(false, true)) {
                obj = null;
                z = false;
                while (atomicBoolean.compareAndSet(true, false)) {
                    lvtVar.h = true;
                    lvtVar.k = 1;
                    objCall = this.s.call();
                    if (objCall == vo6Var) {
                        return vo6Var;
                    }
                    obj = objCall;
                    z = true;
                }
                if (z) {
                    i(obj);
                }
                atomicBoolean2.set(false);
            } else {
                z = false;
            }
            if (z) {
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z2 = lvtVar.h;
        try {
            try {
                hzg.W(obj2);
                obj = obj2;
                z = z2;
                while (atomicBoolean.compareAndSet(true, false)) {
                    lvtVar.h = true;
                    lvtVar.k = 1;
                    objCall = this.s.call();
                    if (objCall == vo6Var) {
                        return vo6Var;
                    }
                    obj = objCall;
                    z = true;
                }
                if (z) {
                    i(obj);
                }
                atomicBoolean2.set(false);
                if (z || !atomicBoolean.get()) {
                    return Unit.a;
                }
                if (atomicBoolean2.compareAndSet(false, true)) {
                    obj = null;
                    z = false;
                    while (atomicBoolean.compareAndSet(true, false)) {
                        lvtVar.h = true;
                        lvtVar.k = 1;
                        objCall = this.s.call();
                        if (objCall == vo6Var) {
                            return vo6Var;
                        }
                        obj = objCall;
                        z = true;
                    }
                    if (z) {
                        i(obj);
                    }
                    atomicBoolean2.set(false);
                } else {
                    z = false;
                }
                if (z) {
                }
                return Unit.a;
            } catch (Exception e) {
                throw new RuntimeException("Exception while computing database live data.", e);
            }
        } catch (Throwable th2) {
            atomicBoolean2.set(false);
            throw th2;
        }
    }
}
