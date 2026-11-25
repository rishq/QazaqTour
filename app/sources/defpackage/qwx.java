package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qwx extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ long i;
    public final /* synthetic */ swx j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qwx(long j, swx swxVar, Continuation continuation) {
        super(2, continuation);
        this.i = j;
        this.j = swxVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new qwx(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((qwx) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (defpackage.cn1.I(8, r10) == r0) goto L15;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r10.h
            r2 = 8
            long r4 = r10.i
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L1f
            if (r1 == r7) goto L1b
            if (r1 != r6) goto L14
            defpackage.hzg.W(r11)
            goto L36
        L14:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            r10 = 0
            return r10
        L1b:
            defpackage.hzg.W(r11)
            goto L2d
        L1f:
            defpackage.hzg.W(r11)
            long r8 = r4 - r2
            r10.h = r7
            java.lang.Object r11 = defpackage.cn1.I(r8, r10)
            if (r11 != r0) goto L2d
            goto L35
        L2d:
            r10.h = r6
            java.lang.Object r11 = defpackage.cn1.I(r2, r10)
            if (r11 != r0) goto L36
        L35:
            return r0
        L36:
            swx r10 = r10.j
            d74 r10 = r10.d
            if (r10 == 0) goto L4b
            ect r11 = defpackage.gct.c
            androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException r11 = new androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException
            r11.<init>(r4)
            fct r0 = new fct
            r0.<init>(r11)
            r10.resumeWith(r0)
        L4b:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qwx.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
