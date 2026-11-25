package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cwj extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public final /* synthetic */ gxj j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cwj(gxj gxjVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = gxjVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        gxj gxjVar = this.j;
        switch (b) {
            case 0:
                return new cwj(gxjVar, continuation, (byte) 0);
            default:
                return new cwj(gxjVar, continuation, (byte) 1);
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
        return ((cwj) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        if (kotlin.Unit.a == r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0093, code lost:
    
        if (r10.emit(defpackage.oxj.a, r9) == r0) goto L38;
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
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            gxj r2 = r9.j
            r3 = 1
            r4 = 2
            r5 = 0
            switch(r0) {
                case 0: goto L63;
                default: goto Lc;
            }
        Lc:
            e6x r0 = r2.H1
            vo6 r6 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r7 = r9.i
            r8 = 3
            if (r7 == 0) goto L2b
            if (r7 == r3) goto L27
            if (r7 == r4) goto L23
            if (r7 != r8) goto L1f
            defpackage.hzg.W(r10)
            goto L60
        L1f:
            defpackage.k530.f(r1)
            goto L62
        L23:
            defpackage.hzg.W(r10)
            goto L50
        L27:
            defpackage.hzg.W(r10)
            goto L3d
        L2b:
            defpackage.hzg.W(r10)
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            r9.i = r3
            r0.getClass()
            r0.m(r5, r10)
            kotlin.Unit r10 = kotlin.Unit.a
            if (r10 != r6) goto L3d
            goto L5e
        L3d:
            s0o r10 = r2.u
            boolean r10 = r10.isConnected()
            if (r10 != 0) goto L60
            r9.i = r4
            r1 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r10 = defpackage.cn1.I(r1, r9)
            if (r10 != r6) goto L50
            goto L5e
        L50:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r9.i = r8
            r0.getClass()
            r0.m(r5, r10)
            kotlin.Unit r9 = kotlin.Unit.a
            if (r9 != r6) goto L60
        L5e:
            r5 = r6
            goto L62
        L60:
            kotlin.Unit r5 = kotlin.Unit.a
        L62:
            return r5
        L63:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r6 = r9.i
            if (r6 == 0) goto L79
            if (r6 == r3) goto L75
            if (r6 != r4) goto L71
            defpackage.hzg.W(r10)
            goto L97
        L71:
            defpackage.k530.f(r1)
            goto L99
        L75:
            defpackage.hzg.W(r10)
            goto L89
        L79:
            defpackage.hzg.W(r10)
            m4w r10 = r2.z1
            r9.i = r3
            f9d r1 = defpackage.f9d.a
            java.lang.Object r10 = r10.emit(r1, r9)
            if (r10 != r0) goto L89
            goto L95
        L89:
            m4w r10 = r2.L
            r9.i = r4
            oxj r1 = defpackage.oxj.a
            java.lang.Object r9 = r10.emit(r1, r9)
            if (r9 != r0) goto L97
        L95:
            r5 = r0
            goto L99
        L97:
            kotlin.Unit r5 = kotlin.Unit.a
        L99:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cwj.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
