package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y6w extends lwx implements y3e {
    public byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ boolean j;
    public final /* synthetic */ c7w k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6w(c7w c7wVar, Continuation continuation) {
        super(3, continuation);
        this.k = c7wVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        y6w y6wVar = new y6w(this.k, (Continuation) obj3);
        y6wVar.i = zBooleanValue;
        y6wVar.j = zBooleanValue2;
        return y6wVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        if (kotlin.Unit.a == r2) goto L18;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            boolean r0 = r8.i
            boolean r1 = r8.j
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r8.h
            r4 = 0
            c7w r5 = r8.k
            r6 = 2
            r7 = 1
            if (r3 == 0) goto L21
            if (r3 == r7) goto L1d
            if (r3 != r6) goto L17
            defpackage.hzg.W(r9)
            goto L4e
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r4
        L1d:
            defpackage.hzg.W(r9)
            goto L39
        L21:
            defpackage.hzg.W(r9)
            if (r1 == 0) goto L4e
            if (r0 == 0) goto L4e
            lgl r9 = r5.c
            br9 r3 = r5.f
            r8.i = r0
            r8.j = r1
            r8.h = r7
            java.lang.Object r9 = r9.a(r3, r8)
            if (r9 != r2) goto L39
            goto L4d
        L39:
            e6x r9 = r5.g
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r8.i = r0
            r8.j = r1
            r8.h = r6
            r9.getClass()
            r9.m(r4, r3)
            kotlin.Unit r8 = kotlin.Unit.a
            if (r8 != r2) goto L4e
        L4d:
            return r2
        L4e:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y6w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
