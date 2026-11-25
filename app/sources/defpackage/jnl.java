package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jnl extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ float i;
    public final /* synthetic */ float j;
    public final /* synthetic */ gbv k;
    public final /* synthetic */ nuu l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jnl(float f, float f2, gbv gbvVar, nuu nuuVar, Continuation continuation) {
        super(2, continuation);
        this.i = f;
        this.j = f2;
        this.k = gbvVar;
        this.l = nuuVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new jnl(this.i, this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((jnl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (r2.A0(r7.l, r7) == r0) goto L20;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r7.h
            gbv r2 = r7.k
            float r3 = r7.i
            float r4 = r7.j
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L21
            if (r1 == r6) goto L1d
            if (r1 != r5) goto L16
            defpackage.hzg.W(r8)
            goto L49
        L16:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            r7 = 0
            return r7
        L1d:
            defpackage.hzg.W(r8)
            goto L3a
        L21:
            defpackage.hzg.W(r8)
            int r8 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r8 != 0) goto L29
            goto L3a
        L29:
            r7.h = r6
            uhl r8 = r2.d
            nqw r8 = (defpackage.nqw) r8
            java.lang.Object r8 = r8.getValue()
            java.lang.Object r8 = r2.w0(r3, r8, r7)
            if (r8 != r0) goto L3a
            goto L48
        L3a:
            int r8 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r8 != 0) goto L49
            r7.h = r5
            nuu r8 = r7.l
            java.lang.Object r7 = r2.A0(r8, r7)
            if (r7 != r0) goto L49
        L48:
            return r0
        L49:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jnl.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
