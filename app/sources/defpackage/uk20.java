package defpackage;

import android.view.View;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uk20 extends act implements Function2 {
    public byte h;
    public /* synthetic */ Object i;
    final /* synthetic */ View j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk20(View view, Continuation continuation) {
        super(2, continuation);
        this.j = view;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        uk20 uk20Var = new uk20(this.j, continuation);
        uk20Var.i = obj;
        return uk20Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((uk20) create((plv) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        if (r1.b(new defpackage.jr00(new defpackage.lk20((android.view.ViewGroup) r6)), r5) == r0) goto L17;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r5.h
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L17
            if (r1 != r3) goto L11
            defpackage.hzg.W(r6)
            goto L54
        L11:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            return r2
        L17:
            java.lang.Object r1 = r5.i
            plv r1 = (defpackage.plv) r1
            defpackage.hzg.W(r6)
            goto L34
        L1f:
            defpackage.hzg.W(r6)
            java.lang.Object r6 = r5.i
            r1 = r6
            plv r1 = (defpackage.plv) r1
            android.view.View r6 = r5.j
            r5.i = r1
            r5.h = r4
            vo6 r6 = r1.a(r6, r5)
            if (r6 != r0) goto L34
            goto L53
        L34:
            android.view.View r6 = r5.j
            boolean r4 = r6 instanceof android.view.ViewGroup
            if (r4 == 0) goto L54
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r5.i = r2
            r5.h = r3
            r1.getClass()
            jr00 r2 = new jr00
            lk20 r3 = new lk20
            r3.<init>(r6)
            r2.<init>(r3)
            java.lang.Object r5 = r1.b(r2, r5)
            if (r5 != r0) goto L54
        L53:
            return r0
        L54:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk20.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
