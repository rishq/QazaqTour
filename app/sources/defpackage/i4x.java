package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i4x extends lwx implements Function2 {
    public add h;
    public byte i;
    public /* synthetic */ Object j;
    public final /* synthetic */ n4x k;
    public final /* synthetic */ php l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4x(n4x n4xVar, php phpVar, Continuation continuation) {
        super(2, continuation);
        this.k = n4xVar;
        this.l = phpVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        i4x i4xVar = new i4x(this.k, this.l, continuation);
        i4xVar.j = obj;
        return i4xVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((i4x) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        if (r0.emit(r9, r8) == r1) goto L15;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.j
            add r0 = (defpackage.add) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r8.i
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L21
            if (r2 == r4) goto L1b
            if (r2 != r3) goto L15
            defpackage.hzg.W(r9)
            goto L4b
        L15:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r5
        L1b:
            add r0 = r8.h
            defpackage.hzg.W(r9)
            goto L3e
        L21:
            defpackage.hzg.W(r9)
            php r9 = r8.l
            long r6 = r9.a
            r8.j = r5
            r8.h = r0
            r8.i = r4
            n4x r9 = r8.k
            io6 r2 = r9.f
            k4x r4 = new k4x
            r4.<init>(r9, r6, r5)
            java.lang.Object r9 = defpackage.ln1.K0(r2, r4, r8)
            if (r9 != r1) goto L3e
            goto L4a
        L3e:
            r8.j = r5
            r8.h = r5
            r8.i = r3
            java.lang.Object r8 = r0.emit(r9, r8)
            if (r8 != r1) goto L4b
        L4a:
            return r1
        L4b:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i4x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
