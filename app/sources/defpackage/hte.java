package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hte implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ ote d;

    public /* synthetic */ hte(add addVar, ote oteVar, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = oteVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (r2.emit(r10, r0) == r11) goto L22;
     */
    @Override // defpackage.add
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            byte r0 = r9.b
            ote r1 = r9.d
            add r2 = r9.c
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = 1
            r6 = 0
            switch(r0) {
                case 0: goto L6c;
                default: goto Lf;
            }
        Lf:
            boolean r0 = r11 instanceof defpackage.kte
            if (r0 == 0) goto L20
            r0 = r11
            kte r0 = (defpackage.kte) r0
            int r7 = r0.i
            r8 = r7 & r4
            if (r8 == 0) goto L20
            int r7 = r7 - r4
            r0.i = r7
            goto L25
        L20:
            kte r0 = new kte
            r0.<init>(r9, r11)
        L25:
            java.lang.Object r9 = r0.h
            vo6 r11 = defpackage.vo6.COROUTINE_SUSPENDED
            int r4 = r0.i
            r7 = 2
            if (r4 == 0) goto L44
            if (r4 == r5) goto L3a
            if (r4 != r7) goto L36
            defpackage.hzg.W(r9)
            goto L69
        L36:
            defpackage.k530.f(r3)
            goto L6b
        L3a:
            add r2 = r0.j
            defpackage.hzg.W(r9)
            gct r9 = (defpackage.gct) r9
            java.lang.Object r9 = r9.b
            goto L58
        L44:
            defpackage.hzg.W(r9)
            kotlin.Pair r10 = (kotlin.Pair) r10
            java.lang.Object r9 = r10.c
            ess r9 = (defpackage.ess) r9
            r0.j = r2
            r0.i = r5
            java.lang.Object r9 = r1.b(r9, r0)
            if (r9 != r11) goto L58
            goto L67
        L58:
            gct r10 = new gct
            r10.<init>(r9)
            r0.j = r6
            r0.i = r7
            java.lang.Object r9 = r2.emit(r10, r0)
            if (r9 != r11) goto L69
        L67:
            r6 = r11
            goto L6b
        L69:
            kotlin.Unit r6 = kotlin.Unit.a
        L6b:
            return r6
        L6c:
            boolean r0 = r11 instanceof defpackage.gte
            if (r0 == 0) goto L7d
            r0 = r11
            gte r0 = (defpackage.gte) r0
            int r7 = r0.i
            r8 = r7 & r4
            if (r8 == 0) goto L7d
            int r7 = r7 - r4
            r0.i = r7
            goto L82
        L7d:
            gte r0 = new gte
            r0.<init>(r9, r11)
        L82:
            java.lang.Object r9 = r0.h
            vo6 r11 = defpackage.vo6.COROUTINE_SUSPENDED
            int r4 = r0.i
            if (r4 == 0) goto L94
            if (r4 != r5) goto L90
            defpackage.hzg.W(r9)
            goto Lb5
        L90:
            defpackage.k530.f(r3)
            goto Lb7
        L94:
            defpackage.hzg.W(r9)
            sm2 r10 = (defpackage.sm2) r10
            kotlin.Pair r9 = new kotlin.Pair
            s9 r1 = r1.d
            hm2 r1 = r1.a
            ws10 r1 = r1.k
            r1.getClass()
            ess r1 = r1.g()
            r9.<init>(r10, r1)
            r0.i = r5
            java.lang.Object r9 = r2.emit(r9, r0)
            if (r9 != r11) goto Lb5
            r6 = r11
            goto Lb7
        Lb5:
            kotlin.Unit r6 = kotlin.Unit.a
        Lb7:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hte.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
