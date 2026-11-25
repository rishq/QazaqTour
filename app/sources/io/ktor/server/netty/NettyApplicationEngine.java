package io.ktor.server.netty;

import ch.qos.logback.core.CoreConstants;
import defpackage.ge5;
import defpackage.hzg;
import defpackage.io6;
import defpackage.j0b;
import defpackage.jz4;
import defpackage.k530;
import defpackage.l0b;
import defpackage.le5;
import defpackage.lwx;
import defpackage.m0b;
import defpackage.m4m;
import defpackage.myh;
import defpackage.n7h;
import defpackage.pf8;
import defpackage.vbh;
import defpackage.vo6;
import defpackage.xvh;
import defpackage.y3e;
import defpackage.y9a;
import io.ktor.events.Events;
import io.ktor.events.EventsKt;
import io.ktor.server.application.Application;
import io.ktor.server.application.ApplicationEnvironment;
import io.ktor.server.application.DefaultApplicationEventsKt;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.engine.BaseApplicationEngine;
import io.ktor.server.engine.DefaultUncaughtExceptionHandler;
import io.ktor.server.engine.EngineConnectorConfig;
import io.ktor.server.engine.EngineConnectorConfigJvmKt;
import io.ktor.server.engine.EngineContextCancellationHelperKt;
import io.ktor.server.engine.EnginePipeline;
import io.ktor.server.netty.NettyApplicationEngine;
import io.ktor.util.network.NetworkAddressJvmKt;
import io.ktor.util.pipeline.InvalidPhaseException;
import io.ktor.util.pipeline.PipelineContext;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoopGroup;
import io.netty.handler.codec.http.HttpServerCodec;
import io.netty.util.concurrent.Future;
import java.net.BindException;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001NB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u0010.\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*R\u001b\u00102\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b0\u00101R\u001b\u00105\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b4\u0010*R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010(\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010(\u001a\u0004\b=\u0010>R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001e\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR!\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00110C8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bG\u0010(\u001a\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lio/ktor/server/netty/NettyApplicationEngine;", "Lio/ktor/server/engine/BaseApplicationEngine;", "Lio/ktor/server/application/ApplicationEnvironment;", "environment", "Lio/ktor/events/Events;", "monitor", "", "developmentMode", "Lio/ktor/server/netty/NettyApplicationEngine$Configuration;", "configuration", "Lkotlin/Function0;", "Lio/ktor/server/application/Application;", "applicationProvider", "<init>", "(Lio/ktor/server/application/ApplicationEnvironment;Lio/ktor/events/Events;ZLio/ktor/server/netty/NettyApplicationEngine$Configuration;Lkotlin/jvm/functions/Function0;)V", "Lio/ktor/server/engine/EngineConnectorConfig;", "connector", "Lio/netty/bootstrap/ServerBootstrap;", "createBootstrap", "(Lio/ktor/server/engine/EngineConnectorConfig;)Lio/netty/bootstrap/ServerBootstrap;", "", "terminate", "()V", "wait", "start", "(Z)Lio/ktor/server/netty/NettyApplicationEngine;", "", "gracePeriodMillis", "timeoutMillis", "stop", "(JJ)V", "", "toString", "()Ljava/lang/String;", "Lio/ktor/server/netty/NettyApplicationEngine$Configuration;", "getConfiguration", "()Lio/ktor/server/netty/NettyApplicationEngine$Configuration;", "Lkotlin/jvm/functions/Function0;", "Lio/netty/channel/EventLoopGroup;", "connectionEventGroup$delegate", "Lxvh;", "getConnectionEventGroup", "()Lio/netty/channel/EventLoopGroup;", "connectionEventGroup", "workerEventGroup$delegate", "getWorkerEventGroup", "workerEventGroup", "customBootstrap$delegate", "getCustomBootstrap", "()Lio/netty/bootstrap/ServerBootstrap;", "customBootstrap", "callEventGroup$delegate", "getCallEventGroup", "callEventGroup", "Lio6;", "nettyDispatcher$delegate", "getNettyDispatcher", "()Lio6;", "nettyDispatcher", "Ll0b;", "workerDispatcher$delegate", "getWorkerDispatcher", "()Ll0b;", "workerDispatcher", "Lle5;", "cancellationJob", "Lle5;", "", "Lio/netty/channel/Channel;", "channels", "Ljava/util/List;", "bootstraps$delegate", "getBootstraps$ktor_server_netty", "()Ljava/util/List;", "bootstraps", "Lkotlin/coroutines/CoroutineContext;", "userContext", "Lkotlin/coroutines/CoroutineContext;", "Configuration", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NettyApplicationEngine extends BaseApplicationEngine {
    private final Function0<Application> applicationProvider;

    /* JADX INFO: renamed from: bootstraps$delegate, reason: from kotlin metadata */
    private final xvh bootstraps;

    /* JADX INFO: renamed from: callEventGroup$delegate, reason: from kotlin metadata */
    private final xvh callEventGroup;
    private le5 cancellationJob;
    private List<? extends Channel> channels;
    private final Configuration configuration;

    /* JADX INFO: renamed from: connectionEventGroup$delegate, reason: from kotlin metadata */
    private final xvh connectionEventGroup;

    /* JADX INFO: renamed from: customBootstrap$delegate, reason: from kotlin metadata */
    private final xvh customBootstrap;

    /* JADX INFO: renamed from: nettyDispatcher$delegate, reason: from kotlin metadata */
    private final xvh nettyDispatcher;
    private final CoroutineContext userContext;

    /* JADX INFO: renamed from: workerDispatcher$delegate, reason: from kotlin metadata */
    private final xvh workerDispatcher;

    /* JADX INFO: renamed from: workerEventGroup$delegate, reason: from kotlin metadata */
    private final xvh workerEventGroup;

    /* JADX INFO: renamed from: io.ktor.server.netty.NettyApplicationEngine$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/server/application/PipelineCall;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.netty.NettyApplicationEngine$1", f = "NettyApplicationEngine.kt", l = {244}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements y3e {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.y3e
        public final Object invoke(PipelineContext<Unit, PipelineCall> pipelineContext, Unit unit, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = pipelineContext;
            return anonymousClass1.invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                PipelineCall pipelineCall = (PipelineCall) ((PipelineContext) this.L$0).getContext();
                NettyApplicationCall nettyApplicationCall = pipelineCall instanceof NettyApplicationCall ? (NettyApplicationCall) pipelineCall : null;
                if (nettyApplicationCall != null) {
                    this.label = 1;
                    if (nettyApplicationCall.finish$ktor_server_netty(this) == vo6Var) {
                        return vo6Var;
                    }
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R3\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015¢\u0006\u0002\b\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\t\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\rR\"\u0010\"\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\t\u001a\u0004\b#\u0010\u000b\"\u0004\b$\u0010\rR\"\u0010%\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0010\u001a\u0004\b&\u0010\u0012\"\u0004\b'\u0010\u0014R\"\u0010(\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\t\u001a\u0004\b)\u0010\u000b\"\u0004\b*\u0010\rR\"\u0010+\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\t\u001a\u0004\b,\u0010\u000b\"\u0004\b-\u0010\rR\"\u0010.\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\t\u001a\u0004\b/\u0010\u000b\"\u0004\b0\u0010\rR\"\u00101\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0010\u001a\u0004\b2\u0010\u0012\"\u0004\b3\u0010\u0014R(\u00105\u001a\b\u0012\u0004\u0012\u00020\u0004048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R3\u0010<\u001a\u0013\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00170\u0015¢\u0006\u0002\b\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010\u001a\u001a\u0004\b=\u0010\u001c\"\u0004\b>\u0010\u001e¨\u0006?"}, d2 = {"Lio/ktor/server/netty/NettyApplicationEngine$Configuration;", "Lio/ktor/server/engine/BaseApplicationEngine$Configuration;", "<init>", "()V", "Lio/netty/handler/codec/http/HttpServerCodec;", "defaultHttpServerCodec", "()Lio/netty/handler/codec/http/HttpServerCodec;", "", "runningLimit", "I", "getRunningLimit", "()I", "setRunningLimit", "(I)V", "", "shareWorkGroup", "Z", "getShareWorkGroup", "()Z", "setShareWorkGroup", "(Z)V", "Lkotlin/Function1;", "Lio/netty/bootstrap/ServerBootstrap;", "", "Lr5c;", "configureBootstrap", "Lkotlin/jvm/functions/Function1;", "getConfigureBootstrap", "()Lkotlin/jvm/functions/Function1;", "setConfigureBootstrap", "(Lkotlin/jvm/functions/Function1;)V", "responseWriteTimeoutSeconds", "getResponseWriteTimeoutSeconds", "setResponseWriteTimeoutSeconds", "requestReadTimeoutSeconds", "getRequestReadTimeoutSeconds", "setRequestReadTimeoutSeconds", "tcpKeepAlive", "getTcpKeepAlive", "setTcpKeepAlive", "maxInitialLineLength", "getMaxInitialLineLength", "setMaxInitialLineLength", "maxHeaderSize", "getMaxHeaderSize", "setMaxHeaderSize", "maxChunkSize", "getMaxChunkSize", "setMaxChunkSize", "enableHttp2", "getEnableHttp2", "setEnableHttp2", "Lkotlin/Function0;", "httpServerCodec", "Lkotlin/jvm/functions/Function0;", "getHttpServerCodec", "()Lkotlin/jvm/functions/Function0;", "setHttpServerCodec", "(Lkotlin/jvm/functions/Function0;)V", "Lio/netty/channel/ChannelPipeline;", "channelPipelineConfig", "getChannelPipelineConfig", "setChannelPipelineConfig", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Configuration extends BaseApplicationEngine.Configuration {
        private int requestReadTimeoutSeconds;
        private boolean shareWorkGroup;
        private boolean tcpKeepAlive;
        private int runningLimit = 32;
        private Function1<? super ServerBootstrap, Unit> configureBootstrap = new j0b(21);
        private int responseWriteTimeoutSeconds = 10;
        private int maxInitialLineLength = 4096;
        private int maxHeaderSize = 8192;
        private int maxChunkSize = 8192;
        private boolean enableHttp2 = true;
        private Function0<HttpServerCodec> httpServerCodec = new NettyApplicationEngine$Configuration$httpServerCodec$1(this);
        private Function1<? super ChannelPipeline, Unit> channelPipelineConfig = new j0b(22);

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit channelPipelineConfig$lambda$1(ChannelPipeline channelPipeline) {
            channelPipeline.getClass();
            return Unit.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit configureBootstrap$lambda$0(ServerBootstrap serverBootstrap) {
            serverBootstrap.getClass();
            return Unit.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final HttpServerCodec defaultHttpServerCodec() {
            return new HttpServerCodec(this.maxInitialLineLength, this.maxHeaderSize, this.maxChunkSize);
        }

        public final Function1<ChannelPipeline, Unit> getChannelPipelineConfig() {
            return this.channelPipelineConfig;
        }

        public final Function1<ServerBootstrap, Unit> getConfigureBootstrap() {
            return this.configureBootstrap;
        }

        public final boolean getEnableHttp2() {
            return this.enableHttp2;
        }

        public final Function0<HttpServerCodec> getHttpServerCodec() {
            return this.httpServerCodec;
        }

        public final int getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public final int getMaxHeaderSize() {
            return this.maxHeaderSize;
        }

        public final int getMaxInitialLineLength() {
            return this.maxInitialLineLength;
        }

        public final int getRequestReadTimeoutSeconds() {
            return this.requestReadTimeoutSeconds;
        }

        public final int getResponseWriteTimeoutSeconds() {
            return this.responseWriteTimeoutSeconds;
        }

        public final int getRunningLimit() {
            return this.runningLimit;
        }

        public final boolean getShareWorkGroup() {
            return this.shareWorkGroup;
        }

        public final boolean getTcpKeepAlive() {
            return this.tcpKeepAlive;
        }

        public final void setChannelPipelineConfig(Function1<? super ChannelPipeline, Unit> function1) {
            function1.getClass();
            this.channelPipelineConfig = function1;
        }

        public final void setConfigureBootstrap(Function1<? super ServerBootstrap, Unit> function1) {
            function1.getClass();
            this.configureBootstrap = function1;
        }

        public final void setEnableHttp2(boolean z) {
            this.enableHttp2 = z;
        }

        public final void setHttpServerCodec(Function0<HttpServerCodec> function0) {
            function0.getClass();
            this.httpServerCodec = function0;
        }

        public final void setMaxChunkSize(int i) {
            this.maxChunkSize = i;
        }

        public final void setMaxHeaderSize(int i) {
            this.maxHeaderSize = i;
        }

        public final void setMaxInitialLineLength(int i) {
            this.maxInitialLineLength = i;
        }

        public final void setRequestReadTimeoutSeconds(int i) {
            this.requestReadTimeoutSeconds = i;
        }

        public final void setResponseWriteTimeoutSeconds(int i) {
            this.responseWriteTimeoutSeconds = i;
        }

        public final void setRunningLimit(int i) {
            this.runningLimit = i;
        }

        public final void setShareWorkGroup(boolean z) {
            this.shareWorkGroup = z;
        }

        public final void setTcpKeepAlive(boolean z) {
            this.tcpKeepAlive = z;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NettyApplicationEngine(ApplicationEnvironment applicationEnvironment, Events events, boolean z, Configuration configuration, Function0<Application> function0) throws InvalidPhaseException {
        super(applicationEnvironment, events, z, null, 8, null);
        applicationEnvironment.getClass();
        events.getClass();
        configuration.getClass();
        function0.getClass();
        this.configuration = configuration;
        this.applicationProvider = function0;
        final byte b = 0;
        this.connectionEventGroup = myh.b(new Function0(this) { // from class: cwm
            public final /* synthetic */ NettyApplicationEngine c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                NettyApplicationEngine nettyApplicationEngine = this.c;
                switch (b2) {
                    case 0:
                        return NettyApplicationEngine.connectionEventGroup_delegate$lambda$0(nettyApplicationEngine);
                    case 1:
                        return NettyApplicationEngine.workerEventGroup_delegate$lambda$2(nettyApplicationEngine);
                    case 2:
                        return NettyApplicationEngine.customBootstrap_delegate$lambda$3(nettyApplicationEngine);
                    case 3:
                        return NettyApplicationEngine.callEventGroup_delegate$lambda$4(nettyApplicationEngine);
                    case 4:
                        return NettyApplicationEngine.workerDispatcher_delegate$lambda$6(nettyApplicationEngine);
                    default:
                        return NettyApplicationEngine.bootstraps_delegate$lambda$7(nettyApplicationEngine);
                }
            }
        });
        final byte b2 = 1;
        this.workerEventGroup = myh.b(new Function0(this) { // from class: cwm
            public final /* synthetic */ NettyApplicationEngine c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                NettyApplicationEngine nettyApplicationEngine = this.c;
                switch (b3) {
                    case 0:
                        return NettyApplicationEngine.connectionEventGroup_delegate$lambda$0(nettyApplicationEngine);
                    case 1:
                        return NettyApplicationEngine.workerEventGroup_delegate$lambda$2(nettyApplicationEngine);
                    case 2:
                        return NettyApplicationEngine.customBootstrap_delegate$lambda$3(nettyApplicationEngine);
                    case 3:
                        return NettyApplicationEngine.callEventGroup_delegate$lambda$4(nettyApplicationEngine);
                    case 4:
                        return NettyApplicationEngine.workerDispatcher_delegate$lambda$6(nettyApplicationEngine);
                    default:
                        return NettyApplicationEngine.bootstraps_delegate$lambda$7(nettyApplicationEngine);
                }
            }
        });
        final byte b3 = 2;
        this.customBootstrap = myh.b(new Function0(this) { // from class: cwm
            public final /* synthetic */ NettyApplicationEngine c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                NettyApplicationEngine nettyApplicationEngine = this.c;
                switch (b4) {
                    case 0:
                        return NettyApplicationEngine.connectionEventGroup_delegate$lambda$0(nettyApplicationEngine);
                    case 1:
                        return NettyApplicationEngine.workerEventGroup_delegate$lambda$2(nettyApplicationEngine);
                    case 2:
                        return NettyApplicationEngine.customBootstrap_delegate$lambda$3(nettyApplicationEngine);
                    case 3:
                        return NettyApplicationEngine.callEventGroup_delegate$lambda$4(nettyApplicationEngine);
                    case 4:
                        return NettyApplicationEngine.workerDispatcher_delegate$lambda$6(nettyApplicationEngine);
                    default:
                        return NettyApplicationEngine.bootstraps_delegate$lambda$7(nettyApplicationEngine);
                }
            }
        });
        final byte b4 = 3;
        this.callEventGroup = myh.b(new Function0(this) { // from class: cwm
            public final /* synthetic */ NettyApplicationEngine c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                NettyApplicationEngine nettyApplicationEngine = this.c;
                switch (b5) {
                    case 0:
                        return NettyApplicationEngine.connectionEventGroup_delegate$lambda$0(nettyApplicationEngine);
                    case 1:
                        return NettyApplicationEngine.workerEventGroup_delegate$lambda$2(nettyApplicationEngine);
                    case 2:
                        return NettyApplicationEngine.customBootstrap_delegate$lambda$3(nettyApplicationEngine);
                    case 3:
                        return NettyApplicationEngine.callEventGroup_delegate$lambda$4(nettyApplicationEngine);
                    case 4:
                        return NettyApplicationEngine.workerDispatcher_delegate$lambda$6(nettyApplicationEngine);
                    default:
                        return NettyApplicationEngine.bootstraps_delegate$lambda$7(nettyApplicationEngine);
                }
            }
        });
        this.nettyDispatcher = myh.b(new m4m((byte) 21));
        final byte b5 = 4;
        this.workerDispatcher = myh.b(new Function0(this) { // from class: cwm
            public final /* synthetic */ NettyApplicationEngine c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b5;
                NettyApplicationEngine nettyApplicationEngine = this.c;
                switch (b6) {
                    case 0:
                        return NettyApplicationEngine.connectionEventGroup_delegate$lambda$0(nettyApplicationEngine);
                    case 1:
                        return NettyApplicationEngine.workerEventGroup_delegate$lambda$2(nettyApplicationEngine);
                    case 2:
                        return NettyApplicationEngine.customBootstrap_delegate$lambda$3(nettyApplicationEngine);
                    case 3:
                        return NettyApplicationEngine.callEventGroup_delegate$lambda$4(nettyApplicationEngine);
                    case 4:
                        return NettyApplicationEngine.workerDispatcher_delegate$lambda$6(nettyApplicationEngine);
                    default:
                        return NettyApplicationEngine.bootstraps_delegate$lambda$7(nettyApplicationEngine);
                }
            }
        });
        final byte b6 = 5;
        this.bootstraps = myh.b(new Function0(this) { // from class: cwm
            public final /* synthetic */ NettyApplicationEngine c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b7 = b6;
                NettyApplicationEngine nettyApplicationEngine = this.c;
                switch (b7) {
                    case 0:
                        return NettyApplicationEngine.connectionEventGroup_delegate$lambda$0(nettyApplicationEngine);
                    case 1:
                        return NettyApplicationEngine.workerEventGroup_delegate$lambda$2(nettyApplicationEngine);
                    case 2:
                        return NettyApplicationEngine.customBootstrap_delegate$lambda$3(nettyApplicationEngine);
                    case 3:
                        return NettyApplicationEngine.callEventGroup_delegate$lambda$4(nettyApplicationEngine);
                    case 4:
                        return NettyApplicationEngine.workerDispatcher_delegate$lambda$6(nettyApplicationEngine);
                    default:
                        return NettyApplicationEngine.bootstraps_delegate$lambda$7(nettyApplicationEngine);
                }
            }
        });
        this.userContext = ((Application) function0.invoke()).getParentCoroutineContext().plus(getNettyDispatcher()).plus(NettyApplicationCallHandler.INSTANCE.getCallHandlerCoroutineName$ktor_server_netty()).plus(new DefaultUncaughtExceptionHandler(applicationEnvironment.getLog()));
        getPipeline().insertPhaseAfter(EnginePipeline.INSTANCE.getCall(), NettyApplicationEngineKt.AFTER_CALL_PHASE);
        getPipeline().intercept(NettyApplicationEngineKt.AFTER_CALL_PHASE, new AnonymousClass1(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List bootstraps_delegate$lambda$7(NettyApplicationEngine nettyApplicationEngine) {
        List<EngineConnectorConfig> connectors = nettyApplicationEngine.configuration.getConnectors();
        ArrayList arrayList = new ArrayList(jz4.q(10, connectors));
        Iterator<T> it = connectors.iterator();
        while (it.hasNext()) {
            arrayList.add(nettyApplicationEngine.createBootstrap((EngineConnectorConfig) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventLoopGroup callEventGroup_delegate$lambda$4(NettyApplicationEngine nettyApplicationEngine) {
        return nettyApplicationEngine.configuration.getShareWorkGroup() ? nettyApplicationEngine.getWorkerEventGroup() : EventLoopGroupProxy.INSTANCE.create(nettyApplicationEngine.configuration.getCallGroupSize());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventLoopGroup connectionEventGroup_delegate$lambda$0(NettyApplicationEngine nettyApplicationEngine) {
        EventLoopGroup eventLoopGroupGroup = nettyApplicationEngine.getCustomBootstrap().config().group();
        return eventLoopGroupGroup == null ? EventLoopGroupProxy.INSTANCE.create(nettyApplicationEngine.configuration.getConnectionGroupSize()) : eventLoopGroupGroup;
    }

    private final ServerBootstrap createBootstrap(EngineConnectorConfig connector) {
        ServerBootstrap serverBootstrapClone = getCustomBootstrap().mo545clone();
        if (serverBootstrapClone.config().group() == null && serverBootstrapClone.config().childGroup() == null) {
            serverBootstrapClone.group(getConnectionEventGroup(), getWorkerEventGroup());
        }
        if (serverBootstrapClone.config().channelFactory() == null) {
            serverBootstrapClone.channel(vbh.E(NettyApplicationEngineKt.getChannelClass()));
        }
        serverBootstrapClone.childHandler(new NettyChannelInitializer(this.applicationProvider, getPipeline(), getEnvironment(), getCallEventGroup(), getWorkerDispatcher(), this.userContext, connector, this.configuration.getRunningLimit(), this.configuration.getResponseWriteTimeoutSeconds(), this.configuration.getRequestReadTimeoutSeconds(), this.configuration.getHttpServerCodec(), this.configuration.getChannelPipelineConfig(), this.configuration.getEnableHttp2()));
        if (this.configuration.getTcpKeepAlive()) {
            serverBootstrapClone.childOption(ChannelOption.SO_KEEPALIVE, Boolean.TRUE);
        }
        return serverBootstrapClone;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ServerBootstrap customBootstrap_delegate$lambda$3(NettyApplicationEngine nettyApplicationEngine) {
        ServerBootstrap serverBootstrap = new ServerBootstrap();
        nettyApplicationEngine.configuration.getConfigureBootstrap().invoke(serverBootstrap);
        return serverBootstrap;
    }

    private final EventLoopGroup getCallEventGroup() {
        return (EventLoopGroup) this.callEventGroup.getValue();
    }

    private final EventLoopGroup getConnectionEventGroup() {
        return (EventLoopGroup) this.connectionEventGroup.getValue();
    }

    private final ServerBootstrap getCustomBootstrap() {
        return (ServerBootstrap) this.customBootstrap.getValue();
    }

    private final io6 getNettyDispatcher() {
        return (io6) this.nettyDispatcher.getValue();
    }

    private final l0b getWorkerDispatcher() {
        return (l0b) this.workerDispatcher.getValue();
    }

    private final EventLoopGroup getWorkerEventGroup() {
        return (EventLoopGroup) this.workerEventGroup.getValue();
    }

    private final void terminate() throws InterruptedException {
        getConnectionEventGroup().shutdownGracefully().sync();
        getWorkerEventGroup().shutdownGracefully().sync();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l0b workerDispatcher_delegate$lambda$6(NettyApplicationEngine nettyApplicationEngine) {
        return new m0b(nettyApplicationEngine.getWorkerEventGroup());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventLoopGroup workerEventGroup_delegate$lambda$2(NettyApplicationEngine nettyApplicationEngine) {
        EventLoopGroup eventLoopGroupChildGroup = nettyApplicationEngine.getCustomBootstrap().config().childGroup();
        if (eventLoopGroupChildGroup != null) {
            return eventLoopGroupChildGroup;
        }
        if (!nettyApplicationEngine.configuration.getShareWorkGroup()) {
            return EventLoopGroupProxy.INSTANCE.create(nettyApplicationEngine.configuration.getWorkerGroupSize());
        }
        return EventLoopGroupProxy.INSTANCE.create(nettyApplicationEngine.configuration.getCallGroupSize() + nettyApplicationEngine.configuration.getWorkerGroupSize());
    }

    public final List<ServerBootstrap> getBootstraps$ktor_server_netty() {
        return (List) this.bootstraps.getValue();
    }

    public final Configuration getConfiguration() {
        return this.configuration;
    }

    /* JADX WARN: Type inference failed for: r3v20, types: [io.netty.channel.ChannelFuture] */
    @Override // io.ktor.server.engine.ApplicationEngine
    public NettyApplicationEngine start(boolean wait) throws InterruptedException, BindException {
        BindException bindException;
        try {
            ArrayList<Pair> arrayListU0 = CollectionsKt.U0(getBootstraps$ktor_server_netty(), this.configuration.getConnectors());
            ArrayList arrayList = new ArrayList(jz4.q(10, arrayListU0));
            for (Pair pair : arrayListU0) {
                try {
                    Object obj = pair.b;
                    Object obj2 = pair.c;
                    arrayList.add(((ServerBootstrap) obj).bind(((EngineConnectorConfig) obj2).getHost(), ((EngineConnectorConfig) obj2).getPort()));
                } catch (BindException e) {
                    bindException = e;
                    terminate();
                    throw bindException;
                }
            }
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ChannelFuture) it.next()).sync().channel());
            }
            this.channels = arrayList2;
            ArrayList<Pair> arrayListU1 = CollectionsKt.U0(arrayList2, this.configuration.getConnectors());
            ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayListU1));
            for (Pair pair2 : arrayListU1) {
                EngineConnectorConfig engineConnectorConfig = (EngineConnectorConfig) pair2.c;
                SocketAddress socketAddressLocalAddress = ((Channel) pair2.b).localAddress();
                socketAddressLocalAddress.getClass();
                arrayList3.add(EngineConnectorConfigJvmKt.withPort(engineConnectorConfig, NetworkAddressJvmKt.getPort(socketAddressLocalAddress)));
            }
            try {
                ((ge5) getResolvedConnectorsDeferred()).S(arrayList3);
                EventsKt.raiseCatching(getMonitor(), DefaultApplicationEventsKt.getServerReady(), getEnvironment(), getEnvironment().getLog());
                this.cancellationJob = EngineContextCancellationHelperKt.stopServerOnCancellation(this, (Application) this.applicationProvider.invoke(), this.configuration.getShutdownGracePeriod(), this.configuration.getShutdownTimeout());
                if (wait) {
                    List<? extends Channel> list = this.channels;
                    if (list != null) {
                        List<? extends Channel> list2 = list;
                        ArrayList arrayList4 = new ArrayList(jz4.q(10, list2));
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList4.add(((Channel) it2.next()).closeFuture());
                        }
                        Iterator it3 = arrayList4.iterator();
                        while (it3.hasNext()) {
                            ((ChannelFuture) it3.next()).sync();
                        }
                    }
                    stop(this.configuration.getShutdownGracePeriod(), this.configuration.getShutdownTimeout());
                }
                return this;
            } catch (BindException e2) {
                bindException = e2;
                terminate();
                throw bindException;
            }
        } catch (BindException e3) {
            bindException = e3;
        }
    }

    @Override // io.ktor.server.engine.ApplicationEngine
    public void stop(long gracePeriodMillis, long timeoutMillis) throws InterruptedException {
        le5 le5Var = this.cancellationJob;
        if (le5Var != null) {
            ((n7h) le5Var).f0();
        }
        getMonitor().raise(DefaultApplicationEventsKt.getApplicationStopPreparing(), getEnvironment());
        List<? extends Channel> list = this.channels;
        Object obj = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Channel channel : list) {
                ChannelFuture channelFutureClose = channel.isOpen() ? channel.close() : null;
                if (channelFutureClose != null) {
                    arrayList.add(channelFutureClose);
                }
            }
            obj = arrayList;
        }
        if (obj == null) {
            obj = y9a.b;
        }
        try {
            EventLoopGroup connectionEventGroup = getConnectionEventGroup();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            connectionEventGroup.shutdownGracefully(gracePeriodMillis, timeoutMillis, timeUnit).await();
            Future<?> futureShutdownGracefully = getWorkerEventGroup().shutdownGracefully(gracePeriodMillis, timeoutMillis, timeUnit);
            if (this.configuration.getShareWorkGroup()) {
                futureShutdownGracefully.await();
            } else {
                Future<?> futureShutdownGracefully2 = getCallEventGroup().shutdownGracefully(gracePeriodMillis, timeoutMillis, timeUnit);
                futureShutdownGracefully.await();
                futureShutdownGracefully2.await();
            }
        } finally {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                ((ChannelFuture) it.next()).sync();
            }
        }
    }

    public String toString() {
        return "Netty(" + getEnvironment() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
