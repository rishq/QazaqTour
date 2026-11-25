package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d2h {
    public final h2r a;
    public final s9 b;
    public final j6b c;

    public d2h(h2r h2rVar, s9 s9Var, j6b j6bVar, ga6 ga6Var) {
        h2rVar.getClass();
        s9Var.getClass();
        j6bVar.getClass();
        this.a = h2rVar;
        this.b = s9Var;
        this.c = j6bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008e, code lost:
    
        if (r9 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.pee r8, defpackage.yk6 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.c2h
            if (r0 == 0) goto L13
            r0 = r9
            c2h r0 = (defpackage.c2h) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            c2h r0 = new c2h
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L38
            if (r2 == r6) goto L32
            if (r2 != r5) goto L2c
            defpackage.hzg.W(r9)
            goto L91
        L2c:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r3
        L32:
            pee r8 = r0.h
            defpackage.hzg.W(r9)
            goto L4a
        L38:
            defpackage.hzg.W(r9)
            hn2 r9 = defpackage.hn2.h
            r0.h = r8
            r0.k = r6
            j6b r2 = r7.c
            java.lang.Object r9 = r2.f(r9, r0)
            if (r9 != r1) goto L4a
            goto L90
        L4a:
            gn2 r9 = (defpackage.gn2) r9
            int[] r2 = defpackage.a2h.a
            int r9 = r9.ordinal()
            r9 = r2[r9]
            if (r9 == r6) goto L7c
            if (r9 == r5) goto L60
            r7 = 3
            if (r9 != r7) goto L5c
            goto L77
        L5c:
            defpackage.k530.a()
            return r3
        L60:
            s9 r7 = r7.b
            hm2 r7 = r7.a
            ws10 r7 = r7.k
            r7.getClass()
            java.util.List r7 = r7.h()
            java.util.List r7 = (java.util.List) r7
            java.util.ArrayList r7 = defpackage.kf60.R(r7)
            boolean r4 = r7.contains(r8)
        L77:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r4)
            return r7
        L7c:
            z1r r8 = r8.a()
            c2r r8 = r8.getFallbackForControlBehavior()
            r0.h = r3
            r0.k = r5
            h2r r7 = r7.a
            java.lang.Comparable r9 = r7.a(r8, r0)
            if (r9 != r1) goto L91
        L90:
            return r1
        L91:
            wu9 r9 = (defpackage.wu9) r9
            long r7 = r9.b
            vu9 r9 = defpackage.wu9.c
            r9.getClass()
            r0 = 0
            int r7 = defpackage.wu9.c(r7, r0)
            if (r7 <= 0) goto La3
            r4 = r6
        La3:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d2h.a(pee, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(vfe vfeVar, yk6 yk6Var) {
        b2h b2hVar;
        if (yk6Var instanceof b2h) {
            b2hVar = (b2h) yk6Var;
            int i = b2hVar.j;
            if ((i & Level.ALL_INT) != 0) {
                b2hVar.j = i - Level.ALL_INT;
            } else {
                b2hVar = new b2h(this, yk6Var);
            }
        } else {
            b2hVar = new b2h(this, yk6Var);
        }
        Object objA = b2hVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = b2hVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            c2r c2rVarA = vfeVar.a();
            b2hVar.j = 1;
            objA = this.a.a(c2rVarA, b2hVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        long j = ((wu9) objA).b;
        wu9.c.getClass();
        return Boolean.valueOf(wu9.c(j, 0L) > 0);
    }
}
