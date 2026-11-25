package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ik2 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public Object j;
    public Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ik2(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return new ik2((pk2) this.j, (String) this.k, (String) obj2, continuation, (byte) 0);
            case 1:
                return new ik2((n4d) this.j, (CoroutineContext) this.k, (esv) obj2, continuation, (byte) 1);
            case 2:
                return new ik2((gxj) obj2, continuation);
            case 3:
                ik2 ik2Var = new ik2((CoroutineContext) this.k, (ycd) obj2, continuation, (byte) 3);
                ik2Var.j = obj;
                return ik2Var;
            default:
                ik2 ik2Var2 = new ik2((h810) this.k, (h810) obj2, continuation, (byte) 4);
                ik2Var2.j = obj;
                return ik2Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ik2) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ik2) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ik2) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((ik2) create((ybr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ik2) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0101  */
    /* JADX WARN: Code duplicated, block: B:57:0x010a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:63:0x0134  */
    /* JADX WARN: Code duplicated, block: B:64:0x0136  */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0269, code lost:
    
        if (r8.k(r4, r7, r2, r22) == r9) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        if (defpackage.hzg.f(r1, r4, r22) == r2) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008b, code lost:
    
        if (r3.collect(r1, r22) == r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0099, code lost:
    
        if (defpackage.ln1.K0(r1, r8, r22) == r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ba, code lost:
    
        if (r8.b(r22) == r9) goto L91;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik2(gxj gxjVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.l = gxjVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ik2(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
    }
}
