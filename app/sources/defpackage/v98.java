package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v98 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public final /* synthetic */ ca8 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v98(ca8 ca8Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ca8Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ca8 ca8Var = this.j;
        switch (b) {
            case 0:
                return new v98(ca8Var, continuation, (byte) 0);
            default:
                return new v98(ca8Var, continuation, (byte) 1);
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
        return ((v98) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r10 == r7) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0099, code lost:
    
        if (r10.collect(r1, r9) == r0) goto L41;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            byte r0 = r9.h
            r1 = -1
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            ca8 r4 = r9.j
            r5 = 1
            r6 = 2
            switch(r0) {
                case 0: goto L55;
                default: goto Ld;
            }
        Ld:
            n030 r0 = r4.h
            vo6 r7 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r8 = r9.i
            if (r8 == 0) goto L27
            if (r8 == r5) goto L21
            if (r8 != r6) goto L1d
            defpackage.hzg.W(r10)
            goto L4b
        L1d:
            defpackage.k530.f(r3)
            goto L54
        L21:
            defpackage.hzg.W(r10)     // Catch: java.lang.Throwable -> L25
            goto L40
        L25:
            r9 = move-exception
            goto L4f
        L27:
            defpackage.hzg.W(r10)
            s5x r10 = r0.e()
            boolean r10 = r10 instanceof defpackage.r1d
            if (r10 == 0) goto L37
            s5x r2 = r0.e()
            goto L54
        L37:
            r9.i = r5     // Catch: java.lang.Throwable -> L25
            java.lang.Object r10 = r4.f(r9)     // Catch: java.lang.Throwable -> L25
            if (r10 != r7) goto L40
            goto L49
        L40:
            r9.i = r6
            r10 = 0
            java.lang.Object r10 = r4.g(r10, r9)
            if (r10 != r7) goto L4b
        L49:
            r2 = r7
            goto L54
        L4b:
            r2 = r10
            s5x r2 = (defpackage.s5x) r2
            goto L54
        L4f:
            g0s r2 = new g0s
            r2.<init>(r9, r1)
        L54:
            return r2
        L55:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r7 = r9.i
            if (r7 == 0) goto L6b
            if (r7 == r5) goto L67
            if (r7 != r6) goto L63
            defpackage.hzg.W(r10)
            goto L9d
        L63:
            defpackage.k530.f(r3)
            goto L9f
        L67:
            defpackage.hzg.W(r10)
            goto L82
        L6b:
            defpackage.hzg.W(r10)
            gw7 r10 = r4.i
            r9.i = r5
            java.lang.Object r10 = r10.d
            ge5 r10 = (defpackage.ge5) r10
            java.lang.Object r10 = r10.s(r9)
            if (r10 != r0) goto L7d
            goto L7f
        L7d:
            kotlin.Unit r10 = kotlin.Unit.a
        L7f:
            if (r10 != r0) goto L82
            goto L9b
        L82:
            rfw r10 = r4.c()
            cgu r10 = r10.c
            ycd r10 = defpackage.p45.r(r10, r1)
            w8 r1 = new w8
            r2 = 24
            r1.<init>(r4, r2)
            r9.i = r6
            java.lang.Object r9 = r10.collect(r1, r9)
            if (r9 != r0) goto L9d
        L9b:
            r2 = r0
            goto L9f
        L9d:
            kotlin.Unit r2 = kotlin.Unit.a
        L9f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v98.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
