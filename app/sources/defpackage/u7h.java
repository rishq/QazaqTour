package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.TimeoutCancellationException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class u7h implements m7h, w3p {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(u7h.class, Object.class, "_state$volatile");
    public static final /* synthetic */ long c;
    public static final /* synthetic */ long d;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = rp.a;
        d = unsafe.objectFieldOffset(u7h.class.getDeclaredField("_state$volatile"));
        c = unsafe.objectFieldOffset(u7h.class.getDeclaredField("_parentHandle$volatile"));
    }

    public u7h(boolean z) {
        this._state$volatile = z ? al6.r : al6.q;
    }

    public static tk4 V(gcj gcjVar) {
        while (gcjVar.h()) {
            gcjVar = gcjVar.g();
        }
        while (true) {
            gcjVar = gcjVar.f();
            if (!gcjVar.h()) {
                if (gcjVar instanceof tk4) {
                    return (tk4) gcjVar;
                }
                if (gcjVar instanceof z4n) {
                    return null;
                }
            }
        }
    }

    public static String c0(Object obj) {
        if (!(obj instanceof s7h)) {
            if (obj instanceof cig) {
                return ((cig) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof gf5 ? "Cancelled" : "Completed";
        }
        s7h s7hVar = (s7h) obj;
        if (s7hVar.c()) {
            return "Cancelling";
        }
        return s7hVar.d() ? "Completing" : "Active";
    }

    public final boolean A(Throwable th) {
        if (R()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        sk4 sk4Var = (sk4) rp.a.getObjectVolatile(this, c);
        if (sk4Var == null || sk4Var == f5n.b) {
            return z;
        }
        return sk4Var.a(th) || z;
    }

    public String B() {
        return "Job was cancelled";
    }

    public boolean C(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return t(th) && J();
    }

    public final void D(cig cigVar, Object obj) {
        Unsafe unsafe = rp.a;
        long j = c;
        sk4 sk4Var = (sk4) unsafe.getObjectVolatile(this, j);
        if (sk4Var != null) {
            sk4Var.dispose();
            unsafe.putObjectVolatile(this, j, f5n.b);
        }
        CompletionHandlerException completionHandlerException = null;
        gf5 gf5Var = obj instanceof gf5 ? (gf5) obj : null;
        Throwable th = gf5Var != null ? gf5Var.a : null;
        if (cigVar instanceof p7h) {
            try {
                ((p7h) cigVar).k(th);
                return;
            } catch (Throwable th2) {
                O(new CompletionHandlerException("Exception in completion handler " + cigVar + " for " + this, th2));
                return;
            }
        }
        z4n list = cigVar.getList();
        if (list != null) {
            list.b(new dfi(1), 1);
            Object objE = list.e();
            objE.getClass();
            for (gcj gcjVarF = (gcj) objE; !gcjVarF.equals(list); gcjVarF = gcjVarF.f()) {
                if (gcjVarF instanceof p7h) {
                    try {
                        ((p7h) gcjVarF).k(th);
                    } catch (Throwable th3) {
                        if (completionHandlerException != null) {
                            lza.a(completionHandlerException, th3);
                        } else {
                            completionHandlerException = new CompletionHandlerException("Exception in completion handler " + gcjVarF + " for " + this, th3);
                            Unit unit = Unit.a;
                        }
                    }
                }
            }
            if (completionHandlerException != null) {
                O(completionHandlerException);
            }
        }
    }

    public final Throwable E(Object obj) {
        Throwable thB;
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(B(), null, this) : th;
        }
        obj.getClass();
        u7h u7hVar = (u7h) ((w3p) obj);
        Object objM = u7hVar.M();
        if (objM instanceof s7h) {
            thB = ((s7h) objM).b();
        } else if (objM instanceof gf5) {
            thB = ((gf5) objM).a;
        } else {
            if (objM instanceof cig) {
                lr6.i(objM, "Cannot be cancelling child in this state: ");
                return null;
            }
            thB = null;
        }
        CancellationException cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
        return cancellationException == null ? new JobCancellationException("Parent job is ".concat(c0(objM)), thB, u7hVar) : cancellationException;
    }

    public final Object F(s7h s7hVar, Object obj) throws Throwable {
        Throwable th;
        u7h u7hVar;
        s7h s7hVar2;
        gf5 gf5Var = obj instanceof gf5 ? (gf5) obj : null;
        Throwable th2 = gf5Var != null ? gf5Var.a : null;
        synchronized (s7hVar) {
            try {
                boolean zC = s7hVar.c();
                ArrayList<Throwable> arrayListE = s7hVar.e(th2);
                Throwable thI = I(s7hVar, arrayListE);
                if (thI != null) {
                    try {
                        if (arrayListE.size() > 1) {
                            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListE.size()));
                            for (Throwable th3 : arrayListE) {
                                if (th3 != thI && th3 != thI && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                                    lza.a(thI, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                }
                if (thI != null && thI != th2) {
                    obj = new gf5(thI, false);
                }
                if (thI != null && (A(thI) || N(thI))) {
                    obj.getClass();
                    rp.a.compareAndSwapInt((gf5) obj, gf5.b, 0, 1);
                }
                if (!zC) {
                    X(thI);
                }
                Y(obj);
                Object digVar = obj instanceof cig ? new dig((cig) obj) : obj;
                while (true) {
                    Unsafe unsafe = rp.a;
                    long j = d;
                    u7hVar = this;
                    s7hVar2 = s7hVar;
                    if (unsafe.compareAndSwapObject(u7hVar, j, s7hVar2, digVar) || unsafe.getObjectVolatile(u7hVar, j) != s7hVar2) {
                        break;
                    }
                    this = u7hVar;
                    s7hVar = s7hVar2;
                }
                u7hVar.D(s7hVar2, obj);
                return obj;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public final Object G() throws Throwable {
        Object objM = M();
        if (objM instanceof cig) {
            k530.f("This job has not completed yet");
            return null;
        }
        if (objM instanceof gf5) {
            throw ((gf5) objM).a;
        }
        return al6.Y0(objM);
    }

    public final Throwable H() {
        Object objM = M();
        if (objM instanceof s7h) {
            Throwable thB = ((s7h) objM).b();
            if (thB != null) {
                return thB;
            }
            lr6.i(this, "Job is still new or active: ");
            return null;
        }
        if (objM instanceof cig) {
            lr6.i(this, "Job is still new or active: ");
            return null;
        }
        if (objM instanceof gf5) {
            return ((gf5) objM).a;
        }
        return null;
    }

    public final Throwable I(s7h s7hVar, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (s7hVar.c()) {
                return new JobCancellationException(B(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean J() {
        return true;
    }

    public boolean K() {
        return this instanceof ge5;
    }

    public final z4n L(cig cigVar) {
        z4n list = cigVar.getList();
        if (list != null) {
            return list;
        }
        if (cigVar instanceof m9a) {
            return new z4n();
        }
        if (cigVar instanceof p7h) {
            a0((p7h) cigVar);
            return null;
        }
        lr6.i(cigVar, "State should have list: ");
        return null;
    }

    public final Object M() {
        return rp.a.getObjectVolatile(this, d);
    }

    public boolean N(Throwable th) {
        return false;
    }

    public final void P(m7h m7hVar) {
        long j = c;
        f5n f5nVar = f5n.b;
        if (m7hVar == null) {
            rp.a.putObjectVolatile(this, j, f5nVar);
            return;
        }
        m7hVar.start();
        sk4 sk4VarY = m7hVar.y(this);
        Unsafe unsafe = rp.a;
        unsafe.putObjectVolatile(this, j, sk4VarY);
        if (isCompleted()) {
            sk4VarY.dispose();
            unsafe.putObjectVolatile(this, j, f5nVar);
        }
    }

    public final ij9 Q(boolean z, p7h p7hVar) {
        boolean zB;
        p7hVar.g = this;
        while (true) {
            Object objM = M();
            if (!(objM instanceof m9a)) {
                boolean z2 = objM instanceof cig;
                f5n f5nVar = f5n.b;
                if (z2) {
                    cig cigVar = (cig) objM;
                    z4n list = cigVar.getList();
                    if (list == null) {
                        a0((p7h) objM);
                    } else {
                        if (p7hVar.j()) {
                            s7h s7hVar = cigVar instanceof s7h ? (s7h) cigVar : null;
                            Throwable thB = s7hVar != null ? s7hVar.b() : null;
                            if (thB == null) {
                                zB = list.b(p7hVar, 5);
                            } else if (z) {
                                p7hVar.k(thB);
                                return f5nVar;
                            }
                        } else {
                            zB = list.b(p7hVar, 1);
                        }
                        if (zB) {
                            break;
                        }
                    }
                } else if (z) {
                    Object objM2 = M();
                    gf5 gf5Var = objM2 instanceof gf5 ? (gf5) objM2 : null;
                    p7hVar.k(gf5Var != null ? gf5Var.a : null);
                }
                return f5nVar;
            }
            m9a m9aVar = (m9a) objM;
            boolean z3 = m9aVar.b;
            if (!z3) {
                z4n z4nVar = new z4n();
                cig ohgVar = z4nVar;
                if (!z3) {
                    ohgVar = new ohg(z4nVar);
                }
                phd.i(this, m9aVar, ohgVar);
            } else if (phd.p(this, m9aVar, p7hVar)) {
                break;
            }
        }
        return p7hVar;
    }

    public boolean R() {
        return this instanceof af3;
    }

    public final boolean S(Object obj) {
        Object objD0;
        do {
            objD0 = d0(M(), obj);
            if (objD0 == al6.l) {
                return false;
            }
            if (objD0 == al6.m) {
                return true;
            }
        } while (objD0 == al6.n);
        o(objD0);
        return true;
    }

    public final Object T(Object obj) {
        Object objD0;
        do {
            objD0 = d0(M(), obj);
            if (objD0 == al6.l) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                gf5 gf5Var = obj instanceof gf5 ? (gf5) obj : null;
                throw new IllegalStateException(str, gf5Var != null ? gf5Var.a : null);
            }
        } while (objD0 == al6.n);
        return objD0;
    }

    public String U() {
        return getClass().getSimpleName();
    }

    public final void W(z4n z4nVar, Throwable th) {
        X(th);
        z4nVar.b(new dfi(4), 4);
        Object objE = z4nVar.e();
        objE.getClass();
        CompletionHandlerException completionHandlerException = null;
        for (gcj gcjVarF = (gcj) objE; !gcjVarF.equals(z4nVar); gcjVarF = gcjVarF.f()) {
            if ((gcjVarF instanceof p7h) && ((p7h) gcjVarF).j()) {
                try {
                    ((p7h) gcjVarF).k(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        lza.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + gcjVarF + " for " + this, th2);
                        Unit unit = Unit.a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            O(completionHandlerException);
        }
        A(th);
    }

    @Override // defpackage.m7h
    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(B(), null, this);
        }
        u(cancellationException);
    }

    public final void a0(p7h p7hVar) {
        p7h p7hVar2;
        u7h u7hVar;
        z4n z4nVar = new z4n();
        Unsafe unsafe = rp.a;
        unsafe.putObjectVolatile(z4nVar, gcj.e, p7hVar);
        long j = gcj.d;
        unsafe.putObjectVolatile(z4nVar, j, p7hVar);
        loop0: while (true) {
            if (p7hVar.e() != p7hVar) {
                p7hVar2 = p7hVar;
                break;
            }
            while (true) {
                Unsafe unsafe2 = rp.a;
                p7hVar2 = p7hVar;
                if (unsafe2.compareAndSwapObject(p7hVar2, gcj.d, p7hVar, z4nVar)) {
                    z4nVar.d(p7hVar2);
                    break loop0;
                }
                u7hVar = this;
                p7hVar = p7hVar2;
                if (unsafe2.getObjectVolatile(p7hVar2, j) != p7hVar2) {
                    break;
                } else {
                    this = u7hVar;
                }
            }
            this = u7hVar;
        }
        gcj gcjVarF = p7hVar2.f();
        while (true) {
            Unsafe unsafe3 = rp.a;
            long j2 = d;
            u7h u7hVar2 = this;
            if (unsafe3.compareAndSwapObject(u7hVar2, j2, p7hVar2, gcjVarF) || unsafe3.getObjectVolatile(u7hVar2, j2) != p7hVar2) {
                return;
            } else {
                this = u7hVar2;
            }
        }
    }

    public Object b() {
        return G();
    }

    public final int b0(Object obj) {
        Unsafe unsafe;
        Unsafe unsafe2;
        boolean z = obj instanceof m9a;
        long j = d;
        if (z) {
            if (((m9a) obj).b) {
                return 0;
            }
            m9a m9aVar = al6.r;
            do {
                unsafe2 = rp.a;
                if (unsafe2.compareAndSwapObject(this, d, obj, m9aVar)) {
                    Z();
                    return 1;
                }
            } while (unsafe2.getObjectVolatile(this, j) == obj);
            return -1;
        }
        if (!(obj instanceof ohg)) {
            return 0;
        }
        z4n z4nVar = ((ohg) obj).b;
        do {
            unsafe = rp.a;
            if (unsafe.compareAndSwapObject(this, d, obj, z4nVar)) {
                Z();
                return 1;
            }
        } while (unsafe.getObjectVolatile(this, j) == obj);
        return -1;
    }

    @Override // defpackage.m7h
    public final Sequence c() {
        return new rz4(new t7h(this, null), (byte) 1);
    }

    public boolean close(Throwable th) {
        return t(th);
    }

    public final Object d0(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof cig)) {
            return al6.l;
        }
        if (((obj instanceof m9a) || (obj instanceof p7h)) && !(obj instanceof tk4) && !(obj2 instanceof gf5)) {
            cig cigVar = (cig) obj;
            Object digVar = obj2 instanceof cig ? new dig((cig) obj2) : obj2;
            do {
                unsafe = rp.a;
                j = d;
                if (unsafe.compareAndSwapObject(this, j, cigVar, digVar)) {
                    X(null);
                    Y(obj2);
                    D(cigVar, obj2);
                    return obj2;
                }
            } while (unsafe.getObjectVolatile(this, j) == cigVar);
            return al6.n;
        }
        cig cigVar2 = (cig) obj;
        z4n z4nVarL = L(cigVar2);
        if (z4nVarL == null) {
            return al6.n;
        }
        s7h s7hVar = cigVar2 instanceof s7h ? (s7h) cigVar2 : null;
        if (s7hVar == null) {
            s7hVar = new s7h(z4nVarL, null);
        }
        s7h s7hVar2 = s7hVar;
        synchronized (s7hVar2) {
            if (s7hVar2.d()) {
                return al6.l;
            }
            rp.a.putIntVolatile(s7hVar2, s7h.d, 1);
            if (s7hVar2 != cigVar2) {
                while (true) {
                    Unsafe unsafe2 = rp.a;
                    long j2 = d;
                    if (unsafe2.compareAndSwapObject(this, j2, cigVar2, s7hVar2)) {
                        break;
                    }
                    if (unsafe2.getObjectVolatile(this, j2) != cigVar2) {
                        return al6.n;
                    }
                }
            }
            boolean zC = s7hVar2.c();
            gf5 gf5Var = obj2 instanceof gf5 ? (gf5) obj2 : null;
            if (gf5Var != null) {
                s7hVar2.a(gf5Var.a);
            }
            Throwable thB = zC ? null : s7hVar2.b();
            Unit unit = Unit.a;
            if (thB != null) {
                W(z4nVarL, thB);
            }
            tk4 tk4VarV = V(z4nVarL);
            if (tk4VarV != null && e0(s7hVar2, tk4VarV, obj2)) {
                return al6.m;
            }
            z4nVarL.b(new dfi(2), 2);
            tk4 tk4VarV2 = V(z4nVarL);
            return (tk4VarV2 == null || !e0(s7hVar2, tk4VarV2, obj2)) ? F(s7hVar2, obj2) : al6.m;
        }
    }

    @Override // defpackage.m7h
    public final ij9 e(boolean z, boolean z2, Function1 function1) {
        return Q(z2, z ? new y0h(function1) : new z0h(function1));
    }

    public final boolean e0(s7h s7hVar, tk4 tk4Var, Object obj) {
        while (tk4Var.h.Q(false, new r7h(this, s7hVar, tk4Var, obj)) == f5n.b) {
            tk4Var = V(tk4Var);
            if (tk4Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.m7h
    public final CancellationException f() {
        CancellationException cancellationException;
        Object objM = M();
        if (objM instanceof s7h) {
            Throwable thB = ((s7h) objM).b();
            if (thB == null) {
                lr6.i(this, "Job is still new or active: ");
                return null;
            }
            String strConcat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
            return cancellationException == null ? new JobCancellationException(strConcat, thB, this) : cancellationException;
        }
        if (objM instanceof cig) {
            lr6.i(this, "Job is still new or active: ");
            return null;
        }
        if (!(objM instanceof gf5)) {
            return new JobCancellationException(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((gf5) objM).a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new JobCancellationException(B(), th, this) : cancellationException;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(g gVar) {
        return f.b(this, gVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final g getKey() {
        return hct.j;
    }

    @Override // defpackage.m7h
    public boolean isActive() {
        Object objM = M();
        return (objM instanceof cig) && ((cig) objM).isActive();
    }

    @Override // defpackage.m7h
    public final boolean isCancelled() {
        Object objM = M();
        if (objM instanceof gf5) {
            return true;
        }
        return (objM instanceof s7h) && ((s7h) objM).c();
    }

    @Override // defpackage.m7h
    public final boolean isCompleted() {
        return !(M() instanceof cig);
    }

    @Override // defpackage.m7h
    public final ij9 m(Function1 function1) {
        return Q(true, new z0h(function1));
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(g gVar) {
        return f.c(this, gVar);
    }

    public void p(Object obj) {
        o(obj);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return f.d(this, coroutineContext);
    }

    public final Object s(Continuation continuation) throws Throwable {
        Object objM;
        do {
            objM = M();
            if (!(objM instanceof cig)) {
                if (objM instanceof gf5) {
                    throw ((gf5) objM).a;
                }
                return al6.Y0(objM);
            }
        } while (b0(objM) < 0);
        q7h q7hVar = new q7h(this, ozg.b(continuation));
        q7hVar.q();
        q7hVar.t(new oj9(cn3.b0(this, new oct(q7hVar))));
        Object objO = q7hVar.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    @Override // defpackage.m7h
    public final boolean start() {
        int iB0;
        do {
            iB0 = b0(M());
            if (iB0 == 0) {
                return false;
            }
        } while (iB0 != 1);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a A[PHI: r0
  0x003a: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v10 java.lang.Object) binds: [B:3:0x0008, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x0049, B:26:0x0058, B:31:0x0062, B:37:0x0079, B:35:0x006f, B:36:0x0073), top: B:85:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062 A[Catch: all -> 0x005f, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x0049, B:26:0x0058, B:31:0x0062, B:37:0x0079, B:35:0x006f, B:36:0x0073), top: B:85:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006f A[Catch: all -> 0x005f, TryCatch #0 {, blocks: (B:24:0x0049, B:26:0x0058, B:31:0x0062, B:37:0x0079, B:35:0x006f, B:36:0x0073), top: B:85:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:48:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cb A[LOOP:2: B:56:0x00b2->B:63:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00db  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:85:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x003e, please report this as an issue */
    public final boolean t(Object obj) {
        u7h u7hVar;
        Throwable thE;
        Object objM;
        Throwable thB;
        pq8 pq8Var;
        Object objD0;
        cig cigVar;
        z4n z4nVarL;
        s7h s7hVar;
        Unsafe unsafe;
        long j;
        Object objD1 = al6.l;
        if (K()) {
            do {
                Object objM2 = M();
                if (!(objM2 instanceof cig) || ((objM2 instanceof s7h) && ((s7h) objM2).d())) {
                    objD1 = al6.l;
                    break;
                }
                objD1 = d0(objM2, new gf5(E(obj), false));
            } while (objD1 == al6.n);
            if (objD1 != al6.m) {
                if (objD1 == al6.l) {
                    thE = null;
                    loop1: while (true) {
                        objM = this.M();
                        if (objM instanceof s7h) {
                            if (objM instanceof cig) {
                                if (thE == null) {
                                    thE = this.E(obj);
                                }
                                cigVar = (cig) objM;
                                if (cigVar.isActive()) {
                                    z4nVarL = this.L(cigVar);
                                    if (z4nVarL == null) {
                                        u7hVar = this;
                                    } else {
                                        s7hVar = new s7h(z4nVarL, thE);
                                        while (true) {
                                            unsafe = rp.a;
                                            j = d;
                                            u7hVar = this;
                                            if (unsafe.compareAndSwapObject(u7hVar, j, cigVar, s7hVar)) {
                                                u7hVar.W(z4nVarL, thE);
                                                objD0 = al6.l;
                                            } else if (unsafe.getObjectVolatile(u7hVar, j) != cigVar) {
                                                this = u7hVar;
                                            }
                                        }
                                    }
                                    this = u7hVar;
                                } else {
                                    u7hVar = this;
                                    objD0 = u7hVar.d0(objM, new gf5(thE, false));
                                    if (objD0 != al6.l) {
                                        lr6.i(objM, "Cannot happen in ");
                                        return false;
                                    }
                                    if (objD0 != al6.n) {
                                        this = u7hVar;
                                    }
                                }
                            } else {
                                u7hVar = this;
                                objD0 = al6.o;
                            }
                            objD1 = objD0;
                            break;
                        }
                        synchronized (objM) {
                            if (rp.a.getObjectVolatile((s7h) objM, s7h.c) == al6.p) {
                                pq8Var = al6.o;
                            } else {
                                boolean zC = ((s7h) objM).c();
                                if (obj == null || !zC) {
                                    if (thE == null) {
                                        thE = this.E(obj);
                                    }
                                    ((s7h) objM).a(thE);
                                }
                                thB = zC ? null : ((s7h) objM).b();
                                if (thB != null) {
                                    this.W(((s7h) objM).b, thB);
                                }
                                pq8Var = al6.l;
                            }
                        }
                        u7hVar = this;
                        objD1 = pq8Var;
                        break;
                    }
                }
                u7hVar = this;
                if (objD1 != al6.l && objD1 != al6.m) {
                    if (objD1 == al6.o) {
                        return false;
                    }
                    u7hVar.o(objD1);
                    return true;
                }
            }
        } else {
            if (objD1 == al6.l) {
                thE = null;
                loop1: while (true) {
                    objM = this.M();
                    if (objM instanceof s7h) {
                        if (objM instanceof cig) {
                            if (thE == null) {
                                thE = this.E(obj);
                            }
                            cigVar = (cig) objM;
                            if (cigVar.isActive()) {
                                z4nVarL = this.L(cigVar);
                                if (z4nVarL == null) {
                                    u7hVar = this;
                                } else {
                                    s7hVar = new s7h(z4nVarL, thE);
                                    while (true) {
                                        unsafe = rp.a;
                                        j = d;
                                        u7hVar = this;
                                        if (unsafe.compareAndSwapObject(u7hVar, j, cigVar, s7hVar)) {
                                            u7hVar.W(z4nVarL, thE);
                                            objD0 = al6.l;
                                        } else if (unsafe.getObjectVolatile(u7hVar, j) != cigVar) {
                                            this = u7hVar;
                                        }
                                    }
                                }
                                this = u7hVar;
                            } else {
                                u7hVar = this;
                                objD0 = u7hVar.d0(objM, new gf5(thE, false));
                                if (objD0 != al6.l) {
                                    lr6.i(objM, "Cannot happen in ");
                                    return false;
                                }
                                if (objD0 != al6.n) {
                                    this = u7hVar;
                                }
                            }
                        } else {
                            u7hVar = this;
                            objD0 = al6.o;
                        }
                        objD1 = objD0;
                        break;
                    }
                    synchronized (objM) {
                        if (rp.a.getObjectVolatile((s7h) objM, s7h.c) == al6.p) {
                            pq8Var = al6.o;
                        } else {
                            boolean zC2 = ((s7h) objM).c();
                            if (obj == null) {
                                if (thE == null) {
                                    thE = this.E(obj);
                                }
                                ((s7h) objM).a(thE);
                            } else {
                                if (thE == null) {
                                    thE = this.E(obj);
                                }
                                ((s7h) objM).a(thE);
                            }
                            if (zC2) {
                            }
                            if (thB != null) {
                                this.W(((s7h) objM).b, thB);
                            }
                            pq8Var = al6.l;
                        }
                        u7hVar = this;
                        objD1 = pq8Var;
                        break;
                    }
                }
            }
            u7hVar = this;
            if (objD1 != al6.l) {
                if (objD1 == al6.o) {
                    return false;
                }
                u7hVar.o(objD1);
                return true;
            }
        }
        return true;
    }

    public final String toString() {
        return (U() + CoreConstants.CURLY_LEFT + c0(M()) + CoreConstants.CURLY_RIGHT) + '@' + yg8.E(this);
    }

    public void u(CancellationException cancellationException) {
        t(cancellationException);
    }

    @Override // defpackage.m7h
    public final Object w(Continuation continuation) {
        Object objM;
        do {
            objM = M();
            if (!(objM instanceof cig)) {
                cn3.K(continuation.getContext());
                return Unit.a;
            }
        } while (b0(objM) < 0);
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        d74Var.t(new oj9(cn3.b0(this, new pct(d74Var))));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objO != vo6Var) {
            objO = Unit.a;
        }
        return objO == vo6Var ? objO : Unit.a;
    }

    @Override // defpackage.m7h
    public final sk4 y(u7h u7hVar) {
        u7h u7hVar2;
        tk4 tk4Var = new tk4(u7hVar);
        tk4Var.g = this;
        loop0: while (true) {
            Object objM = this.M();
            if (objM instanceof m9a) {
                m9a m9aVar = (m9a) objM;
                boolean z = m9aVar.b;
                if (z) {
                    while (true) {
                        Unsafe unsafe = rp.a;
                        long j = d;
                        u7hVar2 = this;
                        if (unsafe.compareAndSwapObject(u7hVar2, j, objM, tk4Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(u7hVar2, j) != objM) {
                            break;
                        }
                        this = u7hVar2;
                    }
                } else {
                    u7hVar2 = this;
                    z4n z4nVar = new z4n();
                    cig ohgVar = z4nVar;
                    if (!z) {
                        ohgVar = new ohg(z4nVar);
                    }
                    phd.i(u7hVar2, m9aVar, ohgVar);
                }
                this = u7hVar2;
            } else {
                u7hVar2 = this;
                boolean z2 = objM instanceof cig;
                f5n f5nVar = f5n.b;
                Throwable thB = null;
                if (!z2) {
                    Object objM2 = u7hVar2.M();
                    gf5 gf5Var = objM2 instanceof gf5 ? (gf5) objM2 : null;
                    tk4Var.k(gf5Var != null ? gf5Var.a : null);
                    return f5nVar;
                }
                z4n list = ((cig) objM).getList();
                if (list != null) {
                    if (list.b(tk4Var, 7)) {
                        break;
                    }
                    boolean zB = list.b(tk4Var, 3);
                    Object objM3 = u7hVar2.M();
                    if (objM3 instanceof s7h) {
                        thB = ((s7h) objM3).b();
                    } else {
                        gf5 gf5Var2 = objM3 instanceof gf5 ? (gf5) objM3 : null;
                        if (gf5Var2 != null) {
                            thB = gf5Var2.a;
                        }
                    }
                    tk4Var.k(thB);
                    if (zB) {
                        break;
                    }
                    return f5nVar;
                }
                u7hVar2.a0((p7h) objM);
                this = u7hVar2;
            }
        }
        return tk4Var;
    }

    public void Z() {
    }

    public void O(CompletionHandlerException completionHandlerException) {
        throw completionHandlerException;
    }

    public void X(Throwable th) {
    }

    public void Y(Object obj) {
    }

    public void o(Object obj) {
    }
}
