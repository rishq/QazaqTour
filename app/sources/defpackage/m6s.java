package defpackage;

import androidx.compose.runtime.ComposeRuntimeError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m6s extends wl5 {
    public final wl3 a;
    public final vge b;
    public final Object c;
    public m7h d;
    public Throwable e;
    public final ArrayList f;
    public List g;
    public ohl h;
    public final cil i;
    public final ArrayList j;
    public final ArrayList k;
    public final nhl l;
    public final unm m;
    public final nhl n;
    public final nhl o;
    public ArrayList p;
    public ohl q;
    public d74 r;
    public final e6x s;
    public boolean t;
    public final e6x u;
    public final mxt v;
    public final n7h w;
    public final CoroutineContext x;
    public final ug5 y;
    public static final e6x z = al6.O(c3q.f);
    public static final AtomicReference A = new AtomicReference(Boolean.FALSE);

    public m6s(CoroutineContext coroutineContext) {
        wl3 wl3Var = new wl3(new h6s(this, (byte) 0));
        this.a = wl3Var;
        this.b = new vge(new h6s(this, (byte) 1));
        this.c = new Object();
        this.f = new ArrayList();
        this.h = new ohl();
        this.i = new cil(new cm5[16]);
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = rfl.c();
        this.m = new unm((byte) 1);
        this.n = new nhl();
        this.o = rfl.c();
        this.s = al6.O(null);
        this.u = al6.O(j6s.Inactive);
        this.v = new mxt((byte) 6);
        n7h n7hVar = new n7h((m7h) coroutineContext.get(hct.j));
        n7hVar.m(new vz(this, (byte) 22));
        this.w = n7hVar;
        this.x = coroutineContext.plus(wl3Var).plus(n7hVar);
        this.y = new ug5();
    }

    public static final void B(m6s m6sVar, ecl eclVar, ecl eclVar2) {
        List listE = eclVar2.e();
        if (listE != null) {
            int size = listE.size();
            for (int i = 0; i < size; i++) {
                ecl eclVar3 = (ecl) listE.get(i);
                m6sVar.m.a(eclVar3.c(), new evm(eclVar3, eclVar));
                B(m6sVar, eclVar, eclVar3);
            }
        }
    }

    public static final void K(ArrayList arrayList, m6s m6sVar, cm5 cm5Var) {
        arrayList.clear();
        synchronized (m6sVar.c) {
            try {
                Iterator it = m6sVar.k.iterator();
                while (it.hasNext()) {
                    ecl eclVar = (ecl) it.next();
                    if (eclVar.b().equals(cm5Var)) {
                        arrayList.add(eclVar);
                        it.remove();
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void z(shl shlVar) {
        try {
            if (shlVar.w() instanceof xpw) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            shlVar.c();
        } catch (Throwable th) {
            shlVar.c();
            throw th;
        }
    }

    public final void A() {
        synchronized (this.c) {
            try {
                if (((j6s) this.u.getValue()).compareTo(j6s.Idle) >= 0) {
                    this.u.l(j6s.ShuttingDown);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.w.a(null);
    }

    public final c74 C() {
        j6s j6sVar;
        e6x e6xVar = this.u;
        int iCompareTo = ((j6s) e6xVar.getValue()).compareTo(j6s.ShuttingDown);
        e6x e6xVar2 = this.s;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.j;
        cil cilVar = this.i;
        if (iCompareTo > 0) {
            if (e6xVar2.getValue() != null) {
                j6sVar = j6s.Inactive;
            } else if (this.d == null) {
                this.h = new ohl();
                cilVar.i();
                j6sVar = (D() || F()) ? j6s.InactivePendingWork : j6s.Inactive;
            } else {
                j6sVar = (cilVar.d != 0 || this.h.h() || !arrayList2.isEmpty() || !arrayList.isEmpty() || D() || F() || rfl.e(this.l)) ? j6s.PendingWork : j6s.Idle;
            }
            e6xVar.l(j6sVar);
            if (j6sVar != j6s.PendingWork) {
                return null;
            }
            d74 d74Var = this.r;
            this.r = null;
            return d74Var;
        }
        List listH = H();
        int size = listH.size();
        for (int i = 0; i < size; i++) {
        }
        this.f.clear();
        this.g = y9a.b;
        this.h = new ohl();
        cilVar.i();
        arrayList2.clear();
        arrayList.clear();
        this.p = null;
        d74 d74Var2 = this.r;
        if (d74Var2 != null) {
            d74Var2.cancel(null);
        }
        this.r = null;
        e6xVar2.l(null);
        return null;
    }

    public final boolean D() {
        return !this.t && this.a.c.j();
    }

    public final boolean E() {
        return this.i.d != 0 || D() || F() || rfl.e(this.l);
    }

    public final boolean F() {
        return !this.t && this.b.o();
    }

    public final boolean G() {
        boolean z2;
        synchronized (this.c) {
            z2 = this.h.h() || this.i.d != 0 || D() || F();
        }
        return z2;
    }

    public final List H() {
        List list = this.g;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = this.f;
        List arrayList2 = arrayList.isEmpty() ? y9a.b : new ArrayList(arrayList);
        this.g = arrayList2;
        return arrayList2;
    }

    public final void I() {
        c74 c74VarC;
        synchronized (this.c) {
            c74VarC = C();
            if (((j6s) this.u.getValue()).compareTo(j6s.ShuttingDown) <= 0) {
                throw cn3.c("Recomposer shutdown; frame clock awaiter will never resume", this.e);
            }
        }
        if (c74VarC != null) {
            ect ectVar = gct.c;
            ((d74) c74VarC).resumeWith(Unit.a);
        }
    }

    public final void J(cm5 cm5Var) {
        synchronized (this.c) {
            ArrayList arrayList = this.k;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((ecl) arrayList.get(i)).b().equals(cm5Var)) {
                    Unit unit = Unit.a;
                    ArrayList arrayList2 = new ArrayList();
                    K(arrayList2, this, cm5Var);
                    while (!arrayList2.isEmpty()) {
                        L(arrayList2, null);
                        K(arrayList2, this, cm5Var);
                    }
                    return;
                }
            }
        }
    }

    public final List L(List list, ohl ohlVar) {
        shl shlVarC;
        ArrayList arrayList;
        evm evmVarO0;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            cm5 cm5VarB = ((ecl) obj).b();
            Object arrayList2 = map.get(cm5VarB);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(cm5VarB, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            cm5 cm5Var = (cm5) entry.getKey();
            List list2 = (List) entry.getValue();
            if (cm5Var.w.a0()) {
                wk5.a("Check failed");
            }
            vz vzVar = new vz(cm5Var, (byte) 21);
            yyq yyqVar = new yyq(cm5Var, ohlVar, (byte) 8);
            wpw wpwVarH = cqw.h();
            shl shlVar = wpwVarH instanceof shl ? (shl) wpwVarH : null;
            if (shlVar == null || (shlVarC = shlVar.C(vzVar, yyqVar)) == null) {
                k530.f("Cannot create a mutable snapshot of an read-only snapshot");
                return null;
            }
            try {
                wpw wpwVarJ = shlVarC.j();
                try {
                    synchronized (this.c) {
                        try {
                            arrayList = new ArrayList(list2.size());
                            int size2 = list2.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ecl eclVar = (ecl) list2.get(i2);
                                Object objF = rfl.f(this.l, eclVar.c());
                                ecl eclVar2 = (ecl) objF;
                                if (eclVar2 != null) {
                                    this.m.S0(eclVar2);
                                }
                                arrayList.add(new Pair(eclVar, objF));
                            }
                            int size3 = arrayList.size();
                            for (int i3 = 0; i3 < size3; i3++) {
                                Pair pair = (Pair) arrayList.get(i3);
                                if (pair.c == null && this.m.D0(((ecl) pair.b).c())) {
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size4 = arrayList.size();
                                    for (int i4 = 0; i4 < size4; i4++) {
                                        Pair pair2 = (Pair) arrayList.get(i4);
                                        if (pair2.c == null && (evmVarO0 = this.m.O0(((ecl) pair2.b).c())) != null) {
                                            ecl eclVarB = evmVarO0.b();
                                            rfl.a(this.o, evmVarO0.a(), eclVarB);
                                            pair2 = new Pair(pair2.b, eclVarB);
                                        }
                                        arrayList3.add(pair2);
                                    }
                                    arrayList = arrayList3;
                                    break;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    int size5 = arrayList.size();
                    for (int i5 = 0; i5 < size5; i5++) {
                        if (((Pair) arrayList.get(i5)).c != null) {
                            int size6 = arrayList.size();
                            for (int i6 = 0; i6 < size6; i6++) {
                                if (((Pair) arrayList.get(i6)).c == null) {
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size7 = arrayList.size();
                                    for (int i7 = 0; i7 < size7; i7++) {
                                        Pair pair3 = (Pair) arrayList.get(i7);
                                        ecl eclVar3 = pair3.c == null ? (ecl) pair3.b : null;
                                        if (eclVar3 != null) {
                                            arrayList4.add(eclVar3);
                                        }
                                    }
                                    synchronized (this.c) {
                                        oz4.w(this.k, arrayList4);
                                        Unit unit = Unit.a;
                                    }
                                    ArrayList arrayList5 = new ArrayList(arrayList.size());
                                    int size8 = arrayList.size();
                                    for (int i8 = 0; i8 < size8; i8++) {
                                        Object obj2 = arrayList.get(i8);
                                        if (((Pair) obj2).c != null) {
                                            arrayList5.add(obj2);
                                        }
                                    }
                                    arrayList = arrayList5;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    cm5Var.t(arrayList);
                    Unit unit2 = Unit.a;
                    wpw.q(wpwVarJ);
                    z(shlVarC);
                } catch (Throwable th2) {
                    wpw.q(wpwVarJ);
                    throw th2;
                }
            } catch (Throwable th3) {
                z(shlVarC);
                throw th3;
            }
        }
        return CollectionsKt.M0(map.keySet());
    }

    public final cm5 M(cm5 cm5Var, ohl ohlVar) {
        shl shlVarC;
        if (cm5Var.w.a0() || cm5Var.x == 3) {
            return null;
        }
        ohl ohlVar2 = this.q;
        if (ohlVar2 == null || !ohlVar2.c(cm5Var)) {
            vz vzVar = new vz(cm5Var, (byte) 21);
            yyq yyqVar = new yyq(cm5Var, ohlVar, (byte) 8);
            wpw wpwVarH = cqw.h();
            shl shlVar = wpwVarH instanceof shl ? (shl) wpwVarH : null;
            if (shlVar == null || (shlVarC = shlVar.C(vzVar, yyqVar)) == null) {
                k530.f("Cannot create a mutable snapshot of an read-only snapshot");
            } else {
                try {
                    wpw wpwVarJ = shlVarC.j();
                    if (ohlVar != null) {
                        try {
                            if (ohlVar.h()) {
                                cm5Var.w.e0(new ngr(ohlVar, cm5Var, (byte) 2));
                            }
                        } catch (Throwable th) {
                            wpw.q(wpwVarJ);
                            throw th;
                        }
                    }
                    boolean zX = cm5Var.x();
                    wpw.q(wpwVarJ);
                    z(shlVarC);
                    if (zX) {
                        return cm5Var;
                    }
                } catch (Throwable th2) {
                    z(shlVarC);
                    throw th2;
                }
            }
        }
        return null;
    }

    public final void N(Throwable th, cm5 cm5Var) throws Throwable {
        if (!((Boolean) A.get()).booleanValue() || (th instanceof ComposeRuntimeError)) {
            synchronized (this.c) {
                bti.a0("Error was captured in composition.", th);
                i6s i6sVar = (i6s) this.s.getValue();
                if (i6sVar != null) {
                    throw i6sVar.a;
                }
                e6x e6xVar = this.s;
                i6s i6sVar2 = new i6s(th);
                e6xVar.getClass();
                e6xVar.m(null, i6sVar2);
                Unit unit = Unit.a;
            }
            throw th;
        }
        synchronized (this.c) {
            try {
                bti.a0("Error was captured in composition while live edit was enabled.", th);
                this.j.clear();
                this.i.i();
                this.h = new ohl();
                this.k.clear();
                rfl.b(this.l);
                this.n.a();
                e6x e6xVar2 = this.s;
                i6s i6sVar3 = new i6s(th);
                e6xVar2.getClass();
                e6xVar2.m(null, i6sVar3);
                if (cm5Var != null) {
                    P(cm5Var);
                }
                if (C() != null) {
                    wk5.a("expected to go to inactive state due to composition error");
                }
                Unit unit2 = Unit.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean O() {
        boolean zE;
        synchronized (this.c) {
            if (this.h.g()) {
                return E();
            }
            List listH = H();
            luu luuVarY = zfj.Y(this.h);
            this.h = new ohl();
            try {
                int size = listH.size();
                for (int i = 0; i < size; i++) {
                    ((cm5) listH.get(i)).y(luuVarY);
                    if (((j6s) this.u.getValue()).compareTo(j6s.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (this.c) {
                    if (C() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zE = E();
                }
                return zE;
            } catch (Throwable th) {
                synchronized (this.c) {
                    ohl ohlVar = this.h;
                    ohlVar.getClass();
                    Iterator<E> it = luuVarY.iterator();
                    while (it.hasNext()) {
                        ohlVar.k(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    public final void P(cm5 cm5Var) {
        ArrayList arrayList = this.p;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.p = arrayList;
        }
        if (!arrayList.contains(cm5Var)) {
            arrayList.add(cm5Var);
        }
        if (this.f.remove(cm5Var)) {
            this.g = null;
        }
    }

    @Override // defpackage.wl5
    public final void a(cm5 cm5Var, Function2 function2) throws Throwable {
        j6s j6sVar;
        boolean zContains;
        shl shlVarC;
        boolean zA0 = cm5Var.w.a0();
        synchronized (this.c) {
            j6s j6sVar2 = (j6s) this.u.getValue();
            j6sVar = j6s.ShuttingDown;
            zContains = j6sVar2.compareTo(j6sVar) > 0 ? true ^ H().contains(cm5Var) : true;
        }
        try {
            vz vzVar = new vz(cm5Var, (byte) 21);
            yyq yyqVar = new yyq(cm5Var, null, (byte) 8);
            wpw wpwVarH = cqw.h();
            shl shlVar = wpwVarH instanceof shl ? (shl) wpwVarH : null;
            if (shlVar == null || (shlVarC = shlVar.C(vzVar, yyqVar)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                wpw wpwVarJ = shlVarC.j();
                try {
                    cm5Var.m(function2);
                    Unit unit = Unit.a;
                    wpw.q(wpwVarJ);
                    z(shlVarC);
                    synchronized (this.c) {
                        if (((j6s) this.u.getValue()).compareTo(j6sVar) > 0 && !H().contains(cm5Var)) {
                            this.f.add(cm5Var);
                            this.g = null;
                        }
                    }
                    if (!zA0) {
                        cqw.h().m();
                    }
                    try {
                        J(cm5Var);
                        try {
                            cm5Var.g();
                            cm5Var.i();
                            if (zA0) {
                                return;
                            }
                            cqw.h().m();
                        } catch (Throwable th) {
                            N(th, null);
                        }
                    } catch (Throwable th2) {
                        N(th2, cm5Var);
                    }
                } catch (Throwable th3) {
                    wpw.q(wpwVarJ);
                    throw th3;
                }
            } catch (Throwable th4) {
                z(shlVarC);
                throw th4;
            }
        } catch (Throwable th5) {
            if (zContains) {
                synchronized (this.c) {
                    Unit unit2 = Unit.a;
                }
            }
            N(th5, cm5Var);
        }
    }

    @Override // defpackage.wl5
    public final ohl b(cm5 cm5Var, g8w g8wVar, Function2 function2) {
        mxt mxtVar = this.v;
        try {
            g8w g8wVar2 = cm5Var.q;
            cm5Var.q = g8wVar;
            try {
                a(cm5Var, function2);
                ohl ohlVar = (ohl) mxtVar.f();
                if (ohlVar == null) {
                    ohlVar = kuu.a;
                    ohlVar.getClass();
                }
                cm5Var.q = g8wVar2;
                mxtVar.w(null);
                return ohlVar;
            } catch (Throwable th) {
                cm5Var.q = g8wVar2;
                throw th;
            }
        } catch (Throwable th2) {
            mxtVar.w(null);
            throw th2;
        }
    }

    @Override // defpackage.wl5
    public final void c(ecl eclVar) {
        c74 c74VarC;
        synchronized (this.c) {
            try {
                rfl.a(this.l, eclVar.c(), eclVar);
                if (eclVar.e() != null) {
                    B(this, eclVar, eclVar);
                }
                c74VarC = C();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c74VarC != null) {
            ect ectVar = gct.c;
            ((d74) c74VarC).resumeWith(Unit.a);
        }
    }

    @Override // defpackage.wl5
    public final CoroutineContext k() {
        return this.x;
    }

    @Override // defpackage.wl5
    public final void m(ecl eclVar) {
        c74 c74VarC;
        synchronized (this.c) {
            this.k.add(eclVar);
            c74VarC = C();
        }
        if (c74VarC != null) {
            ect ectVar = gct.c;
            ((d74) c74VarC).resumeWith(Unit.a);
        }
    }

    @Override // defpackage.wl5
    public final void n(cm5 cm5Var) {
        c74 c74VarC;
        synchronized (this.c) {
            if (this.i.j(cm5Var)) {
                c74VarC = null;
            } else {
                this.i.c(cm5Var);
                c74VarC = C();
            }
        }
        if (c74VarC != null) {
            ect ectVar = gct.c;
            ((d74) c74VarC).resumeWith(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0071 A[Catch: all -> 0x0067, LOOP:0: B:9:0x0031->B:21:0x0071, LOOP_END, TryCatch #0 {all -> 0x0067, blocks: (B:4:0x0007, B:6:0x001a, B:9:0x0031, B:11:0x0041, B:13:0x004d, B:15:0x0056, B:18:0x0069, B:21:0x0071, B:22:0x0074), top: B:27:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0074 A[EDGE_INSN: B:30:0x0074->B:22:0x0074 BREAK  A[LOOP:0: B:9:0x0031->B:21:0x0071], SYNTHETIC] */
    @Override // defpackage.wl5
    public final void o(ecl eclVar, dcl dclVar, dr1 dr1Var) {
        synchronized (this.c) {
            try {
                this.n.l(eclVar, dclVar);
                ygl yglVarD = rfl.d(this.o, eclVar);
                if (yglVarD.k()) {
                    nhl nhlVarQ = dclVar.a().q(dr1Var, yglVarD);
                    Object[] objArr = nhlVarQ.b;
                    Object[] objArr2 = nhlVarQ.c;
                    long[] jArr = nhlVarQ.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        while (true) {
                            long j = jArr[i];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i != length) {
                                    break;
                                    break;
                                }
                                i++;
                            } else {
                                int i2 = 8 - ((~(i - length)) >>> 31);
                                for (int i3 = 0; i3 < i2; i3++) {
                                    if ((255 & j) < 128) {
                                        int i4 = (i << 3) + i3;
                                        Object obj = objArr[i4];
                                        this.n.l((ecl) obj, (dcl) objArr2[i4]);
                                    }
                                    j >>= 8;
                                }
                                if (i2 != 8) {
                                    break;
                                } else if (i != length) {
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wl5
    public final dcl p(ecl eclVar) {
        dcl dclVar;
        synchronized (this.c) {
            dclVar = (dcl) this.n.j(eclVar);
        }
        return dclVar;
    }

    @Override // defpackage.wl5
    public final ohl q(cm5 cm5Var, g8w g8wVar, ohl ohlVar) {
        mxt mxtVar = this.v;
        try {
            O();
            cm5Var.y(zfj.Y(ohlVar));
            g8w g8wVar2 = cm5Var.q;
            cm5Var.q = g8wVar;
            try {
                cm5 cm5VarM = M(cm5Var, null);
                if (cm5VarM != null) {
                    J(cm5Var);
                    cm5VarM.g();
                    cm5VarM.i();
                }
                ohl ohlVar2 = (ohl) mxtVar.f();
                if (ohlVar2 == null) {
                    ohlVar2 = kuu.a;
                    ohlVar2.getClass();
                }
                cm5Var.q = g8wVar2;
                mxtVar.w(null);
                return ohlVar2;
            } catch (Throwable th) {
                cm5Var.q = g8wVar2;
                throw th;
            }
        } catch (Throwable th2) {
            mxtVar.w(null);
            throw th2;
        }
    }

    @Override // defpackage.wl5
    public final void t(f6s f6sVar) {
        mxt mxtVar = this.v;
        ohl ohlVar = (ohl) mxtVar.f();
        if (ohlVar == null) {
            ohl ohlVar2 = kuu.a;
            ohlVar = new ohl();
            mxtVar.w(ohlVar);
        }
        ohlVar.a(f6sVar);
    }

    @Override // defpackage.wl5
    public final void u(cm5 cm5Var) {
        synchronized (this.c) {
            try {
                ohl ohlVar = this.q;
                if (ohlVar == null) {
                    ohl ohlVar2 = kuu.a;
                    ohlVar = new ohl();
                    this.q = ohlVar;
                }
                ohlVar.a(cm5Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wl5
    public final f74 v(ca6 ca6Var) {
        return this.b.F(ca6Var);
    }

    @Override // defpackage.wl5
    public final void y(cm5 cm5Var) {
        synchronized (this.c) {
            if (this.f.remove(cm5Var)) {
                this.g = null;
            }
            this.i.l(cm5Var);
            this.j.remove(cm5Var);
            Unit unit = Unit.a;
        }
    }
}
