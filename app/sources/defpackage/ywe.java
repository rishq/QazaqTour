package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ywe {
    public final oy20 a;
    public final haj b;
    public final yy20 c;
    public final io6 d;

    public ywe(oy20 oy20Var, haj hajVar, yy20 yy20Var, io6 io6Var) {
        oy20Var.getClass();
        hajVar.getClass();
        io6Var.getClass();
        this.a = oy20Var;
        this.b = hajVar;
        this.c = yy20Var;
        this.d = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        if (r11 == r0) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable a(defpackage.yk6 r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof defpackage.xwe
            if (r0 == 0) goto L14
            r0 = r11
            xwe r0 = (defpackage.xwe) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.k = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            xwe r0 = new xwe
            r0.<init>(r10, r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.i
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r6.k
            r2 = 2
            r3 = 1
            r7 = 0
            if (r1 == 0) goto L3b
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2f
            ywe r10 = r6.h
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L8c
            goto L6e
        L2f:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r7
        L35:
            ywe r10 = r6.h
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L8c
            goto L53
        L3b:
            defpackage.hzg.W(r11)
            ect r11 = defpackage.gct.c     // Catch: java.lang.Throwable -> L8c
            haj r11 = r10.b     // Catch: java.lang.Throwable -> L8c
            io6 r1 = r10.d     // Catch: java.lang.Throwable -> L8c
            ycd r11 = r11.a(r1)     // Catch: java.lang.Throwable -> L8c
            r6.h = r10     // Catch: java.lang.Throwable -> L8c
            r6.k = r3     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r11 = defpackage.cn3.O(r11, r6)     // Catch: java.lang.Throwable -> L8c
            if (r11 != r0) goto L53
            goto L6d
        L53:
            android.location.Location r11 = (android.location.Location) r11     // Catch: java.lang.Throwable -> L8c
            if (r11 == 0) goto L89
            oy20 r1 = r10.a     // Catch: java.lang.Throwable -> L8c
            r4 = r2
            double r2 = r11.getLatitude()     // Catch: java.lang.Throwable -> L8c
            double r8 = r11.getLongitude()     // Catch: java.lang.Throwable -> L8c
            r6.h = r10     // Catch: java.lang.Throwable -> L8c
            r6.k = r4     // Catch: java.lang.Throwable -> L8c
            r4 = r8
            java.lang.Object r11 = r1.a(r2, r4, r6)     // Catch: java.lang.Throwable -> L8c
            if (r11 != r0) goto L6e
        L6d:
            return r0
        L6e:
            e58 r11 = (defpackage.e58) r11     // Catch: java.lang.Throwable -> L8c
            if (r11 == 0) goto L89
            yy20 r10 = r10.c     // Catch: java.lang.Throwable -> L8c
            ee10 r10 = r10.a(r11)     // Catch: java.lang.Throwable -> L8c
            java.util.List r10 = r10.a()     // Catch: java.lang.Throwable -> L8c
            r11 = 0
            java.lang.Object r10 = kotlin.collections.CollectionsKt.W(r11, r10)     // Catch: java.lang.Throwable -> L8c
            d58 r10 = (defpackage.d58) r10     // Catch: java.lang.Throwable -> L8c
            if (r10 == 0) goto L89
            java.time.ZonedDateTime r7 = r10.a()     // Catch: java.lang.Throwable -> L8c
        L89:
            ect r10 = defpackage.gct.c     // Catch: java.lang.Throwable -> L8c
            goto L95
        L8c:
            r0 = move-exception
            r10 = r0
            ect r11 = defpackage.gct.c
            fct r7 = new fct
            r7.<init>(r10)
        L95:
            java.lang.Throwable r10 = defpackage.gct.b(r7)
            if (r10 != 0) goto Lad
            java.time.ZonedDateTime r7 = (java.time.ZonedDateTime) r7
            if (r7 == 0) goto La0
            goto Lb2
        La0:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "No sunset time available"
            r10.<init>(r11)
            fct r7 = new fct
            r7.<init>(r10)
            goto Lb2
        Lad:
            fct r7 = new fct
            r7.<init>(r10)
        Lb2:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ywe.a(yk6):java.io.Serializable");
    }
}
