package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mm7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public final /* synthetic */ yq7 j;
    public final /* synthetic */ vie k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mm7(yq7 yq7Var, vie vieVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = yq7Var;
        this.k = vieVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        vie vieVar = this.k;
        yq7 yq7Var = this.j;
        switch (b) {
            case 0:
                return new mm7(yq7Var, vieVar, continuation, (byte) 0);
            default:
                return new mm7(yq7Var, vieVar, continuation, (byte) 1);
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
        return ((mm7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        if (r5.B6(r6, r10) == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        if (r5.D6(r6, r10) == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0083, code lost:
    
        if (r5.B6(r6, r10) == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008e, code lost:
    
        if (r5.D6(r6, r10) == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0099, code lost:
    
        if (r5.F6(r6, r10) == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a2, code lost:
    
        if (r5.E6(r6, r10) == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return r0;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            byte r0 = r10.h
            r1 = 0
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r3 = 1
            r4 = 2
            yq7 r5 = r10.j
            vie r6 = r10.k
            switch(r0) {
                case 0: goto L40;
                default: goto Le;
            }
        Le:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r7 = r10.i
            if (r7 == 0) goto L21
            if (r7 == r3) goto L1d
            if (r7 != r4) goto L19
            goto L1d
        L19:
            defpackage.k530.f(r2)
            goto L3f
        L1d:
            defpackage.hzg.W(r11)
            goto L3d
        L21:
            defpackage.hzg.W(r11)
            boolean r11 = r5.h7()
            if (r11 == 0) goto L33
            r10.i = r3
            java.lang.Object r10 = r5.B6(r6, r10)
            if (r10 != r0) goto L3d
            goto L3b
        L33:
            r10.i = r4
            java.lang.Object r10 = r5.D6(r6, r10)
            if (r10 != r0) goto L3d
        L3b:
            r1 = r0
            goto L3f
        L3d:
            kotlin.Unit r1 = kotlin.Unit.a
        L3f:
            return r1
        L40:
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r7 = r10.i
            r8 = 4
            r9 = 3
            if (r7 == 0) goto L59
            if (r7 == r3) goto L55
            if (r7 == r4) goto L55
            if (r7 == r9) goto L55
            if (r7 != r8) goto L51
            goto L55
        L51:
            defpackage.k530.f(r2)
            goto La8
        L55:
            defpackage.hzg.W(r11)
            goto La6
        L59:
            defpackage.hzg.W(r11)
            br7 r11 = r5.Z6()
            int r11 = r11.b
            r1 = 0
            if (r11 != 0) goto L67
            r11 = r3
            goto L68
        L67:
            r11 = r1
        L68:
            br7 r2 = r5.Z6()
            int r7 = r2.b
            tfg r2 = r2.a
            int r2 = defpackage.iz4.i(r2)
            if (r7 != r2) goto L77
            r1 = r3
        L77:
            boolean r2 = r5.h7()
            if (r2 == 0) goto L86
            r10.i = r3
            java.lang.Object r10 = r5.B6(r6, r10)
            if (r10 != r0) goto La6
            goto La4
        L86:
            if (r1 == 0) goto L91
            r10.i = r4
            java.lang.Object r10 = r5.D6(r6, r10)
            if (r10 != r0) goto La6
            goto La4
        L91:
            if (r11 == 0) goto L9c
            r10.i = r9
            java.lang.Object r10 = r5.F6(r6, r10)
            if (r10 != r0) goto La6
            goto La4
        L9c:
            r10.i = r8
            java.lang.Object r10 = r5.E6(r6, r10)
            if (r10 != r0) goto La6
        La4:
            r1 = r0
            goto La8
        La6:
            kotlin.Unit r1 = kotlin.Unit.a
        La8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
