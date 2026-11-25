package defpackage;

import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.j;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g6k implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ j d;

    public /* synthetic */ g6k(add addVar, j jVar, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a3, code lost:
    
        if (r2.emit(r13, r12) == r15) goto L39;
     */
    @Override // defpackage.add
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
        /*
            r13 = this;
            byte r0 = r13.b
            com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.j r1 = r13.d
            add r2 = r13.c
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = 1
            r6 = 0
            switch(r0) {
                case 0: goto L4e;
                default: goto Lf;
            }
        Lf:
            boolean r0 = r15 instanceof defpackage.i6k
            if (r0 == 0) goto L20
            r0 = r15
            i6k r0 = (defpackage.i6k) r0
            int r7 = r0.i
            r8 = r7 & r4
            if (r8 == 0) goto L20
            int r7 = r7 - r4
            r0.i = r7
            goto L25
        L20:
            i6k r0 = new i6k
            r0.<init>(r13, r15)
        L25:
            java.lang.Object r13 = r0.h
            vo6 r15 = defpackage.vo6.COROUTINE_SUSPENDED
            int r4 = r0.i
            if (r4 == 0) goto L37
            if (r4 != r5) goto L33
            defpackage.hzg.W(r13)
            goto L4b
        L33:
            defpackage.k530.f(r3)
            goto L4d
        L37:
            defpackage.hzg.W(r13)
            kotlin.Unit r14 = (kotlin.Unit) r14
            r1.B6()
            kotlin.Unit r13 = kotlin.Unit.a
            r0.i = r5
            java.lang.Object r13 = r2.emit(r13, r0)
            if (r13 != r15) goto L4b
            r6 = r15
            goto L4d
        L4b:
            kotlin.Unit r6 = kotlin.Unit.a
        L4d:
            return r6
        L4e:
            boolean r0 = r15 instanceof defpackage.f6k
            if (r0 == 0) goto L60
            r0 = r15
            f6k r0 = (defpackage.f6k) r0
            int r7 = r0.i
            r8 = r7 & r4
            if (r8 == 0) goto L60
            int r7 = r7 - r4
            r0.i = r7
        L5e:
            r12 = r0
            goto L66
        L60:
            f6k r0 = new f6k
            r0.<init>(r13, r15)
            goto L5e
        L66:
            java.lang.Object r13 = r12.h
            vo6 r15 = defpackage.vo6.COROUTINE_SUSPENDED
            int r0 = r12.i
            r4 = 2
            if (r0 == 0) goto L81
            if (r0 == r5) goto L7b
            if (r0 != r4) goto L77
            defpackage.hzg.W(r13)
            goto La7
        L77:
            defpackage.k530.f(r3)
            goto La9
        L7b:
            add r2 = r12.j
            defpackage.hzg.W(r13)
            goto L99
        L81:
            defpackage.hzg.W(r13)
            java.lang.Number r14 = (java.lang.Number) r14
            long r8 = r14.longValue()
            sb60 r7 = r1.h
            r12.j = r2
            r12.i = r5
            r10 = 1
            r11 = 1
            java.lang.Object r13 = r7.m(r8, r10, r11, r12)
            if (r13 != r15) goto L99
            goto La5
        L99:
            kotlin.Unit r13 = kotlin.Unit.a
            r12.j = r6
            r12.i = r4
            java.lang.Object r13 = r2.emit(r13, r12)
            if (r13 != r15) goto La7
        La5:
            r6 = r15
            goto La9
        La7:
            kotlin.Unit r6 = kotlin.Unit.a
        La9:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g6k.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
