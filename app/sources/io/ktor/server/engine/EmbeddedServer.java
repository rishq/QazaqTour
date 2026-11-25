package io.ktor.server.engine;

import ch.qos.logback.core.CoreConstants;
import defpackage.al6;
import defpackage.d6e;
import defpackage.de;
import defpackage.ect;
import defpackage.fct;
import defpackage.ga;
import defpackage.ga9;
import defpackage.gct;
import defpackage.hzg;
import defpackage.iz4;
import defpackage.j5a;
import defpackage.jkr;
import defpackage.jz4;
import defpackage.k530;
import defpackage.lk7;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.myh;
import defpackage.oz4;
import defpackage.pf8;
import defpackage.pi9;
import defpackage.ssw;
import defpackage.to6;
import defpackage.vo6;
import defpackage.x87;
import defpackage.xvh;
import defpackage.y89;
import defpackage.y9a;
import io.ktor.events.EventDefinition;
import io.ktor.events.Events;
import io.ktor.events.EventsKt;
import io.ktor.http.ContentType;
import io.ktor.http.HttpStatusCode;
import io.ktor.server.application.Application;
import io.ktor.server.application.ApplicationEnvironment;
import io.ktor.server.application.DefaultApplicationEventsKt;
import io.ktor.server.application.ServerConfig;
import io.ktor.server.config.ApplicationConfigValue;
import io.ktor.server.engine.ApplicationEngine;
import io.ktor.server.engine.ApplicationEngine.Configuration;
import io.ktor.server.engine.internal.ApplicationUtilsJvmKt;
import io.ktor.server.engine.internal.AutoReloadUtilsKt;
import io.ktor.server.engine.internal.CallableUtilsKt;
import io.ktor.server.engine.internal.EngineUtilsJvmKt;
import io.ktor.server.engine.internal.ReloadingException;
import io.ktor.util.Attributes;
import io.ktor.util.pipeline.Pipeline;
import io.ktor.utils.io.ByteReadChannel;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.file.ClosedWatchServiceException;
import java.nio.file.FileSystems;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.c;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005B>\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0019\b\u0002\u0010\r\u001a\u0013\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010!J$\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u0018H\u0086@¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010)\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030(\u0018\u00010'H\u0002¢\u0006\u0004\b)\u0010*J\u001b\u0010-\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020,0+H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J%\u00104\u001a\u00020\u000b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020$012\u0006\u00103\u001a\u00020$H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000bH\u0002¢\u0006\u0004\b6\u0010\u0011J\u001d\u00109\u001a\u00020\u000b2\f\u00108\u001a\b\u0012\u0004\u0012\u0002070'H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020$2\u0006\u0010;\u001a\u00020,H\u0002¢\u0006\u0004\b<\u0010=J2\u0010B\u001a\u001d\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u000b0@j\u0002`A¢\u0006\u0002\b\f2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bB\u0010CJG\u0010E\u001a!\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u000b\u0018\u00010@j\u0004\u0018\u0001`A¢\u0006\u0002\b\f*\u0017\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u000b0\nj\u0002`D¢\u0006\u0002\b\fH\u0002¢\u0006\u0004\bE\u0010FJC\u0010G\u001a\u001d\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u000b0@j\u0002`A¢\u0006\u0002\b\f*\u0017\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u000b0\nj\u0002`D¢\u0006\u0002\b\fH\u0002¢\u0006\u0004\bG\u0010FJ'\u0010I\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020>2\u0006\u0010;\u001a\u00020,2\u0006\u0010H\u001a\u00020$H\u0002¢\u0006\u0004\bI\u0010JJ\u001d\u0010M\u001a\u00020\u000b2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u000b0KH\u0002¢\u0006\u0004\bM\u0010NJ%\u0010P\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020>2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u000b0KH\u0002¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u000bH\u0002¢\u0006\u0004\bR\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010SR\u001d\u0010U\u001a\u00020T8\u0006¢\u0006\u0012\n\u0004\bU\u0010V\u0012\u0004\bY\u0010\u0011\u001a\u0004\bW\u0010XR\u0017\u0010[\u001a\u00020Z8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010_\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010h\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u001c\u0010k\u001a\b\u0012\u0004\u0012\u00020j0'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020>0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010lR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020>0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010lR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020>0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010lR8\u0010s\u001a\u001f\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u000b0@¢\u0006\u0002\b\f0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010*R\u0018\u0010t\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0017\u0010v\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u001d\u0010~\u001a\u0004\u0018\u00010z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010q\u001a\u0004\b|\u0010}R\u0011\u00103\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b\u007f\u0010&¨\u0006\u0080\u0001"}, d2 = {"Lio/ktor/server/engine/EmbeddedServer;", "Lio/ktor/server/engine/ApplicationEngine;", "TEngine", "Lio/ktor/server/engine/ApplicationEngine$Configuration;", "TConfiguration", "", "Lio/ktor/server/application/ServerConfig;", "rootConfig", "Lio/ktor/server/engine/ApplicationEngineFactory;", "engineFactory", "Lkotlin/Function1;", "", "Lr5c;", "engineConfigBlock", "<init>", "(Lio/ktor/server/application/ServerConfig;Lio/ktor/server/engine/ApplicationEngineFactory;Lkotlin/jvm/functions/Function1;)V", "reload", "()V", "", "wait", "start", "(Z)Lio/ktor/server/engine/EmbeddedServer;", "startSuspend", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "shutdownGracePeriod", "shutdownTimeout", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "stop", "(JJLjava/util/concurrent/TimeUnit;)V", "gracePeriodMillis", "timeoutMillis", "(JJ)V", "stopSuspend", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/server/application/Application;", "currentApplication", "()Lio/ktor/server/application/Application;", "", "Ljava/nio/file/WatchEvent;", "getFileChanges", "()Ljava/util/List;", "Lkotlin/Pair;", "Ljava/lang/ClassLoader;", "createApplication", "()Lkotlin/Pair;", "createClassLoader", "()Ljava/lang/ClassLoader;", "Lio/ktor/events/EventDefinition;", "event", ContentType.Application.TYPE, "safeRaiseEvent", "(Lio/ktor/events/EventDefinition;Lio/ktor/server/application/Application;)V", "destroyApplication", "Ljava/net/URL;", "urls", "watchUrls", "(Ljava/util/List;)V", "currentClassLoader", "instantiateAndConfigureApplication", "(Ljava/lang/ClassLoader;)Lio/ktor/server/application/Application;", "", "name", "Lkotlin/Function2;", "Lio/ktor/server/engine/DynamicApplicationModule;", "dynamicModule", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function2;", "Lio/ktor/server/engine/ApplicationModule;", "toDynamicModuleOrNull", "(Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function2;", "wrapWithDynamicModule", "newInstance", "launchModuleByName", "(Ljava/lang/String;Ljava/lang/ClassLoader;Lio/ktor/server/application/Application;)V", "Lkotlin/Function0;", "block", "avoidingDoubleStartup", "(Lkotlin/jvm/functions/Function0;)V", "fqName", "avoidingDoubleStartupFor", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "cleanupWatcher", "Lio/ktor/server/application/ServerConfig;", "Lio/ktor/events/Events;", "monitor", "Lio/ktor/events/Events;", "getMonitor", "()Lio/ktor/events/Events;", "getMonitor$annotations", "Lio/ktor/server/application/ApplicationEnvironment;", "environment", "Lio/ktor/server/application/ApplicationEnvironment;", "getEnvironment", "()Lio/ktor/server/application/ApplicationEnvironment;", "engineConfig", "Lio/ktor/server/engine/ApplicationEngine$Configuration;", "getEngineConfig", "()Lio/ktor/server/engine/ApplicationEngine$Configuration;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "applicationInstanceLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "recreateInstance", "Z", "applicationClassLoader", "Ljava/lang/ClassLoader;", "Ljava/nio/file/WatchKey;", "packageWatchKeys", "Ljava/util/List;", "configuredWatchPath", "watchPatterns", "configModulesNames", "modules$delegate", "Lxvh;", "getModules", "modules", "applicationInstance", "Lio/ktor/server/application/Application;", "engine", "Lio/ktor/server/engine/ApplicationEngine;", "getEngine", "()Lio/ktor/server/engine/ApplicationEngine;", "Ljava/nio/file/WatchService;", "watcher$delegate", "getWatcher", "()Ljava/nio/file/WatchService;", "watcher", "getApplication", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmbeddedServer<TEngine extends ApplicationEngine, TConfiguration extends ApplicationEngine.Configuration> {
    private ClassLoader applicationClassLoader;
    private Application applicationInstance;
    private final ReentrantReadWriteLock applicationInstanceLock;
    private final List<String> configModulesNames;
    private final List<String> configuredWatchPath;
    private final TEngine engine;
    private final TConfiguration engineConfig;
    private final ApplicationEnvironment environment;

    /* JADX INFO: renamed from: modules$delegate, reason: from kotlin metadata */
    private final xvh modules;
    private final Events monitor;
    private List<? extends WatchKey> packageWatchKeys;
    private boolean recreateInstance;
    private final ServerConfig rootConfig;
    private final List<String> watchPatterns;

    /* JADX INFO: renamed from: watcher$delegate, reason: from kotlin metadata */
    private final xvh watcher;

    /* JADX INFO: renamed from: io.ktor.server.engine.EmbeddedServer$start$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.server.engine.EmbeddedServer$start$3", f = "EmbeddedServerJvm.kt", l = {315}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EmbeddedServer<TEngine, TConfiguration> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(EmbeddedServer<TEngine, TConfiguration> embeddedServer, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = embeddedServer;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                ApplicationEngine engine = this.this$0.getEngine();
                this.label = 1;
                obj = engine.resolvedConnectors(this);
                if (obj == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            EmbeddedServer<TEngine, TConfiguration> embeddedServer = this.this$0;
            for (EngineConnectorConfig engineConnectorConfig : (Iterable) obj) {
                String strEscapeHostname = EngineUtilsJvmKt.escapeHostname(engineConnectorConfig.getHost());
                Logger log = embeddedServer.getEnvironment().getLog();
                StringBuilder sb = new StringBuilder("Responding at ");
                String lowerCase = engineConnectorConfig.getType().getName().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                sb.append(lowerCase);
                sb.append("://");
                sb.append(strEscapeHostname);
                sb.append(CoreConstants.COLON_CHAR);
                sb.append(engineConnectorConfig.getPort());
                log.info(sb.toString());
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.EmbeddedServer$startSuspend$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002*\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lio/ktor/server/engine/ApplicationEngine;", "TEngine", "Lio/ktor/server/engine/ApplicationEngine$Configuration;", "TConfiguration", "Lto6;", "Lio/ktor/server/engine/EmbeddedServer;", "<anonymous>", "(Lto6;)Lio/ktor/server/engine/EmbeddedServer;"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.server.engine.EmbeddedServer$startSuspend$2", f = "EmbeddedServerJvm.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends lwx implements Function2<to6, Continuation<? super EmbeddedServer<TEngine, TConfiguration>>, Object> {
        final /* synthetic */ boolean $wait;
        int label;
        final /* synthetic */ EmbeddedServer<TEngine, TConfiguration> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(EmbeddedServer<TEngine, TConfiguration> embeddedServer, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = embeddedServer;
            this.$wait = z;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$wait, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super EmbeddedServer<TEngine, TConfiguration>> continuation) {
            return ((AnonymousClass2) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label == 0) {
                hzg.W(obj);
                return this.this$0.start(this.$wait);
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.EmbeddedServer$stopSuspend$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.server.engine.EmbeddedServer$stopSuspend$2", f = "EmbeddedServerJvm.kt", l = {}, m = "invokeSuspend")
    public static final class C04132 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $gracePeriodMillis;
        final /* synthetic */ long $timeoutMillis;
        int label;
        final /* synthetic */ EmbeddedServer<TEngine, TConfiguration> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04132(EmbeddedServer<TEngine, TConfiguration> embeddedServer, long j, long j2, Continuation<? super C04132> continuation) {
            super(2, continuation);
            this.this$0 = embeddedServer;
            this.$gracePeriodMillis = j;
            this.$timeoutMillis = j2;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04132(this.this$0, this.$gracePeriodMillis, this.$timeoutMillis, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((C04132) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            this.this$0.stop(this.$gracePeriodMillis, this.$timeoutMillis);
            return Unit.a;
        }
    }

    public EmbeddedServer(ServerConfig serverConfig, ApplicationEngineFactory<? extends TEngine, TConfiguration> applicationEngineFactory, Function1<? super TConfiguration, Unit> function1) {
        serverConfig.getClass();
        applicationEngineFactory.getClass();
        function1.getClass();
        this.rootConfig = serverConfig;
        Events monitor = serverConfig.getEnvironment().getMonitor();
        this.monitor = monitor;
        ApplicationEnvironment environment = serverConfig.getEnvironment();
        this.environment = environment;
        TConfiguration tconfiguration = (TConfiguration) applicationEngineFactory.configuration(function1);
        this.engineConfig = tconfiguration;
        this.applicationInstanceLock = new ReentrantReadWriteLock();
        List<String> list = y9a.b;
        this.packageWatchKeys = list;
        ApplicationConfigValue applicationConfigValuePropertyOrNull = environment.getConfig().propertyOrNull(ConfigKeys.hostWatchPaths);
        List<String> list2 = applicationConfigValuePropertyOrNull != null ? applicationConfigValuePropertyOrNull.getList() : null;
        list2 = list2 == null ? list : list2;
        this.configuredWatchPath = list2;
        this.watchPatterns = CollectionsKt.s0(list2, serverConfig.getWatchPaths$ktor_server_core());
        ApplicationConfigValue applicationConfigValuePropertyOrNull2 = environment.getConfig().propertyOrNull("ktor.application.modules");
        List<String> list3 = applicationConfigValuePropertyOrNull2 != null ? applicationConfigValuePropertyOrNull2.getList() : null;
        this.configModulesNames = list3 != null ? list3 : list;
        this.modules = myh.b(new j5a(this, (byte) 0));
        this.applicationInstance = new Application(environment, serverConfig.getDevelopmentMode(), serverConfig.getRootPath(), monitor, serverConfig.getParentCoroutineContext(), new jkr(this) { // from class: io.ktor.server.engine.EmbeddedServer$applicationInstance$1
            @Override // defpackage.jkr, defpackage.zfh
            public Object get() {
                return ((EmbeddedServer) this.receiver).getEngine();
            }
        });
        this.engine = (TEngine) applicationEngineFactory.create(environment, monitor, serverConfig.getDevelopmentMode(), tconfiguration, new EmbeddedServer$engine$1(this));
        this.watcher = myh.b(new ga9((byte) 20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(ApplicationEngine.Configuration configuration) {
        configuration.getClass();
        return Unit.a;
    }

    private final void avoidingDoubleStartup(Function0<Unit> block) {
        try {
            block.invoke();
        } finally {
            List<String> list = AutoReloadUtilsKt.getCurrentStartupModules().get();
            if (list != null && list.isEmpty()) {
                AutoReloadUtilsKt.getCurrentStartupModules().remove();
            }
        }
    }

    private final void avoidingDoubleStartupFor(String fqName, Function0<Unit> block) {
        ThreadLocal<List<String>> currentStartupModules = AutoReloadUtilsKt.getCurrentStartupModules();
        List<String> arrayList = currentStartupModules.get();
        if (arrayList == null) {
            arrayList = new ArrayList<>(1);
            currentStartupModules.set(arrayList);
        }
        List<String> list = arrayList;
        if (list.contains(fqName)) {
            k530.d(d6e.B("Module startup is already in progress for function ", fqName, " (recursive module startup from module main?)"));
            return;
        }
        list.add(fqName);
        try {
            block.invoke();
        } finally {
            list.remove(fqName);
        }
    }

    private final void cleanupWatcher() {
        try {
            ect ectVar = gct.c;
            WatchService watcher = getWatcher();
            if (watcher != null) {
                watcher.close();
                Unit unit = Unit.a;
            }
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
    }

    private final Pair<Application, ClassLoader> createApplication() throws IOException {
        ClassLoader classLoaderCreateClassLoader = createClassLoader();
        Thread threadCurrentThread = Thread.currentThread();
        ClassLoader contextClassLoader = threadCurrentThread.getContextClassLoader();
        threadCurrentThread.setContextClassLoader(classLoaderCreateClassLoader);
        try {
            return new Pair<>(instantiateAndConfigureApplication(classLoaderCreateClassLoader), classLoaderCreateClassLoader);
        } finally {
            threadCurrentThread.setContextClassLoader(contextClassLoader);
        }
    }

    private final ClassLoader createClassLoader() throws IOException {
        ClassLoader classLoader = this.environment.getClassLoader();
        if (!this.rootConfig.getDevelopmentMode()) {
            this.environment.getLog().info("Autoreload is disabled because the development mode is off.");
            return classLoader;
        }
        List<String> list = this.watchPatterns;
        if (list.isEmpty()) {
            this.environment.getLog().info("No ktor.deployment.watch patterns specified, automatic reload is not active.");
            return classLoader;
        }
        Set<URL> setAllURLs = ClassLoadersKt.allURLs(classLoader);
        String parent = new File(System.getProperty("java.home")).getParent();
        Set<URL> set = setAllURLs;
        ArrayList arrayList = new ArrayList(jz4.q(10, set));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((URL) it.next()).getFile());
        }
        this.environment.getLog().debug("Java Home: " + parent);
        Logger log = this.environment.getLog();
        StringBuilder sb = new StringBuilder("Class Loader: ");
        sb.append(classLoader);
        sb.append(": ");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String string = ((String) obj).toString();
            parent.getClass();
            if (!c.t(string, parent, false)) {
                arrayList2.add(obj);
            }
        }
        sb.append(arrayList2);
        log.debug(sb.toString());
        List listJ = iz4.j(ApplicationEnvironment.class, Pipeline.class, HttpStatusCode.class, Function1.class, Logger.class, ByteReadChannel.class, ssw.class, Attributes.class);
        HashSet hashSet = new HashSet();
        Iterator it2 = listJ.iterator();
        while (it2.hasNext()) {
            URL location = ((Class) it2.next()).getProtectionDomain().getCodeSource().getLocation();
            if (location != null) {
                hashSet.add(location);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : set) {
            URL url = (URL) obj2;
            if (!hashSet.contains(url)) {
                List<String> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (EmbeddedServerJvmKt.checkUrlMatches(url, (String) it3.next())) {
                            String path = url.getPath();
                            if (path == null) {
                                path = "";
                            }
                            parent.getClass();
                            if (!c.t(path, parent, false)) {
                                arrayList3.add(obj2);
                                break;
                            }
                            break;
                        }
                    }
                }
            }
        }
        if (arrayList3.isEmpty()) {
            this.environment.getLog().info("No ktor.deployment.watch patterns match classpath entries, automatic reload is not active");
            return classLoader;
        }
        watchUrls(arrayList3);
        return new OverridingClassLoader(arrayList3, classLoader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Application currentApplication() {
        List<WatchEvent<?>> fileChanges;
        ReentrantReadWriteLock.ReadLock lock = this.applicationInstanceLock.readLock();
        lock.lock();
        try {
            Application application = this.applicationInstance;
            if (application == null) {
                throw new IllegalStateException("EmbeddedServer was stopped");
            }
            if (this.rootConfig.getDevelopmentMode() && (fileChanges = getFileChanges()) != null && !fileChanges.isEmpty()) {
                ReentrantReadWriteLock reentrantReadWriteLock = this.applicationInstanceLock;
                ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
                int i = 0;
                int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    lock2.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    destroyApplication();
                    Pair<Application, ClassLoader> pairCreateApplication = createApplication();
                    Application application2 = (Application) pairCreateApplication.b;
                    ClassLoader classLoader = (ClassLoader) pairCreateApplication.c;
                    this.applicationInstance = application2;
                    this.applicationClassLoader = classLoader;
                    Unit unit = Unit.a;
                    while (i < readHoldCount) {
                        lock2.lock();
                        i++;
                    }
                    writeLock.unlock();
                    application = this.applicationInstance;
                    if (application == null) {
                        throw new IllegalStateException("EmbeddedServer was stopped");
                    }
                } catch (Throwable th) {
                    while (i < readHoldCount) {
                        lock2.lock();
                        i++;
                    }
                    writeLock.unlock();
                    throw th;
                }
            }
            lock.unlock();
            return application;
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    private final void destroyApplication() {
        Application application = this.applicationInstance;
        ClassLoader classLoader = this.applicationClassLoader;
        this.applicationInstance = null;
        this.applicationClassLoader = null;
        if (application != null) {
            safeRaiseEvent(DefaultApplicationEventsKt.getApplicationStopping(), application);
            try {
                application.dispose();
                OverridingClassLoader overridingClassLoader = classLoader instanceof OverridingClassLoader ? (OverridingClassLoader) classLoader : null;
                if (overridingClassLoader != null) {
                    overridingClassLoader.close();
                }
            } catch (Throwable th) {
                this.environment.getLog().error("Failed to destroy application instance.", th);
            }
            safeRaiseEvent(DefaultApplicationEventsKt.getApplicationStopped(), application);
        }
        Iterator<T> it = this.packageWatchKeys.iterator();
        while (it.hasNext()) {
            ((WatchKey) it.next()).cancel();
        }
        this.packageWatchKeys = new ArrayList();
    }

    private final Function2<Application, ClassLoader, Unit> dynamicModule(String name) {
        return new lk7(this, name, (byte) 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dynamicModule$lambda$26(EmbeddedServer embeddedServer, String str, Application application, ClassLoader classLoader) {
        application.getClass();
        classLoader.getClass();
        embeddedServer.launchModuleByName(str, classLoader, application);
        return Unit.a;
    }

    private final List<WatchEvent<?>> getFileChanges() {
        ApplicationEnvironment applicationEnvironment;
        try {
            List<? extends WatchKey> list = this.packageWatchKeys;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<WatchEvent<?>> listPollEvents = ((WatchKey) it.next()).pollEvents();
                listPollEvents.getClass();
                oz4.w(arrayList, listPollEvents);
            }
            if (!arrayList.isEmpty()) {
                this.environment.getLog().info("Changes in application detected.");
                int size = arrayList.size();
                while (true) {
                    Thread.sleep(200L);
                    List<? extends WatchKey> list2 = this.packageWatchKeys;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        List<WatchEvent<?>> listPollEvents2 = ((WatchKey) it2.next()).pollEvents();
                        listPollEvents2.getClass();
                        oz4.w(arrayList2, listPollEvents2);
                    }
                    boolean zIsEmpty = arrayList2.isEmpty();
                    applicationEnvironment = this.environment;
                    if (zIsEmpty) {
                        break;
                    }
                    applicationEnvironment.getLog().debug("Waiting for more changes.");
                    size += arrayList2.size();
                }
                applicationEnvironment.getLog().debug("Changes to " + size + " files caused application restart.");
                Iterator it3 = CollectionsKt.F0(5, arrayList).iterator();
                while (it3.hasNext()) {
                    this.environment.getLog().debug("...  {}", ((WatchEvent) it3.next()).context());
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            this.environment.getLog().debug("Watch service was interrupted", (Throwable) e);
            return null;
        } catch (ClosedWatchServiceException e2) {
            this.environment.getLog().debug("Watch service was closed", (Throwable) e2);
            return null;
        }
    }

    private final List<Function2<Application, ClassLoader, Unit>> getModules() {
        return (List) this.modules.getValue();
    }

    private final WatchService getWatcher() {
        return (WatchService) this.watcher.getValue();
    }

    private final Application instantiateAndConfigureApplication(ClassLoader currentClassLoader) {
        Application application;
        if (this.recreateInstance || (application = this.applicationInstance) == null) {
            application = new Application(this.environment, this.rootConfig.getDevelopmentMode(), this.rootConfig.getRootPath(), this.monitor, this.rootConfig.getParentCoroutineContext(), new jkr(this) { // from class: io.ktor.server.engine.EmbeddedServer$instantiateAndConfigureApplication$newInstance$1
                @Override // defpackage.jkr, defpackage.zfh
                public Object get() {
                    return ((EmbeddedServer) this.receiver).getEngine();
                }
            });
        } else {
            this.recreateInstance = true;
        }
        safeRaiseEvent(DefaultApplicationEventsKt.getApplicationStarting(), application);
        avoidingDoubleStartup(new ga(this, application, currentClassLoader, (byte) 24));
        safeRaiseEvent(DefaultApplicationEventsKt.getApplicationStarted(), application);
        return application;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit instantiateAndConfigureApplication$lambda$25(EmbeddedServer embeddedServer, Application application, ClassLoader classLoader) {
        Iterator<T> it = embeddedServer.getModules().iterator();
        while (it.hasNext()) {
            ((Function2) it.next()).invoke(application, classLoader);
        }
        return Unit.a;
    }

    private final void launchModuleByName(String name, ClassLoader currentClassLoader, Application newInstance) {
        avoidingDoubleStartupFor(name, new ga(currentClassLoader, name, newInstance, (byte) 23));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchModuleByName$lambda$32(ClassLoader classLoader, String str, Application application) {
        CallableUtilsKt.executeModuleFunction(classLoader, str, application);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List modules_delegate$lambda$2(EmbeddedServer embeddedServer) {
        List<String> list = embeddedServer.configModulesNames;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(embeddedServer.dynamicModule((String) it.next()));
        }
        List<Function1<Application, Unit>> modules$ktor_server_core = embeddedServer.rootConfig.getModules$ktor_server_core();
        ArrayList arrayList2 = new ArrayList(jz4.q(10, modules$ktor_server_core));
        Iterator<T> it2 = modules$ktor_server_core.iterator();
        while (it2.hasNext()) {
            Function1<? super Application, Unit> function1 = (Function1) it2.next();
            Function2<Application, ClassLoader, Unit> dynamicModuleOrNull = embeddedServer.toDynamicModuleOrNull(function1);
            if (dynamicModuleOrNull == null) {
                dynamicModuleOrNull = embeddedServer.wrapWithDynamicModule(function1);
            }
            arrayList2.add(dynamicModuleOrNull);
        }
        return CollectionsKt.s0(arrayList, arrayList2);
    }

    private final void safeRaiseEvent(EventDefinition<Application> event, Application application) {
        EventsKt.raiseCatching$default(this.monitor, event, application, null, 4, null);
    }

    public static /* synthetic */ EmbeddedServer start$default(EmbeddedServer embeddedServer, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return embeddedServer.start(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$21(EmbeddedServer embeddedServer) {
        stop$default(embeddedServer, 0L, 0L, 3, null);
        return Unit.a;
    }

    public static /* synthetic */ Object startSuspend$default(EmbeddedServer embeddedServer, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return embeddedServer.startSuspend(z, continuation);
    }

    public static /* synthetic */ void stop$default(EmbeddedServer embeddedServer, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = embeddedServer.engineConfig.getShutdownGracePeriod();
        }
        if ((i & 2) != 0) {
            j2 = embeddedServer.engineConfig.getShutdownGracePeriod();
        }
        embeddedServer.stop(j, j2);
    }

    public static /* synthetic */ Object stopSuspend$default(EmbeddedServer embeddedServer, long j, long j2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = embeddedServer.engineConfig.getShutdownGracePeriod();
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = embeddedServer.engineConfig.getShutdownGracePeriod();
        }
        return embeddedServer.stopSuspend(j3, j2, continuation);
    }

    private final Function2<Application, ClassLoader, Unit> toDynamicModuleOrNull(Function1<? super Application, Unit> function1) {
        Object fctVar;
        if (!this.rootConfig.getDevelopmentMode()) {
            return null;
        }
        try {
            ect ectVar = gct.c;
            fctVar = ServerHostUtilsKt.methodName(function1);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            this.environment.getLog().debug("Module can't be loaded dynamically, auto-reloading won't work for this module", thB);
        }
        if (gct.b(fctVar) == null) {
            return new x87(this, (String) fctVar, function1, HttpConstants.CR);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toDynamicModuleOrNull$lambda$30(EmbeddedServer embeddedServer, String str, Function1 function1, Application application, ClassLoader classLoader) {
        application.getClass();
        classLoader.getClass();
        try {
            embeddedServer.launchModuleByName(str, classLoader, application);
        } catch (ReloadingException e) {
            application.getEnvironment().getLog().debug("Failed to load module '" + str + "' by classpath reference, falling back to currently loaded value", (Throwable) e);
            function1.invoke(application);
        }
        return Unit.a;
    }

    private final void watchUrls(List<URL> urls) throws IOException {
        Object fctVar;
        final HashSet<Path> hashSet = new HashSet();
        Iterator<URL> it = urls.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String path = it.next().getPath();
            if (path != null) {
                String strDecode = URLDecoder.decode(path, "utf-8");
                try {
                    ect ectVar = gct.c;
                    fctVar = new File(strDecode).toPath();
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                Path path2 = (Path) (fctVar instanceof fct ? null : fctVar);
                if (path2 != null && Files.exists(path2, new LinkOption[0])) {
                    SimpleFileVisitor<Path> simpleFileVisitor = new SimpleFileVisitor<Path>() { // from class: io.ktor.server.engine.EmbeddedServer$watchUrls$visitor$1
                        @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                        public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
                            dir.getClass();
                            attrs.getClass();
                            hashSet.add(dir);
                            return FileVisitResult.CONTINUE;
                        }

                        @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                        public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                            file.getClass();
                            attrs.getClass();
                            Path parent = file.getParent();
                            if (parent != null) {
                                hashSet.add(parent);
                            }
                            return FileVisitResult.CONTINUE;
                        }
                    };
                    if (Files.isDirectory(path2, new LinkOption[0])) {
                        Files.walkFileTree(path2, simpleFileVisitor);
                    }
                }
            }
        }
        for (Path path3 : hashSet) {
            this.environment.getLog().debug("Watching " + path3 + " for changes.");
        }
        WatchEvent.Modifier modifier = AutoReloadUtilsKt.get_com_sun_nio_file_SensitivityWatchEventModifier_HIGH();
        WatchEvent.Modifier[] modifierArr = modifier != null ? new WatchEvent.Modifier[]{modifier} : new WatchEvent.Modifier[0];
        ArrayList arrayList = new ArrayList();
        for (Path path4 : hashSet) {
            WatchService watcher = getWatcher();
            WatchKey watchKeyRegister = watcher != null ? path4.register(watcher, new WatchEvent.Kind[]{StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_DELETE, StandardWatchEventKinds.ENTRY_MODIFY}, (WatchEvent.Modifier[]) Arrays.copyOf(modifierArr, modifierArr.length)) : null;
            if (watchKeyRegister != null) {
                arrayList.add(watchKeyRegister);
            }
        }
        this.packageWatchKeys = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WatchService watcher_delegate$lambda$3() {
        try {
            return FileSystems.getDefault().newWatchService();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }

    private final Function2<Application, ClassLoader, Unit> wrapWithDynamicModule(Function1<? super Application, Unit> function1) {
        return new de(function1, (byte) 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wrapWithDynamicModule$lambda$31(Function1 function1, Application application, ClassLoader classLoader) {
        application.getClass();
        classLoader.getClass();
        function1.invoke(application);
        return Unit.a;
    }

    public final Application getApplication() {
        return currentApplication();
    }

    public final TEngine getEngine() {
        return this.engine;
    }

    public final TConfiguration getEngineConfig() {
        return this.engineConfig;
    }

    public final ApplicationEnvironment getEnvironment() {
        return this.environment;
    }

    public final Events getMonitor() {
        return this.monitor;
    }

    public final void reload() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.applicationInstanceLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            destroyApplication();
            Pair<Application, ClassLoader> pairCreateApplication = createApplication();
            Application application = (Application) pairCreateApplication.b;
            ClassLoader classLoader = (ClassLoader) pairCreateApplication.c;
            this.applicationInstance = application;
            this.applicationClassLoader = classLoader;
            Unit unit = Unit.a;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final EmbeddedServer<TEngine, TConfiguration> start(boolean wait) {
        ShutdownHookKt.addShutdownHook(this, new j5a(this, (byte) 1));
        ReentrantReadWriteLock reentrantReadWriteLock = this.applicationInstanceLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            try {
                Pair<Application, ClassLoader> pairCreateApplication = createApplication();
                Application application = (Application) pairCreateApplication.b;
                ClassLoader classLoader = (ClassLoader) pairCreateApplication.c;
                this.applicationInstance = application;
                this.applicationClassLoader = classLoader;
                Unit unit = Unit.a;
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                ln1.f0(al6.J(getApplication().getCoroutineContext()), null, null, new AnonymousClass3(this, null), 3);
                this.engine.start(wait);
                return this;
            } catch (Throwable th) {
                destroyApplication();
                if (!this.watchPatterns.isEmpty()) {
                    cleanupWatcher();
                }
                throw th;
            }
        } catch (Throwable th2) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th2;
        }
    }

    public final Object startSuspend(boolean z, Continuation<? super EmbeddedServer<TEngine, TConfiguration>> continuation) {
        return ln1.K0(ApplicationUtilsJvmKt.getIOBridge(pi9.a), new AnonymousClass2(this, z, null), continuation);
    }

    public final void stop(long shutdownGracePeriod, long shutdownTimeout, TimeUnit timeUnit) {
        timeUnit.getClass();
        try {
            this.engine.stop(timeUnit.toMillis(shutdownGracePeriod), timeUnit.toMillis(shutdownTimeout));
        } catch (Exception e) {
            this.environment.getLog().warn("Exception occurred during engine shutdown", (Throwable) e);
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.applicationInstanceLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            destroyApplication();
            Unit unit = Unit.a;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            if (this.watchPatterns.isEmpty()) {
                return;
            }
            cleanupWatcher();
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final Object stopSuspend(long j, long j2, Continuation<? super Unit> continuation) {
        Object objK0 = ln1.K0(ApplicationUtilsJvmKt.getIOBridge(pi9.a), new C04132(this, j, j2, null), continuation);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    public static /* synthetic */ void getMonitor$annotations() {
    }

    public final void stop(long gracePeriodMillis, long timeoutMillis) {
        stop(gracePeriodMillis, timeoutMillis, TimeUnit.MILLISECONDS);
    }

    public /* synthetic */ EmbeddedServer(ServerConfig serverConfig, ApplicationEngineFactory applicationEngineFactory, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(serverConfig, applicationEngineFactory, (i & 4) != 0 ? new y89((byte) 25) : function1);
    }
}
