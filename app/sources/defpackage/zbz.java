package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zbz extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ pcz i;
    public final /* synthetic */ b40 j;
    public final /* synthetic */ b9m k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zbz(pcz pczVar, b40 b40Var, b9m b9mVar, Continuation continuation) {
        super(2, continuation);
        this.i = pczVar;
        this.j = b40Var;
        this.k = b9mVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new zbz(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((zbz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0089, code lost:
    
        if (r14 == r0) goto L30;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r14.h
            r2 = 0
            r3 = 3
            r4 = 2
            b40 r5 = r14.j
            r6 = 1
            pcz r7 = r14.i
            r8 = 0
            if (r1 == 0) goto L2c
            if (r1 == r6) goto L28
            if (r1 == r4) goto L20
            if (r1 != r3) goto L1a
            defpackage.hzg.W(r15)
            goto L8c
        L1a:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r14)
            return r8
        L20:
            defpackage.hzg.W(r15)
            gct r15 = (defpackage.gct) r15
            java.lang.Object r15 = r15.b
            goto L77
        L28:
            defpackage.hzg.W(r15)
            goto L6e
        L2c:
            defpackage.hzg.W(r15)
            tcz r15 = r7.x
            long r9 = r5.getLocalId()
            long r9 = b40.c.m30constructorimpl(r9)
            b40$c r1 = b40.c.m29boximpl(r9)
            long r9 = r5.getTrailId()
            java.lang.Long r11 = new java.lang.Long
            r11.<init>(r9)
            long r9 = r11.longValue()
            r12 = 0
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 <= 0) goto L51
            goto L52
        L51:
            r11 = r8
        L52:
            if (r11 == 0) goto L5e
            long r9 = r11.longValue()
            v30 r11 = new v30
            r11.<init>(r9)
            goto L5f
        L5e:
            r11 = r8
        L5f:
            b9m r9 = r14.k
            xcm r9 = r7.k(r9, r8, r2)
            r14.h = r6
            java.lang.Object r15 = r15.a(r1, r11, r9, r14)
            if (r15 != r0) goto L6e
            goto L8b
        L6e:
            r14.h = r4
            java.lang.Object r15 = r7.A(r5, r14)
            if (r15 != r0) goto L77
            goto L8b
        L77:
            r14.h = r3
            io6 r15 = r7.y
            xbz r1 = new xbz
            r1.<init>(r7, r8, r2)
            java.lang.Object r14 = defpackage.ln1.K0(r15, r1, r14)
            if (r14 != r0) goto L87
            goto L89
        L87:
            kotlin.Unit r14 = kotlin.Unit.a
        L89:
            if (r14 != r0) goto L8c
        L8b:
            return r0
        L8c:
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zbz.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
