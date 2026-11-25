package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ul4 extends lwx implements Function2 {
    public byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ yl4 j;
    public final /* synthetic */ long k;
    public final /* synthetic */ long l;
    public final /* synthetic */ long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul4(yl4 yl4Var, long j, long j2, long j3, Continuation continuation) {
        super(2, continuation);
        this.j = yl4Var;
        this.k = j;
        this.l = j2;
        this.m = j3;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        ul4 ul4Var = new ul4(this.j, this.k, this.l, this.m, continuation);
        ul4Var.i = obj;
        return ul4Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ul4) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        if (r1.emit(r4, r13) == r0) goto L19;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r13.h
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L16
            java.lang.Object r0 = r13.i
            to6 r0 = (defpackage.to6) r0
            defpackage.hzg.W(r14)
            r14 = r0
            goto L5c
        L16:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            return r2
        L1c:
            java.lang.Object r1 = r13.i
            to6 r1 = (defpackage.to6) r1
            defpackage.hzg.W(r14)
            r14 = r1
            goto L39
        L25:
            defpackage.hzg.W(r14)
            java.lang.Object r14 = r13.i
            to6 r14 = (defpackage.to6) r14
            r13.i = r14
            r13.h = r4
            r4 = 200(0xc8, double:9.9E-322)
            java.lang.Object r1 = defpackage.cn1.I(r4, r13)
            if (r1 != r0) goto L39
            goto L5b
        L39:
            qil r4 = new qil
            yl4 r1 = r13.j
            sl4 r5 = r1.d
            if (r5 == 0) goto L44
            long r5 = r5.b
            goto L46
        L44:
            r5 = 0
        L46:
            long r7 = r13.k
            long r9 = r13.l
            long r11 = r13.m
            r4.<init>(r5, r7, r9, r11)
            rhl r1 = r1.c
            r13.i = r14
            r13.h = r3
            java.lang.Object r1 = r1.emit(r4, r13)
            if (r1 != r0) goto L5c
        L5b:
            return r0
        L5c:
            yl4 r13 = r13.j
            monitor-enter(r14)
            r13.e = r2     // Catch: java.lang.Throwable -> L65
            monitor-exit(r14)
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        L65:
            r0 = move-exception
            r13 = r0
            monitor-exit(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
