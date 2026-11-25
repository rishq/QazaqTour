package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jv8 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public byte i;
    public /* synthetic */ Object j;
    public long k;
    public final /* synthetic */ long l;
    public Object m;
    public final /* synthetic */ Object n;
    public Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv8(g830 g830Var, vfe vfeVar, c2r c2rVar, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.m = g830Var;
        this.n = vfeVar;
        this.o = c2rVar;
        this.k = j;
        this.l = j2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                jv8 jv8Var = new jv8(this.l, (kv8) obj2, continuation);
                jv8Var.j = obj;
                return jv8Var;
            default:
                jv8 jv8Var2 = new jv8((g830) this.m, (vfe) obj2, (c2r) this.o, this.k, this.l, continuation);
                jv8Var2.j = obj;
                return jv8Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((jv8) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((jv8) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:103:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0096  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:75:0x015d  */
    /* JADX WARN: Code duplicated, block: B:76:0x015e A[Catch: all -> 0x017d, PHI: r2 r3 r4 r6
  0x015e: PHI (r2v11 ??) = (r2v5 ??), (r2v26 ??) binds: [B:54:0x00f7, B:74:0x015b] A[DONT_GENERATE, DONT_INLINE]
  0x015e: PHI (r3v10 java.util.Set) = (r3v2 java.util.Set), (r3v11 java.util.Set) binds: [B:54:0x00f7, B:74:0x015b] A[DONT_GENERATE, DONT_INLINE]
  0x015e: PHI (r4v9 java.lang.Object) = (r4v5 java.lang.Object), (r4v13 java.lang.Object) binds: [B:54:0x00f7, B:74:0x015b] A[DONT_GENERATE, DONT_INLINE]
  0x015e: PHI (r6v11 long) = (r6v3 long), (r6v16 long) binds: [B:54:0x00f7, B:74:0x015b] A[DONT_GENERATE, DONT_INLINE], TryCatch #6 {all -> 0x017d, blocks: (B:85:0x01b6, B:86:0x01c5, B:76:0x015e, B:78:0x0162, B:81:0x017f, B:73:0x014d), top: B:117:0x014d }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0162 A[Catch: all -> 0x017d, TryCatch #6 {all -> 0x017d, blocks: (B:85:0x01b6, B:86:0x01c5, B:76:0x015e, B:78:0x0162, B:81:0x017f, B:73:0x014d), top: B:117:0x014d }] */
    /* JADX WARN: Code duplicated, block: B:81:0x017f A[Catch: all -> 0x017d, TryCatch #6 {all -> 0x017d, blocks: (B:85:0x01b6, B:86:0x01c5, B:76:0x015e, B:78:0x0162, B:81:0x017f, B:73:0x014d), top: B:117:0x014d }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b5  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ac, code lost:
    
        if (r12.emit(r1, r22) == r13) goto L37;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x0162, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x017f, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v8, types: [kv8] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kv8] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object, kv8] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object, kv8] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v9, types: [long] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv8.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv8(long j, kv8 kv8Var, Continuation continuation) {
        super(2, continuation);
        this.l = j;
        this.n = kv8Var;
    }
}
