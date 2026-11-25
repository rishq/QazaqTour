package defpackage;

import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vyx implements wyx {
    public static final Object A = new Object();
    public static boolean B;
    public final hm2 b;
    public final wni c;
    public final kqt d;
    public final qnk e;
    public final xnk f;
    public final ock g;
    public final g8k h;
    public final j8k i;
    public final je00 j;
    public final wwi k;
    public final fzx l;
    public final g4y m;
    public final ene n;
    public final s0o o;
    public final ofy p;
    public final to6 q;
    public final y1y r;
    public final kx50 s;
    public final m7i t;
    public final io6 u;
    public final ryx v;
    public final cxr w;
    public final g1s x;
    public final AtomicBoolean y;
    public final v93 z;

    public vyx(hm2 hm2Var, wni wniVar, kqt kqtVar, qnk qnkVar, xnk xnkVar, grf grfVar, ock ockVar, g8k g8kVar, j8k j8kVar, je00 je00Var, wwi wwiVar, fzx fzxVar, g4y g4yVar, ene eneVar, s0o s0oVar, ofy ofyVar, to6 to6Var, y1y y1yVar, kx50 kx50Var, m7i m7iVar, io6 io6Var, ryx ryxVar, cxr cxrVar) {
        hm2Var.getClass();
        wniVar.getClass();
        kqtVar.getClass();
        qnkVar.getClass();
        xnkVar.getClass();
        ockVar.getClass();
        g8kVar.getClass();
        j8kVar.getClass();
        je00Var.getClass();
        wwiVar.getClass();
        fzxVar.getClass();
        g4yVar.getClass();
        eneVar.getClass();
        s0oVar.getClass();
        ofyVar.getClass();
        to6Var.getClass();
        m7iVar.getClass();
        io6Var.getClass();
        ryxVar.getClass();
        this.b = hm2Var;
        this.c = wniVar;
        this.d = kqtVar;
        this.e = qnkVar;
        this.f = xnkVar;
        this.g = ockVar;
        this.h = g8kVar;
        this.i = j8kVar;
        this.j = je00Var;
        this.k = wwiVar;
        this.l = fzxVar;
        this.m = g4yVar;
        this.n = eneVar;
        this.o = s0oVar;
        this.p = ofyVar;
        this.q = to6Var;
        this.r = y1yVar;
        this.s = kx50Var;
        this.t = m7iVar;
        this.u = io6Var;
        this.v = ryxVar;
        this.w = cxrVar;
        this.x = oo3.U(grfVar.a(), to6Var, i5w.a, Boolean.FALSE);
        this.y = new AtomicBoolean(true);
        this.z = v93.r(new uyx(0L, 0L, false));
    }

    public final vei o() {
        vei veiVarB = a.b();
        veiVarB.add(this.i);
        veiVarB.add(this.g);
        veiVarB.add(this.h);
        veiVarB.add(this.c);
        veiVarB.add(this.d);
        veiVarB.add(this.k);
        veiVarB.add(this.j);
        if (((Boolean) this.x.b.getValue()).booleanValue()) {
            veiVarB.add(this.f);
        } else {
            veiVarB.add(this.e);
        }
        return a.a(veiVarB);
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:? A[LOOP:8: B:62:0x012e->B:126:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:? A[LOOP:9: B:71:0x014c->B:129:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x012a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0134  */
    /* JADX WARN: Code duplicated, block: B:70:0x0148  */
    /* JADX WARN: Code duplicated, block: B:73:0x0152  */
    /* JADX WARN: Code duplicated, block: B:76:0x0162 A[EDGE_INSN: B:76:0x0162->B:39:0x00da BREAK  A[LOOP:8: B:62:0x012e->B:126:?]] */
    /* JADX WARN: Code duplicated, block: B:77:0x0166 A[EDGE_INSN: B:77:0x0166->B:39:0x00da BREAK  A[LOOP:8: B:62:0x012e->B:126:?]] */
    public void p(ofy ofyVar, p2y p2yVar, ezx ezxVar, qn0 qn0Var, kd0 kd0Var, long j) {
        iu0 iu0Var;
        Iterator it;
        Iterator it2;
        azx azxVar = ezxVar.a;
        ofyVar.getClass();
        p2yVar.getClass();
        qn0Var.getClass();
        kd0Var.getClass();
        if (this.w.d() >= 0.1d) {
            tfj.i(ofyVar.a(), "SyncBatchEnded", "Logging sync batch ended event - event dropped", null, 12);
            return;
        }
        tfj.i(ofyVar.a(), "SyncBatchEnded", "Logging sync batch ended event - kept", null, 12);
        hz0 hz0VarL = ofyVar.l();
        yyx yyxVar = azxVar instanceof yyx ? (yyx) azxVar : null;
        List list = yyxVar != null ? yyxVar.a : null;
        if (list == null) {
            list = y9a.b;
        }
        List list2 = list;
        ArrayList<dzx> arrayList = new ArrayList();
        for (Object obj : list2) {
            czx czxVar = ((dzx) obj).b;
            if (czxVar == czx.FAILED || czxVar == czx.ABORTED || czxVar == czx.PARTIAL_FAILURE) {
                arrayList.add(obj);
            }
        }
        String analyticsValue = p2yVar.getAnalyticsValue();
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((dzx) it3.next()).a);
        }
        Set setQ0 = CollectionsKt.Q0(arrayList2);
        i1y.Companion.getClass();
        String taskName = Intrinsics.f(setQ0, i1y.d) ? "full" : setQ0.size() == 1 ? ((i1y) CollectionsKt.w0(setQ0)).getTaskName() : "unknown";
        String string = UUID.randomUUID().toString();
        if (!(azxVar instanceof zyx)) {
            if (!(azxVar instanceof yyx)) {
                k530.a();
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list2) {
                if (((dzx) obj2).b != czx.IN_PROGRESS) {
                    arrayList3.add(obj2);
                }
            }
            if (arrayList3.isEmpty()) {
                if (arrayList3.isEmpty()) {
                    iu0Var = iu0.Succeeded;
                    break;
                }
                it = arrayList3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        iu0Var = iu0.Succeeded;
                        break;
                    }
                    if (((dzx) it.next()).b == czx.SUCCESS) {
                        if (arrayList3.isEmpty()) {
                            iu0Var = iu0.PartiallyFailed;
                            break;
                        }
                        it2 = arrayList3.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((dzx) it2.next()).b == czx.FAILED) {
                                    iu0Var = iu0.Failed;
                                    break;
                                }
                            } else {
                                iu0Var = iu0.PartiallyFailed;
                                break;
                            }
                        }
                    }
                }
            } else {
                Iterator it4 = arrayList3.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        if (arrayList3.isEmpty()) {
                            iu0Var = iu0.Succeeded;
                            break;
                        }
                        it = arrayList3.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                iu0Var = iu0.Succeeded;
                                break;
                            }
                            if (((dzx) it.next()).b == czx.SUCCESS) {
                                if (arrayList3.isEmpty()) {
                                    iu0Var = iu0.PartiallyFailed;
                                    break;
                                }
                                it2 = arrayList3.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (((dzx) it2.next()).b == czx.FAILED) {
                                            iu0Var = iu0.Failed;
                                            break;
                                        }
                                    } else {
                                        iu0Var = iu0.PartiallyFailed;
                                        break;
                                    }
                                }
                            }
                        }
                    } else if (((dzx) it4.next()).b == czx.ABORTED) {
                        iu0Var = iu0.Interrupted;
                    }
                }
            }
        } else {
            iu0Var = iu0.Skipped;
        }
        iu0 iu0Var2 = iu0Var;
        Long l = ezxVar.c;
        Iterator it5 = list2.iterator();
        long jLongValue = 0;
        while (it5.hasNext()) {
            Long l2 = ((dzx) it5.next()).c;
            jLongValue += l2 != null ? l2.longValue() : 0L;
        }
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList));
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            arrayList4.add(((dzx) it6.next()).a.getTaskName());
        }
        long size = arrayList.size();
        ArrayList arrayList5 = new ArrayList();
        for (dzx dzxVar : arrayList) {
            oz4.w(arrayList5, CollectionsKt.s0(iz4.k(dzxVar.d), dzxVar.e));
        }
        long size2 = list.size();
        List list3 = list;
        ArrayList arrayList6 = new ArrayList(jz4.q(10, list3));
        Iterator it7 = list3.iterator();
        while (it7.hasNext()) {
            arrayList6.add(((dzx) it7.next()).a.getTaskName());
        }
        hz0VarL.b(new jyx(Long.valueOf(jLongValue), kd0Var, string, taskName, arrayList4, Long.valueOf(size), arrayList5, iu0Var2, qn0Var, arrayList6, Long.valueOf(size2), Long.valueOf(j), l, analyticsValue));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q(List list) throws Exception {
        qgn ehnVar;
        qgn qgnVarZ;
        byte b = 0;
        aaz aazVarH = wyx.h(this.y.getAndSet(false));
        ofy ofyVar = this.p;
        ofyVar.f(aazVarH);
        try {
            laz lazVar = new laz(ofyVar, aazVarH);
            wyx.n(lazVar, list, this.b.k.p());
            List<v63> list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            for (v63 v63Var : list2) {
                if (v63Var instanceof xnk) {
                    Object objS = o41.S(this.u, new mtv((Object) this, v63Var, (Continuation) null, (byte) 28));
                    qgnVarZ = objS instanceof m5e ? ((m5e) objS).b() : new we5(objS, b);
                } else {
                    qgnVarZ = v63Var.z(lazVar);
                }
                arrayList.add(qgnVarZ);
            }
            vf3 vf3VarT = qgn.t(arrayList);
            c66 c66Var = cn1.c;
            int i = egd.b;
            cn1.u0(i, LinkHeader.Rel.Prefetch);
            if (vf3VarT instanceof utu) {
                Object objCall = ((utu) vf3VarT).call();
                ehnVar = objCall == null ? whn.b : new be5(objCall, c66Var, (byte) 2);
            } else {
                ehnVar = new ehn(vf3VarT, i, tta.BOUNDARY);
            }
            jq6.o0(new qin(ehnVar, new s3x(new lqw(this, lazVar), (byte) 11), (byte) 1), wyx.c());
            wyx.a(lazVar, this.l.b());
            ofyVar.c(aazVarH);
            ((duy) this.m).getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.z.g(new uyx(jCurrentTimeMillis, jCurrentTimeMillis, true));
        } catch (Exception e) {
            ofyVar.e(aazVarH);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x015f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0146  */
    /* JADX WARN: Code duplicated, block: B:73:0x014a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0189  */
    /* JADX WARN: Code duplicated, block: B:91:0x018d  */
    public final void r(p2y p2yVar, List list) {
        boolean z;
        Throwable th;
        Exception exc;
        kd0 kd0Var;
        Throwable th2;
        long andResetTotal;
        kd0 kd0Var2;
        qn0 qn0VarC;
        ezx ezxVarC;
        ofy ofyVar;
        kd0 kd0Var3;
        synchronized (A) {
            if (B) {
                wyx.m(this.p);
                return;
            }
            B = true;
            Unit unit = Unit.a;
            this.v.reset();
            try {
                wyx.j(this.p, p2yVar);
                fzx fzxVar = this.l;
                List list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    try {
                        arrayList.add(((v63) it.next()).x());
                    } catch (Exception e) {
                        exc = e;
                        z = false;
                        try {
                            try {
                                wyx.f(this.p, exc);
                                u();
                                synchronized (A) {
                                    B = z;
                                    Unit unit2 = Unit.a;
                                    wyx.b(this.p);
                                    ofyVar = this.p;
                                    ezxVarC = this.l.c();
                                    qn0VarC = this.s.m().c();
                                    if (this.t.b().isAtLeast(k7i.STARTED)) {
                                        kd0Var3 = kd0.Foreground;
                                    } else {
                                        kd0Var3 = kd0.Background;
                                    }
                                    kd0Var2 = kd0Var3;
                                    andResetTotal = this.v.getAndResetTotal();
                                    this.p(ofyVar, p2yVar, ezxVarC, qn0VarC, kd0Var2, andResetTotal);
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                th = th2;
                                synchronized (A) {
                                    B = z;
                                    Unit unit3 = Unit.a;
                                }
                                wyx.b(this.p);
                                ofy ofyVar2 = this.p;
                                ezx ezxVarC2 = this.l.c();
                                qn0 qn0VarC2 = this.s.m().c();
                                if (this.t.b().isAtLeast(k7i.STARTED)) {
                                    kd0Var = kd0.Foreground;
                                } else {
                                    kd0Var = kd0.Background;
                                }
                                this.p(ofyVar2, p2yVar, ezxVarC2, qn0VarC2, kd0Var, this.v.getAndResetTotal());
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        this = this;
                        z = false;
                        p2yVar = p2yVar;
                        synchronized (A) {
                            B = z;
                            Unit unit4 = Unit.a;
                            wyx.b(this.p);
                            ofy ofyVar3 = this.p;
                            ezx ezxVarC3 = this.l.c();
                            qn0 qn0VarC3 = this.s.m().c();
                            if (this.t.b().isAtLeast(k7i.STARTED)) {
                                kd0Var = kd0.Foreground;
                            } else {
                                kd0Var = kd0.Background;
                            }
                            this.p(ofyVar3, p2yVar, ezxVarC3, qn0VarC3, kd0Var, this.v.getAndResetTotal());
                            throw th;
                        }
                    }
                }
                fzxVar.e(arrayList);
                try {
                    if (!this.b.k.t()) {
                        bzx bzxVar = bzx.NOT_AUTHENTICATED;
                        this.l.d(bzxVar);
                        wyx.g(this.p, bzxVar);
                        u();
                    } else if (!this.o.isConnected()) {
                        bzx bzxVar2 = bzx.NOT_CONNECTED;
                        this.l.d(bzxVar2);
                        wyx.g(this.p, bzxVar2);
                        u();
                    } else if (this.n.a().a()) {
                        bzx bzxVar3 = bzx.NETWORK_CONSTRAINED;
                        this.l.d(bzxVar3);
                        wyx.g(this.p, bzxVar3);
                        u();
                    } else {
                        q(list);
                    }
                    synchronized (A) {
                        B = false;
                        Unit unit5 = Unit.a;
                    }
                    wyx.b(this.p);
                    ofyVar = this.p;
                    ezxVarC = this.l.c();
                    qn0VarC = this.s.m().c();
                    kd0Var2 = this.t.b().isAtLeast(k7i.STARTED) ? kd0.Foreground : kd0.Background;
                    andResetTotal = this.v.getAndResetTotal();
                    this = this;
                    p2yVar = p2yVar;
                } catch (Exception e2) {
                    z = false;
                    exc = e2;
                    wyx.f(this.p, exc);
                    u();
                    synchronized (A) {
                        B = z;
                        Unit unit6 = Unit.a;
                    }
                    wyx.b(this.p);
                    ofyVar = this.p;
                    ezxVarC = this.l.c();
                    qn0VarC = this.s.m().c();
                    if (this.t.b().isAtLeast(k7i.STARTED)) {
                        kd0Var3 = kd0.Foreground;
                    } else {
                        kd0Var3 = kd0.Background;
                    }
                    kd0Var2 = kd0Var3;
                    andResetTotal = this.v.getAndResetTotal();
                } catch (Throwable th6) {
                    th2 = th6;
                    this = this;
                    z = false;
                    p2yVar = p2yVar;
                    th = th2;
                    synchronized (A) {
                        B = z;
                        Unit unit7 = Unit.a;
                        wyx.b(this.p);
                        ofy ofyVar4 = this.p;
                        ezx ezxVarC4 = this.l.c();
                        qn0 qn0VarC4 = this.s.m().c();
                        if (this.t.b().isAtLeast(k7i.STARTED)) {
                            kd0Var = kd0.Foreground;
                        } else {
                            kd0Var = kd0.Background;
                        }
                        this.p(ofyVar4, p2yVar, ezxVarC4, qn0VarC4, kd0Var, this.v.getAndResetTotal());
                        throw th;
                    }
                }
            } catch (Exception e3) {
                z = false;
                exc = e3;
            } catch (Throwable th7) {
                this = this;
                z = false;
                p2yVar = p2yVar;
                th = th7;
            }
            this.p(ofyVar, p2yVar, ezxVarC, qn0VarC, kd0Var2, andResetTotal);
        }
    }

    public final void s(p2y p2yVar) {
        p2yVar.getClass();
        wyx.k(this.p);
        new de5(new tyx(this, p2yVar, (byte) 0), (byte) 2).k(tvu.a).i(wyx.l());
    }

    public final de5 t(p2y p2yVar) {
        p2yVar.getClass();
        return new de5(new tyx(this, p2yVar, (byte) 1), (byte) 2);
    }

    public final void u() {
        v93 v93Var = this.z;
        uyx uyxVar = (uyx) v93Var.s();
        long j = uyxVar != null ? uyxVar.a : 0L;
        ((duy) this.m).getClass();
        v93Var.g(new uyx(j, System.currentTimeMillis(), false));
    }
}
