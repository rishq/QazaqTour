package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public final /* synthetic */ lgl j;
    public final /* synthetic */ c4r k;
    public final /* synthetic */ v1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s1(lgl lglVar, c4r c4rVar, v1 v1Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = lglVar;
        this.k = c4rVar;
        this.l = v1Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new s1(this.j, this.k, this.l, continuation, (byte) 0);
            default:
                return new s1(this.j, this.k, this.l, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((s1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r2.a(r7, r9) == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006d, code lost:
    
        if (r2.a(r7, r9) == r0) goto L31;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            byte r0 = r9.h
            v1 r1 = r9.l
            lgl r2 = r9.j
            r3 = 0
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r5 = 1
            r6 = 2
            c4r r7 = r9.k
            switch(r0) {
                case 0: goto L43;
                default: goto L10;
            }
        L10:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r8 = r9.i
            if (r8 == 0) goto L26
            if (r8 == r5) goto L22
            if (r8 != r6) goto L1e
            defpackage.hzg.W(r10)
            goto L3e
        L1e:
            defpackage.k530.f(r4)
            goto L42
        L22:
            defpackage.hzg.W(r10)
            goto L34
        L26:
            defpackage.hzg.W(r10)
            long r3 = defpackage.dq4.a
            r9.i = r5
            java.lang.Object r10 = defpackage.cn1.I(r3, r9)
            if (r10 != r0) goto L34
            goto L3c
        L34:
            r9.i = r6
            java.lang.Object r9 = r2.a(r7, r9)
            if (r9 != r0) goto L3e
        L3c:
            r3 = r0
            goto L42
        L3e:
            r1.C = r7
            kotlin.Unit r3 = kotlin.Unit.a
        L42:
            return r3
        L43:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r8 = r9.i
            if (r8 == 0) goto L59
            if (r8 == r5) goto L55
            if (r8 != r6) goto L51
            defpackage.hzg.W(r10)
            goto L71
        L51:
            defpackage.k530.f(r4)
            goto L75
        L55:
            defpackage.hzg.W(r10)
            goto L67
        L59:
            defpackage.hzg.W(r10)
            long r3 = defpackage.dq4.a
            r9.i = r5
            java.lang.Object r10 = defpackage.cn1.I(r3, r9)
            if (r10 != r0) goto L67
            goto L6f
        L67:
            r9.i = r6
            java.lang.Object r9 = r2.a(r7, r9)
            if (r9 != r0) goto L71
        L6f:
            r3 = r0
            goto L75
        L71:
            r1.G = r7
            kotlin.Unit r3 = kotlin.Unit.a
        L75:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
