package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tvt {
    public static final t9h e = al6.L(u8h.d, new fmt((byte) 6));
    public final dc8 a;
    public final s9 b;
    public final io6 c;
    public final m4w d;

    public tvt(dc8 dc8Var, s9 s9Var, io6 io6Var) {
        dc8Var.getClass();
        s9Var.getClass();
        io6Var.getClass();
        this.a = dc8Var;
        this.b = s9Var;
        this.c = io6Var;
        this.d = cn1.c(0, 16, null, 5);
    }

    public static id00 a(kra kraVar) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            t9h t9hVar = e;
            String str = kraVar.b;
            t9hVar.getClass();
            fctVar = (id00) t9hVar.b(id00.Companion.serializer(), str);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        return (id00) fctVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r6.d.emit(r9, r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r7, defpackage.yk6 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.mvt
            if (r0 == 0) goto L13
            r0 = r9
            mvt r0 = (defpackage.mvt) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            mvt r0 = new mvt
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r9)
            goto L68
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L31:
            long r7 = r0.h
            defpackage.hzg.W(r9)
            goto L56
        L37:
            defpackage.hzg.W(r9)
            r0.h = r7
            r0.k = r4
            dc8 r9 = r6.a
            bvt r9 = r9.a
            n9 r2 = new n9
            r5 = 18
            r2.<init>(r7, r5)
            r5 = 0
            java.lang.Object r9 = defpackage.khg.z0(r9, r5, r4, r2, r0)
            if (r9 != r1) goto L51
            goto L53
        L51:
            kotlin.Unit r9 = kotlin.Unit.a
        L53:
            if (r9 != r1) goto L56
            goto L67
        L56:
            v30 r9 = new v30
            r9.<init>(r7)
            r0.h = r7
            r0.k = r3
            m4w r6 = r6.d
            java.lang.Object r6 = r6.emit(r9, r0)
            if (r6 != r1) goto L68
        L67:
            return r1
        L68:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tvt.b(long, yk6):java.lang.Object");
    }

    public final ycd c(long j) {
        return p45.G(j740.v(new rj4(new aw4(new whx(this.d, new uds(j, (Continuation) null)), j, (byte) 4), this, j, (byte) 5)), this.c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x010b, code lost:
    
        if (r26.d.emit(r3, r4) == r5) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(long r27, long r29, defpackage.yk6 r31) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tvt.d(long, long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0091, code lost:
    
        if (r14.d.emit(r0, r1) == r2) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(long r15, defpackage.id00 r17, defpackage.yk6 r18) {
        /*
            r14 = this;
            r0 = r18
            boolean r1 = r0 instanceof defpackage.svt
            if (r1 == 0) goto L15
            r1 = r0
            svt r1 = (defpackage.svt) r1
            int r2 = r1.k
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.k = r2
            goto L1a
        L15:
            svt r1 = new svt
            r1.<init>(r14, r0)
        L1a:
            java.lang.Object r0 = r1.i
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            int r3 = r1.k
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L39
            if (r3 == r5) goto L33
            if (r3 != r4) goto L2c
            defpackage.hzg.W(r0)
            goto L94
        L2c:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r14)
            r14 = 0
            return r14
        L33:
            long r5 = r1.h
            defpackage.hzg.W(r0)
            goto L82
        L39:
            defpackage.hzg.W(r0)
            kra r7 = new kra
            t9h r0 = defpackage.tvt.e
            r0.getClass()
            hd00 r3 = defpackage.id00.Companion
            egh r3 = r3.serializer()
            egh r3 = (defpackage.egh) r3
            r6 = r17
            java.lang.String r13 = r0.c(r3, r6)
            s9 r0 = r14.b
            r0.getClass()
            hm2 r0 = r0.a
            ws10 r0 = r0.k
            r0.getClass()
            long r11 = r0.p()
            r8 = 1
            r9 = r15
            r7.<init>(r8, r9, r11, r13)
            r1.h = r9
            r1.k = r5
            dc8 r0 = r14.a
            bvt r3 = r0.a
            ob8 r6 = new ob8
            r8 = 7
            r6.<init>(r0, r7, r8)
            r0 = 0
            java.lang.Object r0 = defpackage.khg.z0(r3, r0, r5, r6, r1)
            if (r0 != r2) goto L7c
            goto L7e
        L7c:
            kotlin.Unit r0 = kotlin.Unit.a
        L7e:
            if (r0 != r2) goto L81
            goto L93
        L81:
            r5 = r9
        L82:
            v30 r0 = new v30
            r0.<init>(r5)
            r1.h = r5
            r1.k = r4
            m4w r14 = r14.d
            java.lang.Object r14 = r14.emit(r0, r1)
            if (r14 != r2) goto L94
        L93:
            return r2
        L94:
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tvt.e(long, id00, yk6):java.lang.Object");
    }
}
