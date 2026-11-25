package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zuy extends k930 {
    public final sm3 g;
    public final AtomicLong h;
    public final AtomicBoolean i;
    public long j;
    public long k;
    public y1x l;

    public zuy() {
        super((byte) 22);
        this.g = ut3.I(Integer.MAX_VALUE, null, null, 6);
        this.h = new AtomicLong(-1L);
        this.i = new AtomicBoolean(false);
    }

    public static long E(dax daxVar, cax caxVar, long j) {
        Long lP0;
        String strC = ((l91) daxVar).c(caxVar);
        return (strC == null || (lP0 = StringsKt.p0(10, strC)) == null) ? j : lP0.longValue();
    }

    public final Unit B(List list, yk6 yk6Var) {
        if (list.isEmpty()) {
            return Unit.a;
        }
        long j = this.j;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d33 d33Var = (d33) it.next();
            Long l = d33Var.e;
            if (l == null) {
                l = new Long(this.h.get());
            }
            d33Var.e = l;
            Long l2 = d33Var.d;
            if (l2 == null) {
                long j2 = this.j + 1;
                this.j = j2;
                l2 = new Long(j2);
            }
            d33Var.d = l2;
            k();
            g(njq.Destination, g(njq.Enrichment, g(njq.Before, d33Var)));
        }
        if (this.j <= j) {
            return Unit.a;
        }
        Unit unitI = ((l91) k().g()).i(cax.LAST_EVENT_ID, String.valueOf(this.j));
        return unitI == vo6.COROUTINE_SUSPENDED ? unitI : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d3 A[PHI: r14
  0x00d3: PHI (r14v2 d33) = (r14v0 d33), (r14v0 d33), (r14v0 d33), (r14v0 d33), (r14v1 d33), (r14v4 d33), (r14v6 d33) binds: [B:41:0x00a0, B:48:0x00b9, B:46:0x00af, B:28:0x0075, B:38:0x0097, B:53:0x00d0, B:19:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00df, code lost:
    
        if (B(r14, r0) == r1) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C(defpackage.d33 r14, defpackage.yk6 r15) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zuy.C(d33, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
        if (B((java.util.List) r10, r0) == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008a, code lost:
    
        if (C(r9, r0) == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b1, code lost:
    
        if (F(r9, r0) == r1) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D(defpackage.mya r9, defpackage.yk6 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.vuy
            if (r0 == 0) goto L13
            r0 = r10
            vuy r0 = (defpackage.vuy) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            vuy r0 = new vuy
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            java.util.concurrent.atomic.AtomicBoolean r3 = r8.i
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L46
            if (r2 == r7) goto L42
            if (r2 == r6) goto L3e
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L33
            defpackage.hzg.W(r10)
            goto Lb4
        L33:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            r8 = 0
            return r8
        L3a:
            defpackage.hzg.W(r10)
            goto L8d
        L3e:
            defpackage.hzg.W(r10)
            goto L77
        L42:
            defpackage.hzg.W(r10)
            goto L69
        L46:
            defpackage.hzg.W(r10)
            boolean r10 = r9 instanceof defpackage.jya
            if (r10 == 0) goto L7a
            va0 r10 = r8.k()
            boolean r10 = r10.i()
            if (r10 != 0) goto L5a
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L5a:
            jya r9 = (defpackage.jya) r9
            long r9 = r9.a()
            r0.j = r7
            java.lang.Object r10 = r8.I(r9, r0)
            if (r10 != r1) goto L69
            goto Lb3
        L69:
            java.util.List r10 = (java.util.List) r10
            r3.set(r7)
            r0.j = r6
            kotlin.Unit r8 = r8.B(r10, r0)
            if (r8 != r1) goto L77
            goto Lb3
        L77:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L7a:
            boolean r10 = r9 instanceof defpackage.kya
            if (r10 == 0) goto L90
            kya r9 = (defpackage.kya) r9
            d33 r9 = r9.a()
            r0.j = r5
            java.lang.Object r8 = r8.C(r9, r0)
            if (r8 != r1) goto L8d
            goto Lb3
        L8d:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L90:
            boolean r10 = r9 instanceof defpackage.lya
            if (r10 == 0) goto Lb7
            va0 r10 = r8.k()
            boolean r10 = r10.i()
            if (r10 != 0) goto La1
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        La1:
            r10 = 0
            r3.set(r10)
            lya r9 = (defpackage.lya) r9
            long r9 = r9.a()
            r0.j = r4
            kotlin.Unit r8 = r8.F(r9, r0)
            if (r8 != r1) goto Lb4
        Lb3:
            return r1
        Lb4:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        Lb7:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zuy.D(mya, yk6):java.lang.Object");
    }

    public final Unit F(long j, yk6 yk6Var) {
        if (this.h.get() <= -1) {
            return Unit.a;
        }
        this.k = j;
        Unit unitI = ((l91) k().g()).i(cax.LAST_EVENT_TIME, String.valueOf(this.k));
        return unitI == vo6.COROUTINE_SUSPENDED ? unitI : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object G(long j, yk6 yk6Var) {
        wuy wuyVar;
        if (yk6Var instanceof wuy) {
            wuyVar = (wuy) yk6Var;
            int i = wuyVar.k;
            if ((i & Level.ALL_INT) != 0) {
                wuyVar.k = i - Level.ALL_INT;
            } else {
                wuyVar = new wuy(this, yk6Var);
            }
        } else {
            wuyVar = new wuy(this, yk6Var);
        }
        Object obj = wuyVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wuyVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            AtomicLong atomicLong = this.h;
            atomicLong.set(j);
            dax daxVarG = k().g();
            cax caxVar = cax.PREVIOUS_SESSION_ID;
            String strValueOf = String.valueOf(atomicLong.get());
            wuyVar.h = j;
            wuyVar.k = 1;
            if (((l91) daxVarG).i(caxVar, strValueOf) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = wuyVar.h;
            hzg.W(obj);
        }
        k().j(j);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object H(long j, yk6 yk6Var) {
        xuy xuyVar;
        boolean zC;
        List list;
        List list2;
        boolean z;
        long j2 = j;
        if (yk6Var instanceof xuy) {
            xuyVar = (xuy) yk6Var;
            int i = xuyVar.m;
            if ((i & Level.ALL_INT) != 0) {
                xuyVar.m = i - Level.ALL_INT;
            } else {
                xuyVar = new xuy(this, yk6Var);
            }
        } else {
            xuyVar = new xuy(this, yk6Var);
        }
        Object obj = xuyVar.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = xuyVar.m;
        AtomicLong atomicLong = this.h;
        if (i2 != 0) {
            if (i2 == 1) {
                boolean z2 = xuyVar.j;
                long j3 = xuyVar.h;
                List list3 = xuyVar.i;
                hzg.W(obj);
                zC = z2;
                list = list3;
                j2 = j3;
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = xuyVar.j;
                j2 = xuyVar.h;
                List list4 = xuyVar.i;
                hzg.W(obj);
                list2 = list4;
            }
            if (z) {
                d33 d33Var = new d33();
                d33Var.N = "session_start";
                d33Var.c = new Long(j2);
                d33Var.e = new Long(atomicLong.get());
                list2.add(d33Var);
            }
            return list2;
        }
        ArrayList arrayListY = rr4.y(obj);
        va0 va0VarK = k();
        if (!(va0VarK instanceof va0)) {
            va0VarK = null;
        }
        if (va0VarK == null) {
            return y9a.b;
        }
        n640 n640Var = va0VarK.v;
        if (n640Var == null) {
            Intrinsics.l("autocaptureManager");
            throw null;
        }
        zC = ((xv2) n640Var.x().b.getValue()).c();
        if (zC && atomicLong.get() > -1) {
            d33 d33Var2 = new d33();
            d33Var2.N = "session_end";
            d33Var2.c = this.k > 0 ? new Long(this.k) : null;
            d33Var2.e = new Long(atomicLong.get());
            arrayListY.add(d33Var2);
        }
        xuyVar.i = arrayListY;
        xuyVar.h = j2;
        xuyVar.j = zC;
        xuyVar.m = 1;
        list = arrayListY;
        if (G(j2, xuyVar) != obj2) {
        }
        return obj2;
        xuyVar.i = list;
        xuyVar.h = j2;
        xuyVar.j = zC;
        xuyVar.m = 2;
        if (F(j2, xuyVar) != obj2) {
            list2 = list;
            z = zC;
            if (z) {
                d33 d33Var3 = new d33();
                d33Var3.N = "session_start";
                d33Var3.c = new Long(j2);
                d33Var3.e = new Long(atomicLong.get());
                list2.add(d33Var3);
            }
            return list2;
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        if (F(r10, r0) == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object I(long r10, defpackage.yk6 r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.yuy
            if (r0 == 0) goto L13
            r0 = r12
            yuy r0 = (defpackage.yuy) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            yuy r0 = new yuy
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r12)
            return r12
        L2a:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            r9 = 0
            return r9
        L31:
            defpackage.hzg.W(r12)
            goto L68
        L35:
            defpackage.hzg.W(r12)
            r9.k()
            java.util.concurrent.atomic.AtomicLong r12 = r9.h
            long r5 = r12.get()
            r7 = -1
            int r12 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r12 <= 0) goto L6b
            java.util.concurrent.atomic.AtomicBoolean r12 = r9.i
            boolean r12 = r12.get()
            if (r12 != 0) goto L5f
            va0 r12 = r9.k()
            jt5 r12 = r12.a
            long r5 = r12.k
            long r7 = r9.k
            long r7 = r10 - r7
            int r12 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r12 >= 0) goto L6b
        L5f:
            r0.j = r4
            kotlin.Unit r9 = r9.F(r10, r0)
            if (r9 != r1) goto L68
            goto L73
        L68:
            y9a r9 = defpackage.y9a.b
            return r9
        L6b:
            r0.j = r3
            java.lang.Object r9 = r9.H(r10, r0)
            if (r9 != r1) goto L74
        L73:
            return r1
        L74:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zuy.I(long, yk6):java.lang.Object");
    }
}
