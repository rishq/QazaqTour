package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rfk extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ sfk i;
    public final /* synthetic */ long j;
    public final /* synthetic */ boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rfk(sfk sfkVar, long j, boolean z, Continuation continuation) {
        super(2, continuation);
        this.i = sfkVar;
        this.j = j;
        this.k = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new rfk(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((rfk) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        if (r9 == r0) goto L17;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r8.h
            r2 = 0
            long r3 = r8.j
            sfk r5 = r8.i
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L1f
            if (r1 == r7) goto L1b
            if (r1 != r6) goto L15
            defpackage.hzg.W(r9)
            goto L45
        L15:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r2
        L1b:
            defpackage.hzg.W(r9)
            goto L2b
        L1f:
            defpackage.hzg.W(r9)
            r8.h = r7
            java.lang.Object r9 = r5.e0(r3, r8)
            if (r9 != r0) goto L2b
            goto L44
        L2b:
            b40 r9 = (defpackage.b40) r9
            if (r9 == 0) goto L4a
            boolean r1 = r8.k
            r9.setNavigatorDoNotDelete(r1)
            vf3 r9 = r5.n0(r9)
            nw3 r9 = defpackage.cn1.i(r9)
            r8.h = r6
            java.lang.Object r9 = defpackage.cn3.h0(r9, r8)
            if (r9 != r0) goto L45
        L44:
            return r0
        L45:
            b40 r9 = (defpackage.b40) r9
            if (r9 == 0) goto L4a
            return r9
        L4a:
            java.lang.String r8 = "Map with local ID "
            java.lang.String r9 = " does not exist"
            defpackage.b31.g(r8, r9, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rfk.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
