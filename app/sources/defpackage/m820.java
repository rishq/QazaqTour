package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m820 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public add i;
    public byte j;
    public /* synthetic */ Object k;
    public final /* synthetic */ v820 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m820(byte b, v820 v820Var, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.l = v820Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        v820 v820Var = this.l;
        switch (b) {
            case 0:
                m820 m820Var = new m820((byte) 0, v820Var, continuation);
                m820Var.k = obj;
                return m820Var;
            default:
                m820 m820Var2 = new m820((byte) 1, v820Var, continuation);
                m820Var2.k = obj;
                return m820Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((m820) create(addVar, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        if (r0.emit(r15, r14) == r6) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
    
        if (r0.emit(r15, r14) == r6) goto L31;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            byte r0 = r14.h
            v820 r1 = r14.l
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r3 = 1
            r4 = 2
            r5 = 0
            switch(r0) {
                case 0: goto L58;
                default: goto Lc;
            }
        Lc:
            java.lang.Object r0 = r14.k
            add r0 = (defpackage.add) r0
            vo6 r6 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r7 = r14.j
            r12 = 0
            if (r7 == 0) goto L29
            if (r7 == r3) goto L23
            if (r7 != r4) goto L1f
            defpackage.hzg.W(r15)
            goto L55
        L1f:
            defpackage.k530.f(r2)
            goto L57
        L23:
            add r0 = r14.i
            defpackage.hzg.W(r15)
            goto L47
        L29:
            defpackage.hzg.W(r15)
            qwe r9 = r1.g
            long r10 = r1.o
            r14.k = r12
            r14.i = r0
            r14.j = r3
            r9.getClass()
            ii1 r8 = new ii1
            r13 = 11
            r8.<init>(r9, r10, r12, r13)
            java.lang.Object r15 = r9.k1(r8, r14)
            if (r15 != r6) goto L47
            goto L53
        L47:
            r14.k = r12
            r14.i = r12
            r14.j = r4
            java.lang.Object r14 = r0.emit(r15, r14)
            if (r14 != r6) goto L55
        L53:
            r5 = r6
            goto L57
        L55:
            kotlin.Unit r5 = kotlin.Unit.a
        L57:
            return r5
        L58:
            java.lang.Object r0 = r14.k
            add r0 = (defpackage.add) r0
            vo6 r6 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r7 = r14.j
            if (r7 == 0) goto L74
            if (r7 == r3) goto L6e
            if (r7 != r4) goto L6a
            defpackage.hzg.W(r15)
            goto La2
        L6a:
            defpackage.k530.f(r2)
            goto La4
        L6e:
            add r0 = r14.i
            defpackage.hzg.W(r15)
            goto L94
        L74:
            defpackage.hzg.W(r15)
            zye r8 = r1.f
            long r9 = r1.o
            mb20 r11 = r1.p
            r14.k = r5
            r14.i = r0
            r14.j = r3
            r8.getClass()
            yye r7 = new yye
            r12 = 0
            r13 = 0
            r7.<init>(r8, r9, r11, r12, r13)
            java.lang.Object r15 = r8.k1(r7, r14)
            if (r15 != r6) goto L94
            goto La0
        L94:
            r14.k = r5
            r14.i = r5
            r14.j = r4
            java.lang.Object r14 = r0.emit(r15, r14)
            if (r14 != r6) goto La2
        La0:
            r5 = r6
            goto La4
        La2:
            kotlin.Unit r5 = kotlin.Unit.a
        La4:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m820.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
