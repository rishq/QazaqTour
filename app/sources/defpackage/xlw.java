package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xlw extends lwx implements Function2 {
    public cmw h;
    public byte i;
    public final /* synthetic */ cmw j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xlw(long j, cmw cmwVar, Continuation continuation) {
        super(2, continuation);
        this.j = cmwVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new xlw(this.k, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((xlw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        if (r10 == r0) goto L17;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r9.i
            r2 = 0
            cmw r3 = r9.j
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L20
            if (r1 == r5) goto L1c
            if (r1 != r4) goto L16
            cmw r3 = r9.h
            defpackage.hzg.W(r10)
            goto L56
        L16:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r6
        L1c:
            defpackage.hzg.W(r10)
            goto L3f
        L20:
            defpackage.hzg.W(r10)
            m0k r10 = r3.i
            r9.i = r5
            qty r10 = (defpackage.qty) r10
            r10.getClass()
            hty r1 = new hty
            long r7 = r9.k
            r1.<init>(r10, r7, r2)
            bnk r10 = new bnk
            r10.<init>(r1)
            java.lang.Object r10 = defpackage.p45.p(r10, r9)
            if (r10 != r0) goto L3f
            goto L55
        L3f:
            s0k r10 = (defpackage.s0k) r10
            if (r10 == 0) goto L79
            qxe r1 = r3.g
            long r7 = r10.b
            long r7 = b40.c.m30constructorimpl(r7)
            r9.h = r3
            r9.i = r4
            java.lang.Object r10 = r1.a(r7, r9)
            if (r10 != r0) goto L56
        L55:
            return r0
        L56:
            v30 r10 = (defpackage.v30) r10
            if (r10 == 0) goto L79
            long r9 = r10.a
            lc8 r0 = r3.a
            bvt r0 = r0.a
            ub8 r1 = new ub8
            r3 = 27
            r1.<init>(r9, r3)
            java.lang.Object r9 = defpackage.khg.x0(r0, r5, r2, r1)
            hc8 r9 = (defpackage.hc8) r9
            if (r9 == 0) goto L79
            ykw r10 = new ykw
            long r0 = r9.a
            long r2 = r9.b
            r10.<init>(r0, r2)
            return r10
        L79:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xlw.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
