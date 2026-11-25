package io.ktor.server.engine;

import defpackage.cn3;
import defpackage.ct10;
import defpackage.hct;
import defpackage.hzg;
import defpackage.k530;
import defpackage.le5;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.m7h;
import defpackage.n7h;
import defpackage.oo6;
import defpackage.pf8;
import defpackage.pi9;
import defpackage.to6;
import defpackage.vo6;
import defpackage.z0f;
import io.ktor.http.ContentType;
import io.ktor.server.application.Application;
import io.ktor.server.engine.internal.ApplicationUtilsJvmKt;
import io.ktor.utils.io.InternalAPI;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\u000f\u001a\u00020\u0006*\u00020\t2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\nH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/ktor/server/engine/ApplicationEngine;", "Lio/ktor/server/application/Application;", ContentType.Application.TYPE, "", "gracePeriodMillis", "timeoutMillis", "Lle5;", "stopServerOnCancellation", "(Lio/ktor/server/engine/ApplicationEngine;Lio/ktor/server/application/Application;JJ)Lle5;", "Lm7h;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "block", "launchOnCancellation", "(Lm7h;Lkotlin/jvm/functions/Function1;)Lle5;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EngineContextCancellationHelperKt {

    /* JADX INFO: renamed from: io.ktor.server.engine.EngineContextCancellationHelperKt$launchOnCancellation$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.server.engine.EngineContextCancellationHelperKt$launchOnCancellation$1", f = "EngineContextCancellationHelper.kt", l = {ct10.PHONENUMBER_FIELD_NUMBER, 48}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
        final /* synthetic */ le5 $completableJob;
        int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(le5 le5Var, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$completableJob = le5Var;
            this.$block = function1;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$completableJob, this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        
            if (((defpackage.u7h) r5).w(r4) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
        
            if (r5.invoke(r4) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
        
            return r0;
         */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L17
                if (r1 != r2) goto L10
                defpackage.hzg.W(r5)
                goto L48
            L10:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.k530.f(r4)
                r4 = 0
                return r4
            L17:
                int r1 = r4.I$0
                defpackage.hzg.W(r5)     // Catch: java.lang.Throwable -> L31
            L1c:
                r3 = r1
                goto L31
            L1e:
                defpackage.hzg.W(r5)
                le5 r5 = r4.$completableJob     // Catch: java.lang.Throwable -> L31
                r1 = 0
                r4.I$0 = r1     // Catch: java.lang.Throwable -> L31
                r4.label = r3     // Catch: java.lang.Throwable -> L31
                u7h r5 = (defpackage.u7h) r5     // Catch: java.lang.Throwable -> L31
                java.lang.Object r5 = r5.w(r4)     // Catch: java.lang.Throwable -> L31
                if (r5 != r0) goto L1c
                goto L47
            L31:
                if (r3 != 0) goto L3d
                le5 r5 = r4.$completableJob
                u7h r5 = (defpackage.u7h) r5
                boolean r5 = r5.isCancelled()
                if (r5 == 0) goto L48
            L3d:
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r5 = r4.$block
                r4.label = r2
                java.lang.Object r4 = r5.invoke(r4)
                if (r4 != r0) goto L48
            L47:
                return r0
            L48:
                kotlin.Unit r4 = kotlin.Unit.a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.engine.EngineContextCancellationHelperKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.EngineContextCancellationHelperKt$stopServerOnCancellation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.EngineContextCancellationHelperKt$stopServerOnCancellation$1", f = "EngineContextCancellationHelper.kt", l = {}, m = "invokeSuspend")
    public static final class C04141 extends lwx implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $gracePeriodMillis;
        final /* synthetic */ ApplicationEngine $this_stopServerOnCancellation;
        final /* synthetic */ long $timeoutMillis;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04141(ApplicationEngine applicationEngine, long j, long j2, Continuation<? super C04141> continuation) {
            super(1, continuation);
            this.$this_stopServerOnCancellation = applicationEngine;
            this.$gracePeriodMillis = j;
            this.$timeoutMillis = j2;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C04141(this.$this_stopServerOnCancellation, this.$gracePeriodMillis, this.$timeoutMillis, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C04141) create(continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            this.$this_stopServerOnCancellation.stop(this.$gracePeriodMillis, this.$timeoutMillis);
            return Unit.a;
        }
    }

    @InternalAPI
    public static final le5 launchOnCancellation(m7h m7hVar, Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        m7hVar.getClass();
        function1.getClass();
        n7h n7hVar = new n7h(m7hVar);
        ln1.f0(z0f.b, m7hVar.plus(ApplicationUtilsJvmKt.getIOBridge(pi9.a)).plus(new oo6("cancellation-watcher")), null, new AnonymousClass1(n7hVar, function1, null), 2);
        return n7hVar;
    }

    public static final le5 stopServerOnCancellation(ApplicationEngine applicationEngine, Application application, long j, long j2) {
        le5 le5VarLaunchOnCancellation;
        applicationEngine.getClass();
        application.getClass();
        m7h m7hVar = (m7h) application.getParentCoroutineContext().get(hct.j);
        return (m7hVar == null || (le5VarLaunchOnCancellation = launchOnCancellation(m7hVar, new C04141(applicationEngine, j, j2, null))) == null) ? cn3.h() : le5VarLaunchOnCancellation;
    }

    public static /* synthetic */ le5 stopServerOnCancellation$default(ApplicationEngine applicationEngine, Application application, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 50;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = 5000;
        }
        return stopServerOnCancellation(applicationEngine, application, j3, j2);
    }
}
