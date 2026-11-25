package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ba8 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public byte j;
    public /* synthetic */ Object k;
    public Object l;
    public Object m;
    public Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba8(cls clsVar, ca8 ca8Var, Object obj, boolean z, Continuation continuation) {
        super(2, continuation);
        this.m = clsVar;
        this.o = ca8Var;
        this.n = obj;
        this.i = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                ba8 ba8Var = new ba8((cls) this.m, (ca8) obj2, this.n, this.i, continuation);
                ba8Var.k = obj;
                return ba8Var;
            case 1:
                ba8 ba8Var2 = new ba8((g4k) obj2, continuation);
                ba8Var2.k = obj;
                return ba8Var2;
            default:
                ba8 ba8Var3 = new ba8((o38) obj2, this.i, continuation);
                ba8Var3.k = obj;
                return ba8Var3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ba8) create((cb30) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ba8) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ba8) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:72:0x020d  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0129, code lost:
    
        if (r9.b(r20) == r11) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01ca, code lost:
    
        if (r5 == r3) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0283, code lost:
    
        if (r6.b(r1, r20) == r9) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v6, types: [m7h] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object, y1x] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [m7h] */
    /* JADX WARN: Type inference failed for: r3v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v18 */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba8.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba8(g4k g4kVar, Continuation continuation) {
        super(2, continuation);
        this.o = g4kVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba8(o38 o38Var, boolean z, Continuation continuation) {
        super(2, continuation);
        this.o = o38Var;
        this.i = z;
    }
}
