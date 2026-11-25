package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hhv extends lwx implements Function2 {
    public add h;
    public byte i;
    public /* synthetic */ Object j;
    public final /* synthetic */ jhv k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hhv(jhv jhvVar, Continuation continuation) {
        super(2, continuation);
        this.k = jhvVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        hhv hhvVar = new hhv(this.k, continuation);
        hhvVar.j = obj;
        return hhvVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((hhv) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        if (defpackage.uq50.B(r0, (defpackage.ycd) r7, r6) == r1) goto L15;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.j
            add r0 = (defpackage.add) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r6.i
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L21
            if (r2 == r4) goto L1b
            if (r2 != r3) goto L15
            defpackage.hzg.W(r7)
            goto L49
        L15:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r5
        L1b:
            add r0 = r6.h
            defpackage.hzg.W(r7)
            goto L3a
        L21:
            defpackage.hzg.W(r7)
            jhv r7 = r6.k
            zoe r2 = r7.j
            com.alltrails.shared.premium.upsell.ui.embedded.EmbeddedUpsell$SelfManaged r7 = r7.i
            r6.j = r5
            r6.h = r0
            r6.i = r4
            r2.getClass()
            java.lang.Object r7 = r7.a(r2, r6)
            if (r7 != r1) goto L3a
            goto L48
        L3a:
            ycd r7 = (defpackage.ycd) r7
            r6.j = r5
            r6.h = r5
            r6.i = r3
            java.lang.Object r6 = defpackage.uq50.B(r0, r7, r6)
            if (r6 != r1) goto L49
        L48:
            return r1
        L49:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hhv.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
