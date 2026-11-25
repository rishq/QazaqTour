package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a1w extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ p1w i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1w(p1w p1wVar, Continuation continuation) {
        super(2, continuation);
        this.i = p1wVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1w(this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((a1w) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (((defpackage.k8r) r1).i(r7, r4, r6) == r0) goto L17;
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
            r2 = 0
            r3 = 2
            r4 = 1
            p1w r5 = r6.i
            if (r1 == 0) goto L1d
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            defpackage.hzg.W(r7)
            goto L46
        L13:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r2
        L19:
            defpackage.hzg.W(r7)
            goto L2b
        L1d:
            defpackage.hzg.W(r7)
            vpn r7 = r5.v
            r6.h = r4
            java.lang.Object r7 = defpackage.cn3.O(r7, r6)
            if (r7 != r0) goto L2b
            goto L45
        L2b:
            b40 r7 = (defpackage.b40) r7
            if (r7 == 0) goto L46
            qle r1 = r5.q
            com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType r7 = defpackage.i50.getPrivacyType(r7)
            com.qazaqtour.invalid.localmunity.service.privacy.a$b r4 = com.qazaqtour.invalid.localmunity.service.privacy.a.Companion
            com.qazaqtour.invalid.localmunity.service.privacy.a$c r4 = r4.getPUBLIC()
            r6.h = r3
            k8r r1 = (defpackage.k8r) r1
            java.lang.Object r6 = r1.i(r7, r4, r6)
            if (r6 != r0) goto L46
        L45:
            return r0
        L46:
            e6x r6 = r5.y
            java.lang.Object r6 = r6.getValue()
            k0w r6 = (defpackage.k0w) r6
            if (r6 == 0) goto L53
            r5.K6(r6)
        L53:
            e6x r6 = r5.y
            r6.l(r2)
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a1w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
