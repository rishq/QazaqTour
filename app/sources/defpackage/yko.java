package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yko {
    public static final long c;
    public static final /* synthetic */ int d = 0;
    public final m7k a;
    public final grf b;

    static {
        vu9 vu9Var = wu9.c;
        c = bb20.G0(500, cv9.MILLISECONDS);
    }

    public yko(m7k m7kVar, grf grfVar) {
        this.a = m7kVar;
        this.b = grfVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0096, code lost:
    
        if (defpackage.ln1.K0(r1, r3, r7) == r8) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.lad r16, defpackage.yk6 r17) throws java.lang.Throwable {
        /*
            r15 = this;
            r0 = r17
            boolean r1 = r0 instanceof defpackage.wko
            if (r1 == 0) goto L16
            r1 = r0
            wko r1 = (defpackage.wko) r1
            int r3 = r1.l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r1.l = r3
        L14:
            r7 = r1
            goto L1c
        L16:
            wko r1 = new wko
            r1.<init>(r15, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r7.j
            vo6 r8 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r7.l
            r9 = 0
            r10 = 3
            r11 = 2
            r12 = 1
            r13 = 0
            if (r1 == 0) goto L4e
            if (r1 == r12) goto L44
            if (r1 == r11) goto L3c
            if (r1 == r10) goto L35
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r13
        L35:
            java.lang.Throwable r1 = r7.i
            defpackage.hzg.W(r0)
            goto Lb8
        L3c:
            java.lang.Throwable r1 = r7.i
            j7k r1 = (defpackage.j7k) r1
            defpackage.hzg.W(r0)
            goto L99
        L44:
            els r1 = r7.h
            defpackage.hzg.W(r0)     // Catch: java.lang.Throwable -> L4a
            goto L7f
        L4a:
            r0 = move-exception
            r4 = r1
        L4c:
            r1 = r0
            goto L9e
        L4e:
            els r1 = defpackage.d6e.c(r0)
            jaa r0 = defpackage.jaa.b
            r1.b = r0
            els r4 = new els
            r4.<init>()
            c6x r0 = r16.p4()     // Catch: java.lang.Throwable -> L9c
            ycn r3 = new ycn     // Catch: java.lang.Throwable -> L9c
            r5 = 5
            r3.<init>(r0, r5)     // Catch: java.lang.Throwable -> L9c
            ycd r14 = defpackage.j740.v(r3)     // Catch: java.lang.Throwable -> L9c
            vc1 r0 = new vc1     // Catch: java.lang.Throwable -> L9c
            r5 = 0
            r6 = 7
            r2 = r15
            r3 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L9c
            r7.h = r4     // Catch: java.lang.Throwable -> L9c
            r7.l = r12     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r0 = defpackage.uq50.r(r14, r0, r7)     // Catch: java.lang.Throwable -> L9c
            if (r0 != r8) goto L7e
            goto Lb7
        L7e:
            r1 = r4
        L7f:
            java.lang.Object r0 = r1.b
            j7k r0 = (defpackage.j7k) r0
            if (r0 == 0) goto L99
            e5n r1 = defpackage.e5n.b
            xko r3 = new xko
            r3.<init>(r15, r0, r13, r9)
            r7.h = r13
            r7.i = r13
            r7.l = r11
            java.lang.Object r0 = defpackage.ln1.K0(r1, r3, r7)
            if (r0 != r8) goto L99
            goto Lb7
        L99:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        L9c:
            r0 = move-exception
            goto L4c
        L9e:
            java.lang.Object r0 = r4.b
            j7k r0 = (defpackage.j7k) r0
            if (r0 == 0) goto Lb8
            e5n r3 = defpackage.e5n.b
            xko r4 = new xko
            r4.<init>(r15, r0, r13, r9)
            r7.h = r13
            r7.i = r1
            r7.l = r10
            java.lang.Object r0 = defpackage.ln1.K0(r3, r4, r7)
            if (r0 != r8) goto Lb8
        Lb7:
            return r8
        Lb8:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yko.a(lad, yk6):java.lang.Object");
    }
}
