package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tlw extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ cmw i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tlw(long j, cmw cmwVar, Continuation continuation) {
        super(2, continuation);
        this.i = cmwVar;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new tlw(this.j, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((tlw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070 A[PHI: r11
  0x0070: PHI (r11v13 java.lang.Object) = (r11v12 java.lang.Object), (r11v0 java.lang.Object) binds: [B:25:0x006d, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
    
        if (r9.a(r1, r10) == r0) goto L31;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r10.h
            r2 = 0
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            long r7 = r10.j
            cmw r9 = r10.i
            if (r1 == 0) goto L2d
            if (r1 == r6) goto L29
            if (r1 == r5) goto L25
            if (r1 == r4) goto L21
            if (r1 != r3) goto L1b
            defpackage.hzg.W(r11)
            goto L7f
        L1b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r2
        L21:
            defpackage.hzg.W(r11)
            goto L70
        L25:
            defpackage.hzg.W(r11)
            goto L4c
        L29:
            defpackage.hzg.W(r11)
            goto L3b
        L2d:
            defpackage.hzg.W(r11)
            tq1 r11 = r9.h
            r10.h = r6
            java.lang.Object r11 = r11.b(r10)
            if (r11 != r0) goto L3b
            goto L7e
        L3b:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L7f
            r10.h = r5
            java.lang.Object r11 = r9.c(r7, r10)
            if (r11 != r0) goto L4c
            goto L7e
        L4c:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L7f
            tfj r11 = r9.c
            java.lang.String r1 = "Deleting mapRowId "
            java.lang.String r5 = " as it is a smart download"
            java.lang.String r1 = defpackage.d6e.j(r7, r1, r5)
            r5 = 12
            java.lang.String r6 = "SmartDownloadRepositoryImpl"
            defpackage.tfj.b(r11, r6, r1, r2, r5)
            qxe r11 = r9.g
            r10.h = r4
            java.lang.Object r11 = r11.a(r7, r10)
            if (r11 != r0) goto L70
            goto L7e
        L70:
            v30 r11 = (defpackage.v30) r11
            if (r11 == 0) goto L7f
            long r1 = r11.a
            r10.h = r3
            java.lang.Object r10 = r9.a(r1, r10)
            if (r10 != r0) goto L7f
        L7e:
            return r0
        L7f:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tlw.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
