package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bmw extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ cmw i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bmw(long j, cmw cmwVar, Continuation continuation) {
        super(2, continuation);
        this.i = cmwVar;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new bmw(this.j, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((bmw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
    
        if (r11 == r0) goto L17;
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
            r6 = 0
            r2 = 2
            r3 = 1
            r4 = r3
            cmw r3 = r10.i
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r2) goto L14
            defpackage.hzg.W(r11)
            goto L55
        L14:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            r10 = 0
            return r10
        L1b:
            defpackage.hzg.W(r11)
            goto L3e
        L1f:
            defpackage.hzg.W(r11)
            tfj r11 = r3.c
            java.lang.String r1 = "Promoting smart download for mapRowId "
            long r7 = r10.j
            java.lang.String r1 = defpackage.d6e.i(r7, r1)
            r5 = 12
            java.lang.String r9 = "SmartDownloadRepositoryImpl"
            defpackage.tfj.b(r11, r9, r1, r6, r5)
            qxe r11 = r3.g
            r10.h = r4
            java.lang.Object r11 = r11.a(r7, r10)
            if (r11 != r0) goto L3e
            goto L54
        L3e:
            v30 r11 = (defpackage.v30) r11
            if (r11 == 0) goto L5c
            long r4 = r11.a
            r10.h = r2
            io6 r11 = r3.b
            ylw r2 = new ylw
            r7 = 1
            r2.<init>(r3, r4, r6, r7)
            java.lang.Object r11 = defpackage.ln1.K0(r11, r2, r10)
            if (r11 != r0) goto L55
        L54:
            return r0
        L55:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r10 = r11.booleanValue()
            goto L5d
        L5c:
            r10 = 0
        L5d:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bmw.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
