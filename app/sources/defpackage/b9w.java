package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b9w {
    public final ykg a;
    public final u1h b;
    public final f2h c;

    public b9w(ykg ykgVar, u1h u1hVar, f2h f2hVar) {
        f2hVar.getClass();
        this.a = ykgVar;
        this.b = u1hVar;
        this.c = f2hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0084, code lost:
    
        if (r9 == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.yk6 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.a9w
            if (r0 == 0) goto L13
            r0 = r9
            a9w r0 = (defpackage.a9w) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            a9w r0 = new a9w
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3e
            if (r2 == r5) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2d
            defpackage.hzg.W(r9)
            goto L87
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            r8 = 0
            return r8
        L34:
            boolean r2 = r0.h
            defpackage.hzg.W(r9)
            goto L61
        L3a:
            defpackage.hzg.W(r9)
            goto L4c
        L3e:
            defpackage.hzg.W(r9)
            r0.k = r5
            f2h r9 = r8.c
            java.lang.Object r9 = r9.a(r0)
            if (r9 != r1) goto L4c
            goto L86
        L4c:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
            com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger$Behavioral r9 = com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger.Behavioral.MultipleDistinctTrailsViewed
            r0.h = r2
            r0.k = r4
            u1h r6 = r8.b
            java.lang.Object r9 = r6.a(r9, r0)
            if (r9 != r1) goto L61
            goto L86
        L61:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r2 != 0) goto L96
            if (r9 != 0) goto L6c
            goto L96
        L6c:
            vu9 r9 = defpackage.wu9.c
            r9 = 30
            cv9 r6 = defpackage.cv9.MINUTES
            long r6 = defpackage.bb20.G0(r9, r6)
            r0.h = r2
            r0.k = r3
            ykg r8 = r8.a
            java.lang.Object r8 = r8.c
            f2w r8 = (defpackage.f2w) r8
            java.io.Serializable r9 = r8.r(r6, r0)
            if (r9 != r1) goto L87
        L86:
            return r1
        L87:
            java.util.Map r9 = (java.util.Map) r9
            int r8 = r9.size()
            if (r8 < r4) goto L90
            goto L91
        L90:
            r5 = 0
        L91:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r5)
            return r8
        L96:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b9w.a(yk6):java.lang.Object");
    }
}
