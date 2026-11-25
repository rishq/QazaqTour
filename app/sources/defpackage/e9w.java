package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e9w {
    public final s9 a;
    public final f3h b;
    public final h64 c;
    public final UpsellTrigger.Behavioral d;

    public e9w(s9 s9Var, f3h f3hVar, h64 h64Var) {
        s9Var.getClass();
        f3hVar.getClass();
        h64Var.getClass();
        this.a = s9Var;
        this.b = f3hVar;
        this.c = h64Var;
        this.d = UpsellTrigger.Behavioral.TrailMapScreenshotDetected;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
    
        if (r7 == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.yk6 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.d9w
            if (r0 == 0) goto L13
            r0 = r7
            d9w r0 = (defpackage.d9w) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            d9w r0 = new d9w
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            com.alltrails.infra.plus.upsell.domain.UpsellTrigger$Behavioral r3 = r6.d
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2c
            defpackage.hzg.W(r7)
            goto L7d
        L2c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L33:
            defpackage.hzg.W(r7)
            goto L68
        L37:
            defpackage.hzg.W(r7)
            s9 r7 = r6.a
            r7.getClass()
            hm2 r7 = r7.a
            ws10 r7 = r7.k
            r7.getClass()
            boolean r2 = r7.t()
            if (r2 == 0) goto L86
            boolean r7 = r7.s()
            if (r7 == 0) goto L86
            r0.j = r5
            h64 r7 = r6.c
            s0o r2 = r7.a
            boolean r2 = r2.isConnected()
            if (r2 == 0) goto L61
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            goto L65
        L61:
            java.lang.Object r7 = r7.a(r3, r0)
        L65:
            if (r7 != r1) goto L68
            goto L7c
        L68:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L86
            r0.j = r4
            f3h r6 = r6.b
            i3h r6 = (defpackage.i3h) r6
            java.lang.Object r7 = r6.a(r3, r0)
            if (r7 != r1) goto L7d
        L7c:
            return r1
        L7d:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            if (r6 != 0) goto L86
            goto L87
        L86:
            r5 = 0
        L87:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e9w.a(yk6):java.lang.Object");
    }
}
