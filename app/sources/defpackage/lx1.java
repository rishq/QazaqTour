package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lx1 extends lwx implements y3e {
    public final /* synthetic */ byte h = 2;
    public add i;
    public byte j;
    public /* synthetic */ add k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx1(Continuation continuation, vie vieVar, ky1 ky1Var) {
        super(3, continuation);
        this.m = vieVar;
        this.n = ky1Var;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.m;
        add addVar = (add) obj;
        switch (b) {
            case 0:
                lx1 lx1Var = new lx1((Continuation) obj3, (vie) obj4, (ky1) this.n);
                lx1Var.k = addVar;
                lx1Var.l = obj2;
                return lx1Var.invokeSuspend(Unit.a);
            case 1:
                lx1 lx1Var2 = new lx1((Function1) obj4, (Function2) this.n, (Continuation) obj3);
                lx1Var2.k = addVar;
                lx1Var2.l = (quq) obj2;
                return lx1Var2.invokeSuspend(Unit.a);
            default:
                lx1 lx1Var3 = new lx1((dfs) obj4, (Continuation) obj3);
                lx1Var3.k = addVar;
                lx1Var3.l = obj2;
                return lx1Var3.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a8, code lost:
    
        if (defpackage.uq50.B(r1, r2, r23) == r8) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e9, code lost:
    
        if (((kotlin.jvm.functions.Function1) r3).invoke(r23) == r9) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010d, code lost:
    
        if (defpackage.uq50.B(r1, (defpackage.ycd) r3, r23) == r9) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0171, code lost:
    
        if (r1 == r10) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01dc, code lost:
    
        if (r1 == r10) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01ef, code lost:
    
        if (defpackage.uq50.B(r8, (defpackage.ycd) r3, r23) == r10) goto L74;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx1(dfs dfsVar, Continuation continuation) {
        super(3, continuation);
        this.m = dfsVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx1(Function1 function1, Function2 function2, Continuation continuation) {
        super(3, continuation);
        this.m = function1;
        this.n = function2;
    }
}
