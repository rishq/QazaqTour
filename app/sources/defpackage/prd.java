package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class prd extends act implements Function2 {
    public byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ CoroutineContext j;
    public final /* synthetic */ Function2 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public prd(CoroutineContext coroutineContext, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.j = coroutineContext;
        this.k = function2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        prd prdVar = new prd(this.j, this.k, continuation);
        prdVar.i = obj;
        return prdVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((prd) create((swx) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:38|21|(2:24|25)|34) */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        if (r9 == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
    
        r1 = r9;
        r9 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006f, code lost:
    
        if (r9 == r0) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, swx] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, swx] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9 */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0058 -> B:12:0x0027). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x006f -> B:12:0x0027). Please report as a decompilation issue!!! */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r8.h
            kotlin.coroutines.CoroutineContext r2 = r8.j
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L33
            if (r1 == r5) goto L2b
            if (r1 == r4) goto L20
            if (r1 != r3) goto L19
            java.lang.Object r1 = r8.i
            swx r1 = (defpackage.swx) r1
            defpackage.hzg.W(r9)
            goto L27
        L19:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            r8 = 0
            return r8
        L20:
            java.lang.Object r1 = r8.i
            swx r1 = (defpackage.swx) r1
            defpackage.hzg.W(r9)     // Catch: java.util.concurrent.CancellationException -> L29
        L27:
            r9 = r1
            goto L3a
        L29:
            r9 = move-exception
            goto L5f
        L2b:
            java.lang.Object r1 = r8.i
            swx r1 = (defpackage.swx) r1
            defpackage.hzg.W(r9)     // Catch: java.util.concurrent.CancellationException -> L29
            goto L4e
        L33:
            defpackage.hzg.W(r9)
            java.lang.Object r9 = r8.i
            swx r9 = (defpackage.swx) r9
        L3a:
            boolean r1 = defpackage.cn3.c0(r2)
            if (r1 == 0) goto L73
            kotlin.jvm.functions.Function2 r1 = r8.k     // Catch: java.util.concurrent.CancellationException -> L5b
            r8.i = r9     // Catch: java.util.concurrent.CancellationException -> L5b
            r8.h = r5     // Catch: java.util.concurrent.CancellationException -> L5b
            java.lang.Object r1 = r1.invoke(r9, r8)     // Catch: java.util.concurrent.CancellationException -> L5b
            if (r1 != r0) goto L4d
            goto L71
        L4d:
            r1 = r9
        L4e:
            r8.i = r1     // Catch: java.util.concurrent.CancellationException -> L29
            r8.h = r4     // Catch: java.util.concurrent.CancellationException -> L29
            nsq r9 = defpackage.nsq.Final     // Catch: java.util.concurrent.CancellationException -> L29
            java.lang.Object r9 = defpackage.bb20.i(r1, r9, r8)     // Catch: java.util.concurrent.CancellationException -> L29
            if (r9 != r0) goto L27
            goto L71
        L5b:
            r1 = move-exception
            r7 = r1
            r1 = r9
            r9 = r7
        L5f:
            boolean r6 = defpackage.cn3.c0(r2)
            if (r6 == 0) goto L72
            r8.i = r1
            r8.h = r3
            nsq r9 = defpackage.nsq.Final
            java.lang.Object r9 = defpackage.bb20.i(r1, r9, r8)
            if (r9 != r0) goto L27
        L71:
            return r0
        L72:
            throw r9
        L73:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.prd.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
