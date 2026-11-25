package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a47 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public byte j;
    public Object k;
    public Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a47(b40 b40Var, Long l, boolean z, sfk sfkVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 7;
        this.k = b40Var;
        this.l = l;
        this.i = z;
        this.m = sfkVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new a47(this.i, this.l, obj2, continuation, (byte) 0);
            case 1:
                return new a47((v4b) this.k, (p5b) this.l, (isp) obj2, continuation);
            case 2:
                return new a47((mnb) this.k, (kx50) this.l, this.j, (n3l) obj2, continuation);
            case 3:
                a47 a47Var = new a47(obj2, this.i, continuation, (byte) 3);
                a47Var.l = obj;
                return a47Var;
            case 4:
                return new a47(this.i, (hsf) this.k, (hrf) this.l, (ksf) obj2, continuation, (byte) 4);
            case 5:
                return new a47(this.i, (zyh) this.k, (u2d) this.l, (m4f) obj2, continuation, (byte) 5);
            case 6:
                return new a47((bl20) obj2, continuation, (byte) 6);
            case 7:
                return new a47((b40) this.k, (Long) this.l, this.i, (sfk) obj2, continuation);
            case 8:
                a47 a47Var2 = new a47(this.i, (ecf) obj2, continuation);
                a47Var2.l = obj;
                return a47Var2;
            case 9:
                a47 a47Var3 = new a47((bl20) obj2, continuation, (byte) 9);
                a47Var3.l = obj;
                return a47Var3;
            case 10:
                return new a47(this.i, this.l, obj2, continuation, (byte) 10);
            case 11:
                a47 a47Var4 = new a47((pd00) this.l, (de00) obj2, this.i, continuation);
                a47Var4.k = obj;
                return a47Var4;
            default:
                a47 a47Var5 = new a47(obj2, this.i, continuation, (byte) 12);
                a47Var5.l = obj;
                return a47Var5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((a47) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((a47) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((a47) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((a47) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((a47) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((a47) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((a47) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((a47) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((a47) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((a47) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((a47) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((a47) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((a47) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:130:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:134:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:137:0x0312  */
    /* JADX WARN: Code duplicated, block: B:174:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:218:0x0507  */
    /* JADX WARN: Code duplicated, block: B:297:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:301:0x0702  */
    /* JADX WARN: Code duplicated, block: B:308:0x072c  */
    /* JADX WARN: Code duplicated, block: B:346:0x087c  */
    /* JADX WARN: Code duplicated, block: B:348:0x0889  */
    /* JADX WARN: Code duplicated, block: B:362:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:407:0x099a  */
    /* JADX WARN: Code duplicated, block: B:409:0x09bb  */
    /* JADX WARN: Code duplicated, block: B:411:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:419:0x02cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:420:0x02ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:452:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:454:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:465:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02f2, code lost:
    
        if (r0 == r10) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0383, code lost:
    
        if (defpackage.uq50.r(r3, r5, r31) == r1) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x03d4, code lost:
    
        if (defpackage.uq50.B(r0, r5, r31) == r1) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03ff, code lost:
    
        if (r0.emit(r2, r31) == r1) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0441, code lost:
    
        if (r1 == r0) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x044e, code lost:
    
        if (r1 == r0) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
    
        if (r0.emit(r2, r31) == r1) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0596, code lost:
    
        if (r0 == r10) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x05e1, code lost:
    
        if (r4 == r3) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x05ee, code lost:
    
        if (r4 == r3) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x05f2, code lost:
    
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0935, code lost:
    
        if (r1.d(r6, r31) == r2) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x021e, code lost:
    
        if (r3.emit(r0, r31) == r5) goto L96;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:407:0x099a, please report this as an issue */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instruction units count: 2562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a47.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a47(v4b v4bVar, p5b p5bVar, isp ispVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 1;
        this.k = v4bVar;
        this.l = p5bVar;
        this.m = ispVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a47(mnb mnbVar, kx50 kx50Var, int i, n3l n3lVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.k = mnbVar;
        this.l = kx50Var;
        this.j = i;
        this.m = n3lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a47(pd00 pd00Var, de00 de00Var, boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 11;
        this.l = pd00Var;
        this.m = de00Var;
        this.i = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a47(bl20 bl20Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.m = bl20Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a47(Object obj, boolean z, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.m = obj;
        this.i = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a47(boolean z, ecf ecfVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 8;
        this.i = z;
        this.m = ecfVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a47(boolean z, Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = z;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a47(boolean z, Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = z;
        this.l = obj;
        this.m = obj2;
    }
}
