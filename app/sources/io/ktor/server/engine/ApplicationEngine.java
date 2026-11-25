package io.ktor.server.engine;

import defpackage.hzg;
import defpackage.k530;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.pi9;
import defpackage.to6;
import defpackage.vo6;
import io.ktor.server.application.ApplicationEnvironment;
import io.ktor.server.engine.internal.ApplicationUtilsJvmKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u0018J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH&¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lio/ktor/server/engine/ApplicationEngine;", "", "", "Lio/ktor/server/engine/EngineConnectorConfig;", "resolvedConnectors", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "wait", "start", "(Z)Lio/ktor/server/engine/ApplicationEngine;", "startSuspend", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "gracePeriodMillis", "timeoutMillis", "", "stop", "(JJ)V", "stopSuspend", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/server/application/ApplicationEnvironment;", "getEnvironment", "()Lio/ktor/server/application/ApplicationEnvironment;", "environment", "Configuration", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ApplicationEngine {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\f\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u0010R\"\u0010\u0014\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR(\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lio/ktor/server/engine/ApplicationEngine$Configuration;", "", "<init>", "()V", "other", "", "takeFrom", "(Lio/ktor/server/engine/ApplicationEngine$Configuration;)V", "", "parallelism", "I", "getParallelism", "()I", "connectionGroupSize", "getConnectionGroupSize", "setConnectionGroupSize", "(I)V", "workerGroupSize", "getWorkerGroupSize", "setWorkerGroupSize", "callGroupSize", "getCallGroupSize", "setCallGroupSize", "", "shutdownGracePeriod", "J", "getShutdownGracePeriod", "()J", "setShutdownGracePeriod", "(J)V", "shutdownTimeout", "getShutdownTimeout", "setShutdownTimeout", "", "Lio/ktor/server/engine/EngineConnectorConfig;", "connectors", "Ljava/util/List;", "getConnectors", "()Ljava/util/List;", "setConnectors", "(Ljava/util/List;)V", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class Configuration {
        private int callGroupSize;
        private int connectionGroupSize;
        private List<EngineConnectorConfig> connectors;
        private final int parallelism;
        private long shutdownGracePeriod;
        private long shutdownTimeout;
        private int workerGroupSize;

        public Configuration() {
            int iAvailableProcessorsBridge = ApplicationUtilsJvmKt.availableProcessorsBridge();
            this.parallelism = iAvailableProcessorsBridge;
            this.connectionGroupSize = (iAvailableProcessorsBridge / 2) + 1;
            this.workerGroupSize = (iAvailableProcessorsBridge / 2) + 1;
            this.callGroupSize = iAvailableProcessorsBridge;
            this.shutdownGracePeriod = 1000L;
            this.shutdownTimeout = 5000L;
            this.connectors = new ArrayList();
        }

        public final int getCallGroupSize() {
            return this.callGroupSize;
        }

        public final int getConnectionGroupSize() {
            return this.connectionGroupSize;
        }

        public final List<EngineConnectorConfig> getConnectors() {
            return this.connectors;
        }

        public final int getParallelism() {
            return this.parallelism;
        }

        public final long getShutdownGracePeriod() {
            return this.shutdownGracePeriod;
        }

        public final long getShutdownTimeout() {
            return this.shutdownTimeout;
        }

        public final int getWorkerGroupSize() {
            return this.workerGroupSize;
        }

        public final void setCallGroupSize(int i) {
            this.callGroupSize = i;
        }

        public final void setConnectionGroupSize(int i) {
            this.connectionGroupSize = i;
        }

        public final void setConnectors(List<EngineConnectorConfig> list) {
            list.getClass();
            this.connectors = list;
        }

        public final void setShutdownGracePeriod(long j) {
            this.shutdownGracePeriod = j;
        }

        public final void setShutdownTimeout(long j) {
            this.shutdownTimeout = j;
        }

        public final void setWorkerGroupSize(int i) {
            this.workerGroupSize = i;
        }

        public final void takeFrom(Configuration other) {
            other.getClass();
            this.connectionGroupSize = other.connectionGroupSize;
            this.workerGroupSize = other.workerGroupSize;
            this.callGroupSize = other.callGroupSize;
            this.shutdownGracePeriod = other.shutdownGracePeriod;
            this.shutdownTimeout = other.shutdownTimeout;
            this.connectors.addAll(other.connectors);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ ApplicationEngine start$default(ApplicationEngine applicationEngine, boolean z, int i, Object obj) {
            if (obj != null) {
                k530.o("Super calls with default arguments not supported in this target, function: start");
                return null;
            }
            if ((i & 1) != 0) {
                z = false;
            }
            return applicationEngine.start(z);
        }

        public static Object startSuspend(ApplicationEngine applicationEngine, boolean z, Continuation<? super ApplicationEngine> continuation) {
            return ln1.K0(ApplicationUtilsJvmKt.getIOBridge(pi9.a), applicationEngine.new AnonymousClass2(z, null), continuation);
        }

        public static /* synthetic */ Object startSuspend$default(ApplicationEngine applicationEngine, boolean z, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                k530.o("Super calls with default arguments not supported in this target, function: startSuspend");
                return null;
            }
            if ((i & 1) != 0) {
                z = false;
            }
            return applicationEngine.startSuspend(z, continuation);
        }

        public static /* synthetic */ void stop$default(ApplicationEngine applicationEngine, long j, long j2, int i, Object obj) {
            if (obj != null) {
                k530.o("Super calls with default arguments not supported in this target, function: stop");
                return;
            }
            if ((i & 1) != 0) {
                j = 500;
            }
            if ((i & 2) != 0) {
                j2 = 500;
            }
            applicationEngine.stop(j, j2);
        }

        public static Object stopSuspend(ApplicationEngine applicationEngine, long j, long j2, Continuation<? super Unit> continuation) {
            Object objK0 = ln1.K0(ApplicationUtilsJvmKt.getIOBridge(pi9.a), applicationEngine.new C04042(j, j2, null), continuation);
            return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
        }

        public static /* synthetic */ Object stopSuspend$default(ApplicationEngine applicationEngine, long j, long j2, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                k530.o("Super calls with default arguments not supported in this target, function: stopSuspend");
                return null;
            }
            if ((i & 1) != 0) {
                j = 500;
            }
            if ((i & 2) != 0) {
                j2 = 500;
            }
            return applicationEngine.stopSuspend(j, j2, continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.ApplicationEngine$startSuspend$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "Lio/ktor/server/engine/ApplicationEngine;", "<anonymous>", "(Lto6;)Lio/ktor/server/engine/ApplicationEngine;"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.server.engine.ApplicationEngine$startSuspend$2", f = "ApplicationEngine.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends lwx implements Function2<to6, Continuation<? super ApplicationEngine>, Object> {
        final /* synthetic */ boolean $wait;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$wait = z;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ApplicationEngine.this.new AnonymousClass2(this.$wait, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super ApplicationEngine> continuation) {
            return ((AnonymousClass2) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label == 0) {
                hzg.W(obj);
                return ApplicationEngine.this.start(this.$wait);
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.ApplicationEngine$stopSuspend$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.server.engine.ApplicationEngine$stopSuspend$2", f = "ApplicationEngine.kt", l = {}, m = "invokeSuspend")
    public static final class C04042 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $gracePeriodMillis;
        final /* synthetic */ long $timeoutMillis;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04042(long j, long j2, Continuation<? super C04042> continuation) {
            super(2, continuation);
            this.$gracePeriodMillis = j;
            this.$timeoutMillis = j2;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ApplicationEngine.this.new C04042(this.$gracePeriodMillis, this.$timeoutMillis, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((C04042) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            ApplicationEngine.this.stop(this.$gracePeriodMillis, this.$timeoutMillis);
            return Unit.a;
        }
    }

    ApplicationEnvironment getEnvironment();

    Object resolvedConnectors(Continuation<? super List<? extends EngineConnectorConfig>> continuation);

    ApplicationEngine start(boolean wait);

    Object startSuspend(boolean z, Continuation<? super ApplicationEngine> continuation);

    void stop(long gracePeriodMillis, long timeoutMillis);

    Object stopSuspend(long j, long j2, Continuation<? super Unit> continuation);
}
