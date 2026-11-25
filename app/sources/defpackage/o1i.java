package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o1i extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public final /* synthetic */ CoroutineContext j;
    public final /* synthetic */ m1i k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o1i(CoroutineContext coroutineContext, m1i m1iVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = coroutineContext;
        this.k = m1iVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new o1i(this.j, this.k, continuation, (byte) 0);
            default:
                return new o1i(this.j, this.k, continuation, (byte) 1);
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
        return ((o1i) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r4.a(r8) == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        if (defpackage.ln1.K0(r3, r9, r8) == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0079, code lost:
    
        if (r8 == r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
    
        if (defpackage.ln1.K0(r3, r9, r8) == r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return r0;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            byte r0 = r8.h
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r2 = 2
            kotlin.coroutines.CoroutineContext r3 = r8.j
            m1i r4 = r8.k
            r5 = 1
            r6 = 0
            switch(r0) {
                case 0: goto L47;
                default: goto Le;
            }
        Le:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r7 = r8.i
            if (r7 == 0) goto L21
            if (r7 == r5) goto L1d
            if (r7 != r2) goto L19
            goto L1d
        L19:
            defpackage.k530.f(r1)
            goto L46
        L1d:
            defpackage.hzg.W(r9)
            goto L44
        L21:
            defpackage.hzg.W(r9)
            kotlin.coroutines.h r9 = kotlin.coroutines.h.b
            boolean r9 = kotlin.jvm.internal.Intrinsics.f(r3, r9)
            if (r9 == 0) goto L35
            r8.i = r5
            java.lang.Object r8 = r4.a(r8)
            if (r8 != r0) goto L44
            goto L42
        L35:
            n1i r9 = new n1i
            r9.<init>(r4, r6, r5)
            r8.i = r2
            java.lang.Object r8 = defpackage.ln1.K0(r3, r9, r8)
            if (r8 != r0) goto L44
        L42:
            r6 = r0
            goto L46
        L44:
            kotlin.Unit r6 = kotlin.Unit.a
        L46:
            return r6
        L47:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r7 = r8.i
            if (r7 == 0) goto L5a
            if (r7 == r5) goto L56
            if (r7 != r2) goto L52
            goto L56
        L52:
            defpackage.k530.f(r1)
            goto L8e
        L56:
            defpackage.hzg.W(r9)
            goto L8c
        L5a:
            defpackage.hzg.W(r9)
            kotlin.coroutines.h r9 = kotlin.coroutines.h.b
            boolean r9 = kotlin.jvm.internal.Intrinsics.f(r3, r9)
            if (r9 == 0) goto L7c
            r8.i = r5
            ycd r9 = r4.a
            c2f r1 = new c2f
            r2 = 28
            r1.<init>(r4, r6, r2)
            java.lang.Object r8 = defpackage.uq50.r(r9, r1, r8)
            if (r8 != r0) goto L77
            goto L79
        L77:
            kotlin.Unit r8 = kotlin.Unit.a
        L79:
            if (r8 != r0) goto L8c
            goto L8a
        L7c:
            n1i r9 = new n1i
            r1 = 0
            r9.<init>(r4, r6, r1)
            r8.i = r2
            java.lang.Object r8 = defpackage.ln1.K0(r3, r9, r8)
            if (r8 != r0) goto L8c
        L8a:
            r6 = r0
            goto L8e
        L8c:
            kotlin.Unit r6 = kotlin.Unit.a
        L8e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o1i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
