package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dpe {
    public final ya30 a;

    public dpe(ya30 ya30Var) {
        ya30Var.getClass();
        this.a = ya30Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
    
        if (r12 == r1) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(com.qazaqtour.model.MapIdentifier r11, defpackage.yk6 r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.cpe
            if (r0 == 0) goto L13
            r0 = r12
            cpe r0 = (defpackage.cpe) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            cpe r0 = new cpe
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r12)
            return r12
        L2b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r3
        L31:
            defpackage.hzg.W(r12)
            goto L70
        L35:
            defpackage.hzg.W(r12)
            java.lang.Long r12 = r11.getMapLocalId()
            r6 = 0
            if (r12 == 0) goto L49
            long r8 = r12.longValue()
            int r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r2 <= 0) goto L49
            goto L4a
        L49:
            r12 = r3
        L4a:
            java.lang.Long r11 = r11.getMapRemoteId()
            if (r11 == 0) goto L59
            long r8 = r11.longValue()
            int r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r2 <= 0) goto L59
            r3 = r11
        L59:
            ya30 r10 = r10.a
            if (r12 == 0) goto L76
            long r11 = r12.longValue()
            qty r10 = (defpackage.qty) r10
            gfw r10 = r10.f(r11)
            r0.j = r5
            java.lang.Object r12 = defpackage.p45.n(r10, r0)
            if (r12 != r1) goto L70
            goto La0
        L70:
            r12.getClass()
            java.util.List r12 = (java.util.List) r12
            return r12
        L76:
            if (r3 == 0) goto Laa
            long r11 = r3.longValue()
            r0.j = r4
            qty r10 = (defpackage.qty) r10
            v93 r2 = r10.e
            boolean r2 = defpackage.uq50.p(r2)
            if (r2 == 0) goto La2
            com.qazaqtour.infra.map.data.offline.DatabaseOfflineTileCache r10 = r10.d()
            s58 r10 = r10.z()
            bvt r10 = r10.a
            n9 r2 = new n9
            r3 = 16
            r2.<init>(r11, r3)
            r11 = 0
            java.lang.Object r10 = defpackage.khg.z0(r10, r5, r11, r2, r0)
            if (r10 != r1) goto La1
        La0:
            return r1
        La1:
            return r10
        La2:
            q2 r10 = new q2
            r11 = 10
            r10.<init>(r11)
            throw r10
        Laa:
            y9a r10 = defpackage.y9a.b
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpe.a(com.qazaqtour.model.MapIdentifier, yk6):java.lang.Object");
    }
}
