package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pw10 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public final /* synthetic */ jx10 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pw10(byte b, jx10 jx10Var, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = jx10Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        jx10 jx10Var = this.j;
        switch (b) {
            case 0:
                return new pw10((byte) 0, jx10Var, continuation);
            default:
                return new pw10((byte) 1, jx10Var, continuation);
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
        return ((pw10) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
    
        if (r1.c.send(r2, r7) == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0090, code lost:
    
        if (r1.c.send(r2, r7) == r0) goto L31;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            byte r0 = r7.h
            r1 = 0
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r3 = 2
            jx10 r4 = r7.j
            r5 = 1
            switch(r0) {
                case 0: goto L51;
                default: goto Lc;
            }
        Lc:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r6 = r7.i
            if (r6 == 0) goto L22
            if (r6 == r5) goto L1e
            if (r6 != r3) goto L1a
            defpackage.hzg.W(r8)
            goto L4e
        L1a:
            defpackage.k530.f(r2)
            goto L50
        L1e:
            defpackage.hzg.W(r8)
            goto L30
        L22:
            defpackage.hzg.W(r8)
            ecf r8 = r4.D
            r7.i = r5
            java.lang.Object r8 = r8.h(r7)
            if (r8 != r0) goto L30
            goto L4c
        L30:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            cl20 r1 = r4.H
            iv10 r2 = r4.d
            r2.getClass()
            ov10 r2 = new ov10
            r2.<init>(r8, r5)
            r7.i = r3
            sm3 r8 = r1.c
            java.lang.Object r7 = r8.send(r2, r7)
            if (r7 != r0) goto L4e
        L4c:
            r1 = r0
            goto L50
        L4e:
            kotlin.Unit r1 = kotlin.Unit.a
        L50:
            return r1
        L51:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r6 = r7.i
            if (r6 == 0) goto L67
            if (r6 == r5) goto L63
            if (r6 != r3) goto L5f
            defpackage.hzg.W(r8)
            goto L94
        L5f:
            defpackage.k530.f(r2)
            goto L96
        L63:
            defpackage.hzg.W(r8)
            goto L75
        L67:
            defpackage.hzg.W(r8)
            ecf r8 = r4.D
            r7.i = r5
            java.lang.Object r8 = r8.h(r7)
            if (r8 != r0) goto L75
            goto L92
        L75:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            cl20 r1 = r4.H
            iv10 r2 = r4.d
            r2.getClass()
            ov10 r2 = new ov10
            r4 = 0
            r2.<init>(r8, r4)
            r7.i = r3
            sm3 r8 = r1.c
            java.lang.Object r7 = r8.send(r2, r7)
            if (r7 != r0) goto L94
        L92:
            r1 = r0
            goto L96
        L94:
            kotlin.Unit r1 = kotlin.Unit.a
        L96:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw10.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
