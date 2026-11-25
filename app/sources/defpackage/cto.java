package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cto implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cto(Object obj, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0093, code lost:
    
        if (defpackage.gr00.h(r0) == r11) goto L38;
     */
    @Override // defpackage.add
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            byte r0 = r9.b
            int r1 = r9.c
            java.lang.Object r2 = r9.d
            r3 = 0
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = 1
            switch(r0) {
                case 0: goto L50;
                default: goto Lf;
            }
        Lf:
            boolean r0 = r11 instanceof defpackage.hto
            if (r0 == 0) goto L20
            r0 = r11
            hto r0 = (defpackage.hto) r0
            int r7 = r0.i
            r8 = r7 & r5
            if (r8 == 0) goto L20
            int r7 = r7 - r5
            r0.i = r7
            goto L25
        L20:
            hto r0 = new hto
            r0.<init>(r9, r11)
        L25:
            java.lang.Object r9 = r0.h
            vo6 r11 = defpackage.vo6.COROUTINE_SUSPENDED
            int r5 = r0.i
            if (r5 == 0) goto L37
            if (r5 != r6) goto L33
            defpackage.hzg.W(r9)
            goto L4d
        L33:
            defpackage.k530.f(r4)
            goto L4f
        L37:
            defpackage.hzg.W(r9)
            add r2 = (defpackage.add) r2
            bo20 r10 = (defpackage.bo20) r10
            aie r9 = new aie
            r9.<init>(r1, r10)
            r0.i = r6
            java.lang.Object r9 = r2.emit(r9, r0)
            if (r9 != r11) goto L4d
            r3 = r11
            goto L4f
        L4d:
            kotlin.Unit r3 = kotlin.Unit.a
        L4f:
            return r3
        L50:
            boolean r0 = r11 instanceof defpackage.bto
            if (r0 == 0) goto L61
            r0 = r11
            bto r0 = (defpackage.bto) r0
            int r7 = r0.i
            r8 = r7 & r5
            if (r8 == 0) goto L61
            int r7 = r7 - r5
            r0.i = r7
            goto L66
        L61:
            bto r0 = new bto
            r0.<init>(r9, r11)
        L66:
            java.lang.Object r9 = r0.h
            vo6 r11 = defpackage.vo6.COROUTINE_SUSPENDED
            int r5 = r0.i
            r7 = 2
            if (r5 == 0) goto L7f
            if (r5 == r6) goto L7b
            if (r5 != r7) goto L77
            defpackage.hzg.W(r9)
            goto L97
        L77:
            defpackage.k530.f(r4)
            goto L99
        L7b:
            defpackage.hzg.W(r9)
            goto L8d
        L7f:
            defpackage.hzg.W(r9)
            f2w r2 = (defpackage.f2w) r2
            r0.i = r6
            java.lang.Object r9 = r2.C(r1, r10, r0)
            if (r9 != r11) goto L8d
            goto L95
        L8d:
            r0.i = r7
            java.lang.Object r9 = defpackage.gr00.h(r0)
            if (r9 != r11) goto L97
        L95:
            r3 = r11
            goto L99
        L97:
            kotlin.Unit r3 = kotlin.Unit.a
        L99:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cto.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
