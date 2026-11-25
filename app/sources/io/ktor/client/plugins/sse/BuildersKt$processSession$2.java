package io.ktor.client.plugins.sse;

import defpackage.fe5;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.to6;
import io.ktor.client.statement.HttpStatement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
@pf8(c = "io.ktor.client.plugins.sse.BuildersKt$processSession$2", f = "builders.kt", l = {1121, 1124, 1145, 1145}, m = "invokeSuspend")
public final class BuildersKt$processSession$2 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
    final /* synthetic */ fe5 $sessionDeferred;
    final /* synthetic */ HttpStatement $statement;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildersKt$processSession$2(HttpStatement httpStatement, fe5 fe5Var, Continuation<? super BuildersKt$processSession$2> continuation) {
        super(2, continuation);
        this.$statement = httpStatement;
        this.$sessionDeferred = fe5Var;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BuildersKt$processSession$2(this.$statement, this.$sessionDeferred, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
        return ((BuildersKt$processSession$2) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
        	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
        	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
        	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
        	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 4
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L50
            if (r1 == r3) goto L43
            r3 = 2
            if (r1 == r3) goto L2e
            r0 = 3
            if (r1 == r0) goto L25
            if (r1 == r2) goto L19
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            return r4
        L19:
            java.lang.Object r0 = r5.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            defpackage.hzg.W(r6)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L23
            goto L80
        L21:
            r6 = move-exception
            goto L88
        L23:
            r6 = move-exception
            goto L81
        L25:
            java.lang.Object r0 = r5.L$0
            kotlin.Unit r0 = (kotlin.Unit) r0
            defpackage.hzg.W(r6)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L23
            goto L9b
        L2e:
            java.lang.Object r1 = r5.L$2
            io.ktor.client.statement.HttpResponse r1 = (io.ktor.client.statement.HttpResponse) r1
            java.lang.Object r3 = r5.L$1
            fe5 r3 = (defpackage.fe5) r3
            java.lang.Object r3 = r5.L$0
            io.ktor.client.statement.HttpStatement r3 = (io.ktor.client.statement.HttpStatement) r3
            defpackage.hzg.W(r6)     // Catch: java.lang.Throwable -> L41
            kotlin.jvm.internal.Intrinsics.k()     // Catch: java.lang.Throwable -> L41
            throw r4     // Catch: java.lang.Throwable -> L41
        L41:
            r6 = move-exception
            goto L70
        L43:
            java.lang.Object r1 = r5.L$1
            fe5 r1 = (defpackage.fe5) r1
            java.lang.Object r1 = r5.L$0
            io.ktor.client.statement.HttpStatement r1 = (io.ktor.client.statement.HttpStatement) r1
            defpackage.hzg.W(r6)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L23
            r3 = r1
            goto L66
        L50:
            defpackage.hzg.W(r6)
            io.ktor.client.statement.HttpStatement r6 = r5.$statement     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L86
            fe5 r1 = r5.$sessionDeferred     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L86
            r5.L$0 = r6     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L23
            r5.L$1 = r1     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L23
            r5.label = r3     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L23
            java.lang.Object r1 = r6.fetchStreamingResponse(r5)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L23
            if (r1 != r0) goto L64
            goto L7e
        L64:
            r3 = r6
            r6 = r1
        L66:
            r1 = r6
            io.ktor.client.statement.HttpResponse r1 = (io.ktor.client.statement.HttpResponse) r1     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L23
            r1.getCall()     // Catch: java.lang.Throwable -> L41
            kotlin.jvm.internal.Intrinsics.k()     // Catch: java.lang.Throwable -> L41
            throw r4     // Catch: java.lang.Throwable -> L41
        L70:
            r5.L$0 = r6     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L23
            r5.L$1 = r4     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L23
            r5.L$2 = r4     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L23
            r5.label = r2     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L23
            java.lang.Object r1 = r3.cleanup(r1, r5)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L23
            if (r1 != r0) goto L7f
        L7e:
            return r0
        L7f:
            r0 = r6
        L80:
            throw r0     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L23
        L81:
            java.lang.Throwable r6 = io.ktor.client.utils.ExceptionUtilsJvmKt.unwrapCancellationException(r6)     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L86
            throw r6     // Catch: java.lang.Throwable -> L21 java.util.concurrent.CancellationException -> L86
        L86:
            r6 = move-exception
            goto L94
        L88:
            fe5 r5 = r5.$sessionDeferred
            java.lang.Throwable r6 = io.ktor.client.plugins.sse.BuildersKt.access$mapToSSEException(r4, r6)
            ge5 r5 = (defpackage.ge5) r5
            r5.f0(r6)
            goto L9b
        L94:
            fe5 r5 = r5.$sessionDeferred
            u7h r5 = (defpackage.u7h) r5
            r5.u(r6)
        L9b:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.BuildersKt$processSession$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
