package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s4x extends lwx implements y3e {
    public byte h;
    public /* synthetic */ add i;
    public /* synthetic */ int j;
    public final /* synthetic */ t4x k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4x(t4x t4xVar, Continuation continuation) {
        super(3, continuation);
        this.k = t4xVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        s4x s4xVar = new s4x(this.k, (Continuation) obj3);
        s4xVar.i = (add) obj;
        s4xVar.j = iIntValue;
        return s4xVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (r3.emit(r15, r14) == r5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        if (r3.emit(r15, r14) == r5) goto L34;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            t4x r0 = r14.k
            long r1 = r0.c
            add r3 = r14.i
            int r4 = r14.j
            vo6 r5 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r6 = r14.h
            r7 = 0
            r8 = 5
            r9 = 4
            r10 = 3
            r11 = 2
            r12 = 1
            if (r6 == 0) goto L35
            if (r6 == r12) goto L31
            if (r6 == r11) goto L2d
            if (r6 == r10) goto L29
            if (r6 == r9) goto L25
            if (r6 != r8) goto L1f
            goto L31
        L1f:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r14)
            return r7
        L25:
            defpackage.hzg.W(r15)
            goto L7a
        L29:
            defpackage.hzg.W(r15)
            goto L6d
        L2d:
            defpackage.hzg.W(r15)
            goto L58
        L31:
            defpackage.hzg.W(r15)
            goto L89
        L35:
            defpackage.hzg.W(r15)
            if (r4 <= 0) goto L49
            h5w r15 = defpackage.h5w.START
            r14.i = r7
            r14.j = r4
            r14.h = r12
            java.lang.Object r14 = r3.emit(r15, r14)
            if (r14 != r5) goto L89
            goto L88
        L49:
            long r12 = r0.b
            r14.i = r3
            r14.j = r4
            r14.h = r11
            java.lang.Object r15 = defpackage.cn1.I(r12, r14)
            if (r15 != r5) goto L58
            goto L88
        L58:
            r11 = 0
            int r15 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r15 <= 0) goto L7a
            h5w r15 = defpackage.h5w.STOP
            r14.i = r3
            r14.j = r4
            r14.h = r10
            java.lang.Object r15 = r3.emit(r15, r14)
            if (r15 != r5) goto L6d
            goto L88
        L6d:
            r14.i = r3
            r14.j = r4
            r14.h = r9
            java.lang.Object r15 = defpackage.cn1.I(r1, r14)
            if (r15 != r5) goto L7a
            goto L88
        L7a:
            h5w r15 = defpackage.h5w.STOP_AND_RESET_REPLAY_CACHE
            r14.i = r7
            r14.j = r4
            r14.h = r8
            java.lang.Object r14 = r3.emit(r15, r14)
            if (r14 != r5) goto L89
        L88:
            return r5
        L89:
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
