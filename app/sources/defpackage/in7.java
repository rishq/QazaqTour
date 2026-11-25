package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class in7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public /* synthetic */ Object j;
    public final /* synthetic */ m7h k;
    public final /* synthetic */ Function2 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ in7(m7h m7hVar, Function2 function2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = m7hVar;
        this.l = function2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Function2 function2 = this.l;
        m7h m7hVar = this.k;
        switch (b) {
            case 0:
                in7 in7Var = new in7(m7hVar, function2, continuation, (byte) 0);
                in7Var.j = obj;
                return in7Var;
            default:
                in7 in7Var2 = new in7(m7hVar, function2, continuation, (byte) 1);
                in7Var2.j = obj;
                return in7Var2;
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
        return ((in7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r1.invoke(r2, r9) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007c, code lost:
    
        if (r1.invoke(r0, r9) == r7) goto L34;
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
            kotlin.jvm.functions.Function2 r1 = r9.l
            m7h r2 = r9.k
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r4 = 1
            r5 = 2
            r6 = 0
            switch(r0) {
                case 0: goto L4a;
                default: goto Le;
            }
        Le:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r7 = r9.i
            if (r7 == 0) goto L28
            if (r7 == r4) goto L20
            if (r7 != r5) goto L1c
            defpackage.hzg.W(r10)
            goto L47
        L1c:
            defpackage.k530.f(r3)
            goto L49
        L20:
            java.lang.Object r2 = r9.j
            to6 r2 = (defpackage.to6) r2
            defpackage.hzg.W(r10)
            goto L3b
        L28:
            defpackage.hzg.W(r10)
            java.lang.Object r10 = r9.j
            to6 r10 = (defpackage.to6) r10
            r9.j = r10
            r9.i = r4
            java.lang.Object r2 = r2.w(r9)
            if (r2 != r0) goto L3a
            goto L45
        L3a:
            r2 = r10
        L3b:
            r9.j = r6
            r9.i = r5
            java.lang.Object r9 = r1.invoke(r2, r9)
            if (r9 != r0) goto L47
        L45:
            r6 = r0
            goto L49
        L47:
            kotlin.Unit r6 = kotlin.Unit.a
        L49:
            return r6
        L4a:
            java.lang.Object r0 = r9.j
            to6 r0 = (defpackage.to6) r0
            vo6 r7 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r8 = r9.i
            if (r8 == 0) goto L64
            if (r8 == r4) goto L60
            if (r8 != r5) goto L5c
            defpackage.hzg.W(r10)
            goto L80
        L5c:
            defpackage.k530.f(r3)
            goto L82
        L60:
            defpackage.hzg.W(r10)
            goto L74
        L64:
            defpackage.hzg.W(r10)
            if (r2 == 0) goto L74
            r9.j = r0
            r9.i = r4
            java.lang.Object r10 = defpackage.cn3.z(r2, r9)
            if (r10 != r7) goto L74
            goto L7e
        L74:
            r9.j = r6
            r9.i = r5
            java.lang.Object r9 = r1.invoke(r0, r9)
            if (r9 != r7) goto L80
        L7e:
            r6 = r7
            goto L82
        L80:
            kotlin.Unit r6 = kotlin.Unit.a
        L82:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
