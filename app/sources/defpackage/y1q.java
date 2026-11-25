package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y1q {
    public final j5l a;
    public final tvt b;
    public final m4w c;
    public final e1s d;

    public y1q(j5l j5lVar, tvt tvtVar) {
        tvtVar.getClass();
        this.a = j5lVar;
        this.b = tvtVar;
        m4w m4wVarC = cn1.c(1, 0, null, 6);
        this.c = m4wVarC;
        this.d = oo3.r(m4wVarC);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0090, code lost:
    
        if (r6.emit(r12, r3) == r4) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        if (r6.emit(r12, r3) == r4) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r13, long r15, defpackage.yk6 r17) {
        /*
            r12 = this;
            r0 = r15
            r2 = r17
            boolean r3 = r2 instanceof defpackage.n1q
            if (r3 == 0) goto L16
            r3 = r2
            n1q r3 = (defpackage.n1q) r3
            int r4 = r3.l
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L16
            int r4 = r4 - r5
            r3.l = r4
            goto L1b
        L16:
            n1q r3 = new n1q
            r3.<init>(r12, r2)
        L1b:
            java.lang.Object r2 = r3.j
            vo6 r4 = defpackage.vo6.COROUTINE_SUSPENDED
            int r5 = r3.l
            m4w r6 = r12.c
            r7 = 4
            r8 = 3
            r9 = 2
            r10 = 1
            if (r5 == 0) goto L52
            if (r5 == r10) goto L46
            if (r5 == r9) goto L3e
            if (r5 == r8) goto L39
            if (r5 != r7) goto L32
            goto L39
        L32:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r12)
            r12 = 0
            return r12
        L39:
            defpackage.hzg.W(r2)
            goto Laa
        L3e:
            long r0 = r3.i
            long r9 = r3.h
            defpackage.hzg.W(r2)
            goto L81
        L46:
            long r0 = r3.i
            long r10 = r3.h
            defpackage.hzg.W(r2)
            gct r2 = (defpackage.gct) r2
            java.lang.Object r2 = r2.b
            goto L65
        L52:
            defpackage.hzg.W(r2)
            r3.h = r13
            r3.i = r0
            r3.l = r10
            j5l r2 = r12.a
            java.lang.Object r2 = r2.b(r0, r3)
            if (r2 != r4) goto L64
            goto La9
        L64:
            r10 = r13
        L65:
            java.lang.Throwable r5 = defpackage.gct.b(r2)
            if (r5 != 0) goto L93
            kotlin.Unit r2 = (kotlin.Unit) r2
            r3.h = r10
            r3.i = r0
            r3.l = r9
            tvt r12 = r12.b
            r15 = r0
            r17 = r3
            r13 = r10
            java.lang.Object r12 = r12.d(r13, r15, r17)
            r9 = r13
            if (r12 != r4) goto L81
            goto La9
        L81:
            r0q r12 = new r0q
            r12.<init>(r9, r0)
            r3.h = r9
            r3.i = r0
            r3.l = r8
            java.lang.Object r12 = r6.emit(r12, r3)
            if (r12 != r4) goto Laa
            goto La9
        L93:
            r9 = r10
            q0q r12 = new q0q
            r15 = r0
            r17 = r5
            r13 = r9
            r12.<init>(r13, r15, r17)
            r3.h = r9
            r3.i = r0
            r3.l = r7
            java.lang.Object r12 = r6.emit(r12, r3)
            if (r12 != r4) goto Laa
        La9:
            return r4
        Laa:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y1q.a(long, long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0079 A[PHI: r10 r11
  0x0079: PHI (r10v4 java.lang.Object) = (r10v3 java.lang.Object), (r10v3 java.lang.Object), (r10v6 java.lang.Object) binds: [B:23:0x005e, B:25:0x0076, B:17:0x0038] A[DONT_GENERATE, DONT_INLINE]
  0x0079: PHI (r11v2 j0q) = (r11v1 j0q), (r11v1 j0q), (r11v6 j0q) binds: [B:23:0x005e, B:25:0x0076, B:17:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(j0q j0qVar, yk6 yk6Var) {
        o1q o1qVar;
        Object objC;
        Throwable thB;
        s0q s0qVar;
        if (yk6Var instanceof o1q) {
            o1qVar = (o1q) yk6Var;
            int i = o1qVar.l;
            if ((i & Level.ALL_INT) != 0) {
                o1qVar.l = i - Level.ALL_INT;
            } else {
                o1qVar = new o1q(this, yk6Var);
            }
        } else {
            o1qVar = new o1q(this, yk6Var);
        }
        Object obj = o1qVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = o1qVar.l;
        m4w m4wVar = this.c;
        if (i2 == 0) {
            hzg.W(obj);
            o1qVar.h = j0qVar;
            o1qVar.l = 1;
            objC = this.a.c(j0qVar, o1qVar);
            if (objC != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            j0qVar = o1qVar.h;
            hzg.W(obj);
            objC = ((gct) obj).b;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Object obj2 = o1qVar.i;
                hzg.W(obj);
                return obj2;
            }
            objC = o1qVar.i;
            j0qVar = o1qVar.h;
            hzg.W(obj);
        }
        thB = gct.b(objC);
        if (thB != null) {
            s0qVar = new s0q(j0qVar.c, j0qVar.b, thB);
            o1qVar.h = null;
            o1qVar.i = objC;
            o1qVar.l = 3;
            if (m4wVar.emit(s0qVar, o1qVar) == vo6Var) {
                return vo6Var;
            }
        }
        return objC;
        ect ectVar = gct.c;
        if (objC instanceof fct) {
            thB = gct.b(objC);
            if (thB != null) {
                s0qVar = new s0q(j0qVar.c, j0qVar.b, thB);
                o1qVar.h = null;
                o1qVar.i = objC;
                o1qVar.l = 3;
                if (m4wVar.emit(s0qVar, o1qVar) == vo6Var) {
                }
            }
            return objC;
        }
        t0q t0qVar = new t0q(j0qVar.c, j0qVar.b);
        o1qVar.h = j0qVar;
        o1qVar.i = objC;
        o1qVar.l = 2;
        if (m4wVar.emit(t0qVar, o1qVar) != vo6Var) {
            thB = gct.b(objC);
            if (thB != null) {
                s0qVar = new s0q(j0qVar.c, j0qVar.b, thB);
                o1qVar.h = null;
                o1qVar.i = objC;
                o1qVar.l = 3;
                if (m4wVar.emit(s0qVar, o1qVar) == vo6Var) {
                }
            }
            return objC;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
    
        if (r8.e(r9, r11, r0) == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
    
        r8 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009e, code lost:
    
        if (r8.b(r9, r0) == r1) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(long r9, defpackage.yk6 r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.p1q
            if (r0 == 0) goto L13
            r0 = r11
            p1q r0 = (defpackage.p1q) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            p1q r0 = new p1q
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L42
            if (r2 == r5) goto L38
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            goto L31
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r6
        L31:
            kotlin.Pair r8 = r0.i
            defpackage.hzg.W(r11)
            goto La1
        L38:
            long r9 = r0.h
            defpackage.hzg.W(r11)
            gct r11 = (defpackage.gct) r11
            java.lang.Object r11 = r11.b
            goto L52
        L42:
            defpackage.hzg.W(r11)
            r0.h = r9
            r0.l = r5
            j5l r11 = r8.a
            java.lang.Object r11 = r11.d(r9, r0)
            if (r11 != r1) goto L52
            goto La0
        L52:
            ect r2 = defpackage.gct.c
            boolean r2 = r11 instanceof defpackage.fct
            if (r2 != 0) goto Lab
            java.util.List r11 = (java.util.List) r11
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
        L60:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L7c
            java.lang.Object r2 = r11.next()
            id00 r2 = (defpackage.id00) r2
            fd00 r5 = defpackage.f6j.H(r2)
            if (r5 == 0) goto L78
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r2, r5)
            goto L79
        L78:
            r7 = r6
        L79:
            if (r7 == 0) goto L60
            goto L7d
        L7c:
            r7 = r6
        L7d:
            tvt r8 = r8.b
            if (r7 == 0) goto L94
            java.lang.Object r11 = r7.b
            id00 r11 = (defpackage.id00) r11
            r0.i = r7
            r0.h = r9
            r0.l = r4
            java.lang.Object r8 = r8.e(r9, r11, r0)
            if (r8 != r1) goto L92
            goto La0
        L92:
            r8 = r7
            goto La1
        L94:
            r0.i = r7
            r0.h = r9
            r0.l = r3
            java.lang.Object r8 = r8.b(r9, r0)
            if (r8 != r1) goto L92
        La0:
            return r1
        La1:
            if (r8 == 0) goto La8
            java.lang.Object r8 = r8.c
            r6 = r8
            fd00 r6 = (defpackage.fd00) r6
        La8:
            ect r8 = defpackage.gct.c
            return r6
        Lab:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y1q.c(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(long j, yk6 yk6Var) {
        q1q q1qVar;
        Object objC;
        if (yk6Var instanceof q1q) {
            q1qVar = (q1q) yk6Var;
            int i = q1qVar.j;
            if ((i & Level.ALL_INT) != 0) {
                q1qVar.j = i - Level.ALL_INT;
            } else {
                q1qVar = new q1q(this, yk6Var);
            }
        } else {
            q1qVar = new q1q(this, yk6Var);
        }
        Object obj = q1qVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = q1qVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            q1qVar.j = 1;
            objC = c(j, q1qVar);
            if (objC == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objC = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        if (objC instanceof fct) {
            return objC;
        }
        fd00 fd00Var = (fd00) objC;
        List list = fd00Var != null ? fd00Var.n : null;
        return list == null ? y9a.b : list;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(long j, Continuation continuation) {
        v1q v1qVar;
        if (continuation instanceof v1q) {
            v1qVar = (v1q) continuation;
            int i = v1qVar.j;
            if ((i & Level.ALL_INT) != 0) {
                v1qVar.j = i - Level.ALL_INT;
            } else {
                v1qVar = new v1q(this, continuation);
            }
        } else {
            v1qVar = new v1q(this, continuation);
        }
        Object obj = v1qVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = v1qVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            v1qVar.j = 1;
            if (c(j, v1qVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            Object obj3 = ((gct) obj).b;
        }
        return Unit.a;
    }
}
