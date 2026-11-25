package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l9w {
    public final kvf a;
    public final u1h b;
    public final f2h c;

    public l9w(kvf kvfVar, u1h u1hVar, f2h f2hVar) {
        f2hVar.getClass();
        this.a = kvfVar;
        this.b = u1hVar;
        this.c = f2hVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0096, code lost:
    
        if (r12 == r0) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r10, defpackage.yk6 r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.k9w
            if (r0 == 0) goto L14
            r0 = r12
            k9w r0 = (defpackage.k9w) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.l = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            k9w r0 = new k9w
            r0.<init>(r9, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.j
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r6.l
            r2 = 2
            r7 = 3
            r8 = 1
            if (r1 == 0) goto L46
            if (r1 == r8) goto L40
            if (r1 == r2) goto L37
            if (r1 != r7) goto L30
            defpackage.hzg.W(r12)
            goto L99
        L30:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            r9 = 0
            return r9
        L37:
            boolean r10 = r6.i
            long r1 = r6.h
            defpackage.hzg.W(r12)
            r2 = r1
            goto L70
        L40:
            long r10 = r6.h
            defpackage.hzg.W(r12)
            goto L56
        L46:
            defpackage.hzg.W(r12)
            r6.h = r10
            r6.l = r8
            f2h r12 = r9.c
            java.lang.Object r12 = r12.a(r6)
            if (r12 != r0) goto L56
            goto L98
        L56:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger$Behavioral r1 = com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger.Behavioral.SingleTrailViewedMultipleTimes
            r6.h = r10
            r6.i = r12
            r6.l = r2
            u1h r2 = r9.b
            java.lang.Object r1 = r2.a(r1, r6)
            if (r1 != r0) goto L6d
            goto L98
        L6d:
            r2 = r10
            r10 = r12
            r12 = r1
        L70:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r11 = r12.booleanValue()
            if (r10 != 0) goto La8
            if (r11 != 0) goto L7b
            goto La8
        L7b:
            vu9 r11 = defpackage.wu9.c
            r11 = 24
            cv9 r12 = defpackage.cv9.HOURS
            long r4 = defpackage.bb20.G0(r11, r12)
            r6.h = r2
            r6.i = r10
            r6.l = r7
            kvf r9 = r9.a
            java.lang.Object r9 = r9.b
            r1 = r9
            f2w r1 = (defpackage.f2w) r1
            java.io.Serializable r12 = r1.v(r2, r4, r6)
            if (r12 != r0) goto L99
        L98:
            return r0
        L99:
            java.util.Collection r12 = (java.util.Collection) r12
            int r9 = r12.size()
            if (r9 < r7) goto La2
            goto La3
        La2:
            r8 = 0
        La3:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r8)
            return r9
        La8:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l9w.a(long, yk6):java.lang.Object");
    }
}
