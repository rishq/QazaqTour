package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gav extends lwx implements Function2 {
    public Function0 h;
    public byte i;
    public final /* synthetic */ Integer j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ m1i l;
    public final /* synthetic */ w5x m;
    public final /* synthetic */ e1i n;
    public final /* synthetic */ Function0 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gav(Integer num, boolean z, m1i m1iVar, w5x w5xVar, e1i e1iVar, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.j = num;
        this.k = z;
        this.l = m1iVar;
        this.m = w5xVar;
        this.n = e1iVar;
        this.o = function0;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new gav(this.j, this.k, this.l, this.m, this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((gav) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0094, code lost:
    
        if (defpackage.e1i.i(r5, r10, r9) == r0) goto L31;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r9.i
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L18
            if (r1 != r2) goto L11
            defpackage.hzg.W(r10)
            goto L97
        L11:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            r9 = 0
            return r9
        L18:
            kotlin.jvm.functions.Function0 r9 = r9.h
            defpackage.hzg.W(r10)
            goto L80
        L1e:
            defpackage.hzg.W(r10)
            java.lang.Integer r10 = r9.j
            if (r10 == 0) goto L97
            int r10 = r10.intValue()
            boolean r1 = r9.k
            w5x r4 = r9.m
            e1i r5 = r9.n
            if (r1 == 0) goto L84
            m1i r1 = r9.l
            y3h r2 = r1.d()
            java.util.ArrayList r2 = r2.e
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r2 = r2.iterator()
        L42:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L54
            java.lang.Object r7 = r2.next()
            boolean r8 = r7 instanceof defpackage.w9v
            if (r8 == 0) goto L42
            r6.add(r7)
            goto L42
        L54:
            java.lang.Object r10 = kotlin.collections.CollectionsKt.W(r10, r6)
            w9v r10 = (defpackage.w9v) r10
            if (r10 == 0) goto L97
            y3h r1 = r1.d()
            java.util.ArrayList r1 = r1.e
            int r10 = r1.indexOf(r10)
            if (r10 < 0) goto L97
            java.lang.Object r1 = r4.getValue()
            java.util.List r1 = (java.util.List) r1
            int r10 = defpackage.d8j.A(r10, r1)
            kotlin.jvm.functions.Function0 r1 = r9.o
            r9.h = r1
            r9.i = r3
            java.lang.Object r9 = defpackage.e1i.i(r5, r10, r9)
            if (r9 != r0) goto L7f
            goto L96
        L7f:
            r9 = r1
        L80:
            r9.invoke()
            goto L97
        L84:
            java.lang.Object r1 = r4.getValue()
            java.util.List r1 = (java.util.List) r1
            int r10 = defpackage.d8j.A(r10, r1)
            r9.i = r2
            java.lang.Object r9 = defpackage.e1i.i(r5, r10, r9)
            if (r9 != r0) goto L97
        L96:
            return r0
        L97:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gav.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
