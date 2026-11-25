package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i9w extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ j9w i;
    public final /* synthetic */ k6o j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9w(j9w j9wVar, k6o k6oVar, Continuation continuation) {
        super(2, continuation);
        this.i = j9wVar;
        this.j = k6oVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new i9w(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((i9w) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        if (r7 == r0) goto L29;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r6.h
            r2 = 3
            r3 = 2
            r4 = 1
            j9w r5 = r6.i
            if (r1 == 0) goto L24
            if (r1 == r4) goto L20
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L15
            defpackage.hzg.W(r7)
            goto L6d
        L15:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L1c:
            defpackage.hzg.W(r7)
            goto L5c
        L20:
            defpackage.hzg.W(r7)
            goto L32
        L24:
            defpackage.hzg.W(r7)
            f2h r7 = r5.d
            r6.h = r4
            java.lang.Object r7 = r7.a(r6)
            if (r7 != r0) goto L32
            goto L6c
        L32:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L7c
            dte r7 = r5.b
            f3r r7 = r7.c()
            boolean r7 = r7 instanceof defpackage.b3r
            if (r7 == 0) goto L7c
            h64 r7 = r5.c
            com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger$Behavioral r1 = com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger.Behavioral.SecondPageView
            r6.h = r3
            s0o r3 = r7.a
            boolean r3 = r3.isConnected()
            if (r3 == 0) goto L55
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            goto L59
        L55:
            java.lang.Object r7 = r7.a(r1, r6)
        L59:
            if (r7 != r0) goto L5c
            goto L6c
        L5c:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L7c
            r6.h = r2
            java.lang.Object r7 = r5.a(r6)
            if (r7 != r0) goto L6d
        L6c:
            return r0
        L6d:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L7c
            k6o r6 = r6.j
            k6o r7 = defpackage.k6o.EXPLORE
            if (r6 == r7) goto L7c
            goto L7d
        L7c:
            r4 = 0
        L7d:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i9w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
