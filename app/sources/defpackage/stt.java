package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lstt;", "Lbl20;", "g38", "ntt", "reviews-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class stt extends bl20 {
    public final sb60 c;
    public final jmt d;
    public final s9 e;
    public final lbd f;
    public final tqt g;
    public final wr10 h;
    public final s0o i;
    public final roe j;
    public final tq1 k;
    public final bkt l;
    public final long m;
    public final e6x n;
    public final g1s o;
    public final ycd p;
    public final g1s q;
    public final e1s r;

    public stt(spu spuVar, sb60 sb60Var, ecf ecfVar, xst xstVar, jmt jmtVar, s9 s9Var, lbd lbdVar, tqt tqtVar, wr10 wr10Var, s0o s0oVar, roe roeVar, tq1 tq1Var, bkt bktVar) {
        spuVar.getClass();
        sb60Var.getClass();
        g1s g1sVar = (g1s) sb60Var.f;
        g1s g1sVar2 = (g1s) sb60Var.h;
        xstVar.getClass();
        jmtVar.getClass();
        s9Var.getClass();
        tqtVar.getClass();
        wr10Var.getClass();
        s0oVar.getClass();
        roeVar.getClass();
        bktVar.getClass();
        this.c = sb60Var;
        this.d = jmtVar;
        this.e = s9Var;
        this.f = lbdVar;
        this.g = tqtVar;
        this.h = wr10Var;
        this.i = s0oVar;
        this.j = roeVar;
        this.k = tq1Var;
        this.l = bktVar;
        Object objH = spuVar.b.h("KEY_TRAIL_REMOTE_ID");
        if (objH == null) {
            k530.f("Required value was null.");
            throw null;
        }
        long jLongValue = ((Number) objH).longValue();
        this.m = jLongValue;
        e6x e6xVarO = al6.O(new uot(new apy("")));
        this.n = e6xVarO;
        this.o = oo3.s(e6xVarO);
        ycd ycdVarV = j740.v(new rwj(g1sVar2, (byte) 29));
        this.p = ycdVarV;
        Continuation continuation = null;
        this.q = oo3.U(j740.v(new nfd(g1sVar, ycdVarV, new v61(3, continuation, (byte) 17))), a930.G(this), i5w.a, Boolean.FALSE);
        long jB6 = B6();
        b7j b7jVar = ((gtt) xstVar).e;
        this.r = nw4.r(j740.v(ued.c(j740.v(ut3.g0(g1sVar, g1sVar2, j740.v(new l6j(b7jVar.a.k(jB6, jLongValue), b7jVar, (byte) 0)), new hx1(this, continuation, (byte) 6))), new e0o(ecfVar, xstVar, this, continuation, (byte) 1))), a930.G(this));
    }

    public final long B6() {
        return ((Number) this.e.a(new fmt((byte) 4))).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0179 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v7, types: [ckt, ert, j4h, wf9, wzs] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final Object C6(List list, wzs wzsVar, j4h j4hVar, ert ertVar, boolean z, wf9 wf9Var, boolean z2, ckt cktVar, yk6 yk6Var) {
        ptt pttVar;
        int i;
        Object next;
        int i2;
        ?? r4;
        wzs wzsVar2;
        j4h j4hVar2;
        ert ertVar2;
        boolean z3;
        boolean z4;
        ckt cktVar2;
        wf9 wf9Var2;
        ckt cktVar3;
        long j;
        Long l;
        boolean z5;
        j4h j4hVar3;
        wf9 wf9Var3;
        ckt cktVar4;
        Object obj;
        boolean z6;
        boolean z7;
        bot botVar;
        vq10 vq10Var;
        Object objC;
        ?? r5;
        if (yk6Var instanceof ptt) {
            pttVar = (ptt) yk6Var;
            int i3 = pttVar.r;
            if ((i3 & Level.ALL_INT) != 0) {
                pttVar.r = i3 - Level.ALL_INT;
            } else {
                pttVar = new ptt(this, yk6Var);
            }
        } else {
            pttVar = new ptt(this, yk6Var);
        }
        Object obj2 = pttVar.p;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = pttVar.r;
        vo6 vo6Var2 = vo6Var;
        jmt jmtVar = this.d;
        if (i4 == 0) {
            hzg.W(obj2);
            i = (list.isEmpty() || (vq10Var = wzsVar.b.m) == null || vq10Var.a != B6()) ? 0 : 1;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                het hetVar = (het) next;
                if (i != 0 && (botVar = hetVar.b) != null && botVar.a == wzsVar.a) {
                    break;
                }
            }
            het hetVar2 = (het) next;
            if (hetVar2 != null) {
                long jB6 = B6();
                if (cktVar == null) {
                    rrt rrtVar = wzsVar.b.u;
                    cktVar3 = rrtVar != null ? new ckt(rrtVar, 2) : null;
                } else {
                    cktVar3 = cktVar;
                }
                pttVar.h = wzsVar;
                pttVar.i = j4hVar;
                pttVar.j = ertVar;
                pttVar.k = wf9Var;
                pttVar.l = cktVar;
                pttVar.m = z;
                pttVar.n = z2;
                pttVar.o = i;
                pttVar.r = 1;
                jmtVar.getClass();
                vgt vgtVar = hetVar2.c;
                Long l2 = new Long(hetVar2.a);
                bot botVar2 = hetVar2.b;
                if (botVar2 != null) {
                    j = jB6;
                    l = new Long(botVar2.a);
                    i2 = 2;
                    z5 = false;
                } else {
                    j = jB6;
                    l = null;
                    i2 = 2;
                    z5 = false;
                }
                Object objC2 = jmtVar.c(vgtVar, j, l2, l, j4hVar, ertVar, z, wf9Var, z2, cktVar3, pttVar);
                if (objC2 != vo6Var2) {
                    wzsVar2 = wzsVar;
                    j4hVar3 = j4hVar;
                    ertVar2 = ertVar;
                    wf9Var3 = wf9Var;
                    cktVar4 = cktVar;
                    obj = objC2;
                    z6 = z;
                    z7 = z2;
                    r5 = z5;
                }
            } else {
                vo6Var2 = vo6Var2;
                i2 = 2;
                jmtVar = jmtVar;
                pttVar = pttVar;
                r4 = 0;
                wzsVar2 = wzsVar;
                j4hVar2 = j4hVar;
                ertVar2 = ertVar;
                z3 = z;
                z4 = z2;
                cktVar2 = cktVar;
                wf9Var2 = wf9Var;
                long jB7 = B6();
                pttVar.h = r4;
                pttVar.i = r4;
                pttVar.j = r4;
                pttVar.k = r4;
                pttVar.l = r4;
                pttVar.m = z3;
                pttVar.n = z4;
                pttVar.o = i;
                pttVar.r = i2;
                jmtVar.getClass();
                objC = jmtVar.c(wzsVar2.b, jB7, null, new Long(wzsVar2.a), j4hVar2, ertVar2, z3, wf9Var2, z4, cktVar2, pttVar);
                if (objC != vo6Var2) {
                    return objC;
                }
            }
            return vo6Var2;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                hzg.W(obj2);
                return obj2;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i5 = pttVar.o;
        z7 = pttVar.n;
        z6 = pttVar.m;
        cktVar4 = pttVar.l;
        wf9Var3 = pttVar.k;
        ertVar2 = pttVar.j;
        j4hVar3 = pttVar.i;
        wzsVar2 = pttVar.h;
        hzg.W(obj2);
        i = i5;
        i2 = 2;
        obj = obj2;
        vo6Var2 = vo6Var2;
        r5 = 0;
        ykt yktVar = (ykt) obj;
        if (yktVar != null) {
            return yktVar;
        }
        z4 = z7;
        cktVar2 = cktVar4;
        wf9Var2 = wf9Var3;
        j4hVar2 = j4hVar3;
        z3 = z6;
        r4 = r5;
        long jB8 = B6();
        pttVar.h = r4;
        pttVar.i = r4;
        pttVar.j = r4;
        pttVar.k = r4;
        pttVar.l = r4;
        pttVar.m = z3;
        pttVar.n = z4;
        pttVar.o = i;
        pttVar.r = i2;
        jmtVar.getClass();
        objC = jmtVar.c(wzsVar2.b, jB8, null, new Long(wzsVar2.a), j4hVar2, ertVar2, z3, wf9Var2, z4, cktVar2, pttVar);
        if (objC != vo6Var2) {
            return vo6Var2;
        }
        return objC;
    }
}
