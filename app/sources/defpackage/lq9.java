package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lq9 extends act implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public /* synthetic */ Object j;
    public Object k;
    public final /* synthetic */ b4e l;
    public final /* synthetic */ Function2 m;
    public final /* synthetic */ Function0 n;
    public final /* synthetic */ b4e o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq9(ga9 ga9Var, zt1 zt1Var, Function2 function2, Function0 function0, qk qkVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.k = ga9Var;
        this.l = zt1Var;
        this.m = function2;
        this.n = function0;
        this.o = qkVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Function0 function0 = this.n;
        Function2 function2 = this.m;
        b4e b4eVar = this.o;
        b4e b4eVar2 = this.l;
        switch (b) {
            case 0:
                lq9 lq9Var = new lq9((ga9) this.k, (zt1) b4eVar2, this.m, this.n, (qk) b4eVar, continuation);
                lq9Var.j = obj;
                return lq9Var;
            case 1:
                lq9 lq9Var2 = new lq9((Function1) b4eVar2, function2, function0, (Function0) b4eVar, continuation, (byte) 1);
                lq9Var2.j = obj;
                return lq9Var2;
            default:
                lq9 lq9Var3 = new lq9((Function1) b4eVar2, function2, function0, (Function0) b4eVar, continuation, (byte) 2);
                lq9Var3.j = obj;
                return lq9Var3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        swx swxVar = (swx) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((lq9) create(swxVar, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0130  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a9, code lost:
    
        if (r0 == r9) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0175, code lost:
    
        if (r0 == r14) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01d9, code lost:
    
        if (defpackage.tq9.n(r0, (defpackage.ssq) r1, (defpackage.ga9) r17.k, (defpackage.zt1) r10, r17.m, r17.n, (defpackage.qk) r6, r17) == r8) goto L70;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lq9.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lq9(Function1 function1, Function2 function2, Function0 function0, Function0 function3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = function1;
        this.m = function2;
        this.n = function0;
        this.o = function3;
    }
}
