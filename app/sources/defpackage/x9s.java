package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x9s implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ Context d;

    public /* synthetic */ x9s(add addVar, Context context, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = context;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007c  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if ((r10 instanceof defpackage.dei) != false) goto L25;
     */
    @Override // defpackage.add
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            byte r0 = r10.b
            java.lang.String r1 = ""
            android.content.Context r2 = r10.d
            add r3 = r10.c
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = 1
            r7 = 0
            switch(r0) {
                case 0: goto L6b;
                default: goto L11;
            }
        L11:
            boolean r0 = r12 instanceof defpackage.aas
            if (r0 == 0) goto L22
            r0 = r12
            aas r0 = (defpackage.aas) r0
            int r8 = r0.i
            r9 = r8 & r5
            if (r9 == 0) goto L22
            int r8 = r8 - r5
            r0.i = r8
            goto L27
        L22:
            aas r0 = new aas
            r0.<init>(r10, r12)
        L27:
            java.lang.Object r10 = r0.h
            vo6 r12 = defpackage.vo6.COROUTINE_SUSPENDED
            int r5 = r0.i
            if (r5 == 0) goto L39
            if (r5 != r6) goto L35
            defpackage.hzg.W(r10)
            goto L64
        L35:
            defpackage.k530.f(r4)
            goto L6a
        L39:
            defpackage.hzg.W(r10)
            ecs r11 = (defpackage.ecs) r11
            eei r10 = r11.l
            iym r10 = r10.a
            if (r10 == 0) goto L67
            boolean r11 = r10 instanceof defpackage.bei
            if (r11 == 0) goto L51
            bei r10 = (defpackage.bei) r10
            long r10 = r10.o
            java.lang.String r1 = defpackage.obq.e(r10, r2)
            goto L5a
        L51:
            boolean r11 = r10 instanceof defpackage.cei
            if (r11 == 0) goto L56
            goto L5a
        L56:
            boolean r10 = r10 instanceof defpackage.dei
            if (r10 == 0) goto L67
        L5a:
            r0.i = r6
            java.lang.Object r10 = r3.emit(r1, r0)
            if (r10 != r12) goto L64
            r7 = r12
            goto L6a
        L64:
            kotlin.Unit r7 = kotlin.Unit.a
            goto L6a
        L67:
            defpackage.k530.a()
        L6a:
            return r7
        L6b:
            boolean r0 = r12 instanceof defpackage.w9s
            if (r0 == 0) goto L7c
            r0 = r12
            w9s r0 = (defpackage.w9s) r0
            int r8 = r0.i
            r9 = r8 & r5
            if (r9 == 0) goto L7c
            int r8 = r8 - r5
            r0.i = r8
            goto L81
        L7c:
            w9s r0 = new w9s
            r0.<init>(r10, r12)
        L81:
            java.lang.Object r10 = r0.h
            vo6 r12 = defpackage.vo6.COROUTINE_SUSPENDED
            int r5 = r0.i
            if (r5 == 0) goto L93
            if (r5 != r6) goto L8f
            defpackage.hzg.W(r10)
            goto Lb4
        L8f:
            defpackage.k530.f(r4)
            goto Lb6
        L93:
            defpackage.hzg.W(r10)
            ecs r11 = (defpackage.ecs) r11
            eei r10 = r11.l
            iym r10 = r10.a
            boolean r10 = r10 instanceof defpackage.bei
            if (r10 == 0) goto Laa
            t60 r10 = r11.h
            if (r10 == 0) goto La6
            k60 r7 = r10.b
        La6:
            java.lang.String r1 = defpackage.mcj.J(r7, r2)
        Laa:
            r0.i = r6
            java.lang.Object r10 = r3.emit(r1, r0)
            if (r10 != r12) goto Lb4
            r7 = r12
            goto Lb6
        Lb4:
            kotlin.Unit r7 = kotlin.Unit.a
        Lb6:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x9s.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
