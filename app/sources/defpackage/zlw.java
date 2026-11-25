package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zlw extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ cmw i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zlw(long j, cmw cmwVar, Continuation continuation) {
        super(2, continuation);
        this.i = cmwVar;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new zlw(this.j, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((zlw) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        if (r8 == r0) goto L25;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r7.h
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            cmw r6 = r7.i
            if (r1 == 0) goto L25
            if (r1 == r5) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L16
            defpackage.hzg.W(r8)
            goto L58
        L16:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            r7 = 0
            return r7
        L1d:
            defpackage.hzg.W(r8)
            goto L49
        L21:
            defpackage.hzg.W(r8)
            goto L33
        L25:
            defpackage.hzg.W(r8)
            tq1 r8 = r6.h
            r7.h = r5
            java.lang.Object r8 = r8.b(r7)
            if (r8 != r0) goto L33
            goto L57
        L33:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L3c
            goto L5e
        L3c:
            qxe r8 = r6.g
            r7.h = r4
            long r4 = r7.j
            java.lang.Object r8 = r8.a(r4, r7)
            if (r8 != r0) goto L49
            goto L57
        L49:
            v30 r8 = (defpackage.v30) r8
            if (r8 == 0) goto L5e
            long r1 = r8.a
            r7.h = r3
            java.lang.Object r8 = r6.d(r1, r7)
            if (r8 != r0) goto L58
        L57:
            return r0
        L58:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r2 = r8.booleanValue()
        L5e:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zlw.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
