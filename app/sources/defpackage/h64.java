package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h64 {
    public final s0o a;
    public final ymx b;
    public final xmx c;

    public h64(s0o s0oVar, ymx ymxVar, xmx xmxVar) {
        s0oVar.getClass();
        ymxVar.getClass();
        xmxVar.getClass();
        this.a = s0oVar;
        this.b = ymxVar;
        this.c = xmxVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r7 == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger r6, defpackage.yk6 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.g64
            if (r0 == 0) goto L13
            r0 = r7
            g64 r0 = (defpackage.g64) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            g64 r0 = new g64
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r7)
            goto L52
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L31:
            defpackage.hzg.W(r7)
            goto L45
        L35:
            defpackage.hzg.W(r7)
            r0.j = r4
            ymx r7 = r5.b
            hnx r7 = (defpackage.hnx) r7
            java.lang.Object r7 = r7.b(r6, r0)
            if (r7 != r1) goto L45
            goto L51
        L45:
            java.util.List r7 = (java.util.List) r7
            r0.j = r3
            xmx r5 = r5.c
            java.io.Serializable r7 = r5.c(r7, r0)
            if (r7 != r1) goto L52
        L51:
            return r1
        L52:
            java.util.Map r7 = (java.util.Map) r7
            boolean r5 = r7.isEmpty()
            r6 = 0
            if (r5 == 0) goto L5d
        L5b:
            r4 = r6
            goto L7d
        L5d:
            java.util.Set r5 = r7.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L65:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L5b
            java.lang.Object r7 = r5.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r7 = r7.getValue()
            gct r7 = (defpackage.gct) r7
            java.lang.Object r7 = r7.b
            boolean r7 = r7 instanceof defpackage.fct
            if (r7 != 0) goto L65
        L7d:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h64.a(com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger, yk6):java.lang.Object");
    }
}
