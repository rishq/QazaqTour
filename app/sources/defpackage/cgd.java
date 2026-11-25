package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cgd implements add {
    public final /* synthetic */ add b;
    public final /* synthetic */ bvt c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function1 e;

    public cgd(add addVar, bvt bvtVar, boolean z, Function1 function1) {
        this.b = addVar;
        this.c = bvtVar;
        this.d = z;
        this.e = function1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        if (r6.emit(r8, r0) == r1) goto L22;
     */
    @Override // defpackage.add
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.bgd
            if (r0 == 0) goto L13
            r0 = r8
            bgd r0 = (defpackage.bgd) r0
            int r1 = r0.i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.i = r1
            goto L18
        L13:
            bgd r0 = new bgd
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.i
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r8)
            goto L5b
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            add r6 = r0.j
            defpackage.hzg.W(r8)
            goto L50
        L37:
            defpackage.hzg.W(r8)
            java.util.Set r7 = (java.util.Set) r7
            add r7 = r6.b
            r0.j = r7
            r0.i = r5
            bvt r8 = r6.c
            boolean r2 = r6.d
            kotlin.jvm.functions.Function1 r6 = r6.e
            java.lang.Object r8 = defpackage.khg.z0(r8, r5, r2, r6, r0)
            if (r8 != r1) goto L4f
            goto L5a
        L4f:
            r6 = r7
        L50:
            r0.j = r3
            r0.i = r4
            java.lang.Object r6 = r6.emit(r8, r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cgd.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
