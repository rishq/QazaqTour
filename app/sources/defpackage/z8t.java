package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z8t {
    public final ofy a;
    public final ykg b;
    public final p9b c;

    public z8t(ofy ofyVar, ykg ykgVar, p9b p9bVar) {
        ofyVar.getClass();
        this.a = ofyVar;
        this.b = ykgVar;
        this.c = p9bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r8 == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.j2t r7, defpackage.yk6 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.y8t
            if (r0 == 0) goto L13
            r0 = r8
            y8t r0 = (defpackage.y8t) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            y8t r0 = new y8t
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            boolean r7 = r0.h
            defpackage.hzg.W(r8)
            goto L5c
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L33:
            defpackage.hzg.W(r8)
            goto L45
        L37:
            defpackage.hzg.W(r8)
            r0.k = r5
            p9b r8 = r6.c
            java.lang.Object r8 = r8.h(r7, r0)
            if (r8 != r1) goto L45
            goto L5b
        L45:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r7 = r8.booleanValue()
            r0.h = r7
            r0.k = r4
            ykg r8 = r6.b
            java.lang.Object r8 = r8.c
            mgq r8 = (defpackage.mgq) r8
            java.lang.Object r8 = r8.f(r0)
            if (r8 != r1) goto L5c
        L5b:
            return r1
        L5c:
            java.util.List r8 = (java.util.List) r8
            ofy r6 = r6.a
            tfj r6 = r6.a()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "isEligible="
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r1 = ", activeSubs="
            r0.append(r1)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            r1 = 12
            java.lang.String r2 = "ResolveDeferredRenewalOfferPreCheck"
            defpackage.tfj.i(r6, r2, r0, r3, r1)
            if (r7 == 0) goto L8d
            int r6 = r8.size()
            if (r6 == r5) goto L8a
            goto L8d
        L8a:
            v8t r6 = defpackage.v8t.a
            return r6
        L8d:
            w8t r6 = defpackage.w8t.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8t.a(j2t, yk6):java.lang.Object");
    }
}
