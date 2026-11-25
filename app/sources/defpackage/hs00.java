package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hs00 implements add {
    public final /* synthetic */ els b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ add d;
    public final /* synthetic */ String[] e;
    public final /* synthetic */ int[] f;

    public hs00(els elsVar, boolean z, add addVar, String[] strArr, int[] iArr) {
        this.b = elsVar;
        this.c = z;
        this.d = addVar;
        this.e = strArr;
        this.f = iArr;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r10.emit(r0, r3) == r4) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009d, code lost:
    
        if (r10.emit(r0, r3) == r4) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009f, code lost:
    
        return r4;
     */
    @Override // defpackage.add
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(int[] r17, kotlin.coroutines.Continuation r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            boolean r3 = r2 instanceof defpackage.gs00
            if (r3 == 0) goto L19
            r3 = r2
            gs00 r3 = (defpackage.gs00) r3
            int r4 = r3.k
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.k = r4
            goto L1e
        L19:
            gs00 r3 = new gs00
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.i
            vo6 r4 = defpackage.vo6.COROUTINE_SUSPENDED
            int r5 = r3.k
            r6 = 0
            els r7 = r0.b
            r8 = 2
            r9 = 1
            if (r5 == 0) goto L3c
            if (r5 == r9) goto L36
            if (r5 != r8) goto L30
            goto L36
        L30:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r6
        L36:
            int[] r0 = r3.h
            defpackage.hzg.W(r2)
            goto La1
        L3c:
            defpackage.hzg.W(r2)
            java.lang.Object r2 = r7.b
            java.lang.String[] r5 = r0.e
            add r10 = r0.d
            if (r2 != 0) goto L5a
            boolean r0 = r0.c
            if (r0 == 0) goto La0
            java.util.Set r0 = defpackage.w52.a0(r5)
            r3.h = r1
            r3.k = r9
            java.lang.Object r0 = r10.emit(r0, r3)
            if (r0 != r4) goto La0
            goto L9f
        L5a:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r9 = r5.length
            r11 = 0
            r12 = r11
        L62:
            if (r11 >= r9) goto L8b
            r13 = r5[r11]
            int r14 = r12 + 1
            java.lang.Object r15 = r7.b
            if (r15 == 0) goto L83
            int[] r15 = (int[]) r15
            r18 = r6
            int[] r6 = r0.f
            r6 = r6[r12]
            r12 = r15[r6]
            r6 = r1[r6]
            if (r12 == r6) goto L7d
            r2.add(r13)
        L7d:
            int r11 = r11 + 1
            r6 = r18
            r12 = r14
            goto L62
        L83:
            r18 = r6
            java.lang.String r0 = "Required value was null."
            defpackage.k530.f(r0)
            return r18
        L8b:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto La0
            java.util.Set r0 = kotlin.collections.CollectionsKt.Q0(r2)
            r3.h = r1
            r3.k = r8
            java.lang.Object r0 = r10.emit(r0, r3)
            if (r0 != r4) goto La0
        L9f:
            return r4
        La0:
            r0 = r1
        La1:
            r7.b = r0
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hs00.emit(int[], kotlin.coroutines.Continuation):java.lang.Object");
    }
}
