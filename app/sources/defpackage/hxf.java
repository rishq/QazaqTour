package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hxf extends bl20 {
    public final zt9 c;
    public final g0r d;
    public final hm2 e;
    public final fzq f;
    public final daj g;
    public final io6 h;
    public final sm3 i;
    public final y1x j;
    public final m4w k;
    public final e1s l;

    public hxf(zt9 zt9Var, g0r g0rVar, hm2 hm2Var, fzq fzqVar, daj dajVar, io6 io6Var) {
        g0rVar.getClass();
        hm2Var.getClass();
        dajVar.getClass();
        io6Var.getClass();
        this.c = zt9Var;
        this.d = g0rVar;
        this.e = hm2Var;
        this.f = fzqVar;
        this.g = dajVar;
        this.h = io6Var;
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.i = sm3VarI;
        j740.S(sm3VarI);
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.k = m4wVarC;
        this.l = oo3.r(m4wVarC);
        this.j = ln1.f0(a930.G(this), io6Var, null, new exf(this, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        if (r5.k.emit(defpackage.b0g.a, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B6(defpackage.yk6 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.dxf
            if (r0 == 0) goto L13
            r0 = r6
            dxf r0 = (defpackage.dxf) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            dxf r0 = new dxf
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r6)
            goto L66
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L31:
            defpackage.hzg.W(r6)
            goto L43
        L35:
            defpackage.hzg.W(r6)
            r0.j = r4
            fzq r6 = r5.f
            java.lang.Object r6 = r6.G(r0)
            if (r6 != r1) goto L43
            goto L65
        L43:
            android.location.Location r6 = (android.location.Location) r6
            android.location.Location r2 = defpackage.daj.n
            android.location.Location r2 = defpackage.baj.U()
            boolean r2 = kotlin.jvm.internal.Intrinsics.f(r6, r2)
            if (r2 != 0) goto L59
            daj r5 = r5.g
            r5.d(r6)
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        L59:
            r0.j = r3
            m4w r5 = r5.k
            b0g r6 = defpackage.b0g.a
            java.lang.Object r5 = r5.emit(r6, r0)
            if (r5 != r1) goto L66
        L65:
            return r1
        L66:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hxf.B6(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (r7 == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C6(defpackage.yk6 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.fxf
            if (r0 == 0) goto L13
            r0 = r7
            fxf r0 = (defpackage.fxf) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            fxf r0 = new fxf
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r7)
            goto L6e
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            defpackage.hzg.W(r7)
            goto L55
        L35:
            defpackage.hzg.W(r7)
            hm2 r7 = r6.e
            ws10 r7 = r7.k
            boolean r7 = r7.t()
            if (r7 == 0) goto L78
            g0r r7 = r6.d
            boolean r7 = r7.d()
            if (r7 == 0) goto L78
            r0.j = r5
            zt9 r7 = r6.c
            java.lang.Object r7 = r7.x(r0)
            if (r7 != r1) goto L55
            goto L6d
        L55:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L78
            r0.j = r4
            q1d r7 = new q1d
            r2 = 7
            r7.<init>(r6, r3, r2)
            io6 r6 = r6.h
            java.lang.Object r7 = defpackage.ln1.K0(r6, r7, r0)
            if (r7 != r1) goto L6e
        L6d:
            return r1
        L6e:
            java.lang.Number r7 = (java.lang.Number) r7
            int r6 = r7.intValue()
            r7 = 4
            if (r6 > r7) goto L78
            goto L79
        L78:
            r5 = 0
        L79:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hxf.C6(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        if (r8 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D6(defpackage.yk6 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.gxf
            if (r0 == 0) goto L13
            r0 = r8
            gxf r0 = (defpackage.gxf) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            gxf r0 = new gxf
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L36
            if (r2 == r6) goto L32
            if (r2 != r5) goto L2c
            defpackage.hzg.W(r8)
            goto L67
        L2c:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r3
        L32:
            defpackage.hzg.W(r8)
            goto L56
        L36:
            defpackage.hzg.W(r8)
            hm2 r8 = r7.e
            ws10 r8 = r8.k
            boolean r8 = r8.t()
            if (r8 == 0) goto L71
            g0r r8 = r7.d
            boolean r8 = r8.d()
            if (r8 == 0) goto L71
            r0.j = r6
            y1x r8 = r7.j
            java.lang.Object r8 = r8.w(r0)
            if (r8 != r1) goto L56
            goto L66
        L56:
            r0.j = r5
            q1d r8 = new q1d
            r2 = 7
            r8.<init>(r7, r3, r2)
            io6 r7 = r7.h
            java.lang.Object r8 = defpackage.ln1.K0(r7, r8, r0)
            if (r8 != r1) goto L67
        L66:
            return r1
        L67:
            java.lang.Number r8 = (java.lang.Number) r8
            int r7 = r8.intValue()
            r8 = 4
            if (r7 != r8) goto L71
            r4 = r6
        L71:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hxf.D6(yk6):java.lang.Object");
    }
}
