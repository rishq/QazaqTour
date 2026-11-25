package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a15 implements add {
    public final /* synthetic */ sm3 b;
    public final /* synthetic */ int c;

    public a15(sm3 sm3Var, int i) {
        this.b = sm3Var;
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (defpackage.gr00.h(r0) == r1) goto L21;
     */
    @Override // defpackage.add
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.z05
            if (r0 == 0) goto L13
            r0 = r7
            z05 r0 = (defpackage.z05) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            z05 r0 = new z05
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
            goto L53
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L31:
            defpackage.hzg.W(r7)
            goto L4a
        L35:
            defpackage.hzg.W(r7)
            kotlin.collections.IndexedValue r7 = new kotlin.collections.IndexedValue
            int r2 = r5.c
            r7.<init>(r2, r6)
            r0.j = r4
            sm3 r5 = r5.b
            java.lang.Object r5 = r5.send(r7, r0)
            if (r5 != r1) goto L4a
            goto L52
        L4a:
            r0.j = r3
            java.lang.Object r5 = defpackage.gr00.h(r0)
            if (r5 != r1) goto L53
        L52:
            return r1
        L53:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a15.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
