package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fo7 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public byte i;
    public Object j;
    public /* synthetic */ Object k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fo7(Function1 function1, j6b j6bVar, Object obj, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.k = function1;
        this.l = j6bVar;
        this.m = obj;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                fo7 fo7Var = new fo7((Continuation) obj3, (yq7) obj4, (byte) 0);
                fo7Var.k = (add) obj;
                fo7Var.l = (Object[]) obj2;
                return fo7Var.invokeSuspend(Unit.a);
            case 1:
                fo7 fo7Var2 = new fo7((a6b) this.k, (j6b) this.l, (x3b) obj4, (Continuation) obj3, (byte) 1);
                fo7Var2.j = (cd20) obj2;
                return fo7Var2.invokeSuspend(Unit.a);
            case 2:
                fo7 fo7Var3 = new fo7((Function1) this.k, (j6b) this.l, (ggc) obj4, (Continuation) obj3, (byte) 2);
                fo7Var3.j = (mf8) obj2;
                return fo7Var3.invokeSuspend(Unit.a);
            case 3:
                fo7 fo7Var4 = new fo7((a6b) this.k, (j6b) this.l, (isp) obj4, (Continuation) obj3, (byte) 3);
                fo7Var4.j = (ptp) obj2;
                return fo7Var4.invokeSuspend(Unit.a);
            case 4:
                fo7 fo7Var5 = new fo7((Continuation) obj3, (ov9) obj4, (byte) 4);
                fo7Var5.k = (add) obj;
                fo7Var5.l = obj2;
                return fo7Var5.invokeSuspend(Unit.a);
            case 5:
                fo7 fo7Var6 = new fo7((Continuation) obj3, (s7f) obj4, (byte) 5);
                fo7Var6.k = (add) obj;
                fo7Var6.l = obj2;
                return fo7Var6.invokeSuspend(Unit.a);
            case 6:
                fo7 fo7Var7 = new fo7((Continuation) obj3, (iqi) obj4, (byte) 6);
                fo7Var7.k = (add) obj;
                fo7Var7.l = obj2;
                return fo7Var7.invokeSuspend(Unit.a);
            default:
                fo7 fo7Var8 = new fo7((Continuation) obj3, (n1m) obj4, (byte) 7);
                fo7Var8.k = (add) obj;
                fo7Var8.l = (Object[]) obj2;
                return fo7Var8.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0321 A[LOOP:0: B:117:0x031b->B:119:0x0321, LOOP_END] */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x034d, code lost:
    
        if (defpackage.uq50.B(r1, r6, r4) == r3) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0398, code lost:
    
        if (r0 == r1) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x03f6, code lost:
    
        if (r0 == r1) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x044d, code lost:
    
        if (r0 == r1) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x051f, code lost:
    
        if (r0.emit(r1, r4) == r8) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014e, code lost:
    
        if (r12.emit(r0, r4) == r13) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01b8, code lost:
    
        if (defpackage.uq50.B(r6, (defpackage.ycd) r0, r4) == r8) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0253, code lost:
    
        if (defpackage.uq50.B(r0, (defpackage.ycd) r5, r4) == r2) goto L96;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r39) {
        /*
            Method dump skipped, instruction units count: 1336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo7.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fo7(Continuation continuation, Object obj, byte b) {
        super(3, continuation);
        this.h = b;
        this.m = obj;
    }
}
