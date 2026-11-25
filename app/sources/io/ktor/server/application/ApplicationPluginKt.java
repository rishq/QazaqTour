package io.ktor.server.application;

import ch.qos.logback.core.joran.action.Action;
import defpackage.bk;
import defpackage.ceh;
import defpackage.fgh;
import defpackage.tos;
import defpackage.v39;
import defpackage.wd1;
import defpackage.y3e;
import defpackage.yjx;
import io.ktor.server.routing.RoutingNode;
import io.ktor.server.routing.RoutingRoot;
import io.ktor.server.routing.RoutingRootKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.pipeline.Pipeline;
import io.ktor.util.pipeline.PipelinePhase;
import io.ktor.util.reflect.TypeInfo;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001aE\u0010\u0006\u001a\u00028\u0001\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00010\u0000\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u00028\u00002\u0014\u0010\u0006\u001a\u0010\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001aG\u0010\b\u001a\u0004\u0018\u00018\u0001\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00010\u0000\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u00028\u00002\u0014\u0010\u0006\u001a\u0010\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\b\u0010\u0007\u001an\u0010\u000f\u001a\u00028\u0002\"\u0012\b\u0000\u0010\t*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00010\u0000\"\b\b\u0001\u0010\n*\u00020\u0003\"\b\b\u0002\u0010\u0004*\u00020\u0003*\u00028\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0019\b\u0002\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010\u001aV\u0010\u0013\u001a\u00028\u0001\"\b\b\u0000\u0010\n*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u00020\u00112\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00122\u0019\b\u0002\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001am\u0010\u0019\u001a\u00020\f\"\b\b\u0000\u0010\n*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003\"\u0004\b\u0002\u0010\u0015\"\u0004\b\u0003\u0010\u0016\"\u0014\b\u0004\u0010\t*\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0000*\u00028\u00042\u0006\u0010\u0017\u001a\u00028\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\u0018\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001af\u0010\u000f\u001a\u00028\u0002\"\b\b\u0000\u0010\t*\u00020\u0011\"\b\b\u0001\u0010\n*\u00020\u0003\"\b\b\u0002\u0010\u0004*\u00020\u0003*\u00028\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u001b2\u0019\b\u0002\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u001c\u001a'\u0010\u001d\u001a\u00020\f\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00010\u0000*\u00028\u0000H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001aU\u0010\u001f\u001a\u00020\f\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00010\u0000\"\b\b\u0001\u0010\n*\u00020\u0003\"\b\b\u0002\u0010\u0004*\u00020\u0003*\u00028\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a?\u0010#\u001a\u00020\f\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00010\u0000\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u00028\u00002\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00010!H\u0007¢\u0006\u0004\b#\u0010$\" \u0010&\u001a\b\u0012\u0004\u0012\u00020%0!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\")\u0010,\u001a\u00020%\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00010\u0000*\u00028\u00008F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lio/ktor/util/pipeline/Pipeline;", "Lio/ktor/server/application/PipelineCall;", "A", "", "F", "Lio/ktor/server/application/Plugin;", "plugin", "(Lio/ktor/util/pipeline/Pipeline;Lio/ktor/server/application/Plugin;)Ljava/lang/Object;", "pluginOrNull", "P", "B", "Lkotlin/Function1;", "", "Lr5c;", "configure", "install", "(Lio/ktor/util/pipeline/Pipeline;Lio/ktor/server/application/Plugin;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lio/ktor/server/routing/RoutingNode;", "Lio/ktor/server/application/BaseRouteScopedPlugin;", "installIntoRoute", "(Lio/ktor/server/routing/RoutingNode;Lio/ktor/server/application/BaseRouteScopedPlugin;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "TSubject", "TContext", "fakePipeline", "pluginInstance", "addAllInterceptors", "(Lio/ktor/util/pipeline/Pipeline;Lio/ktor/util/pipeline/Pipeline;Lio/ktor/server/application/BaseRouteScopedPlugin;Ljava/lang/Object;)V", "Lio/ktor/server/application/BaseApplicationPlugin;", "(Lio/ktor/server/routing/RoutingNode;Lio/ktor/server/application/BaseApplicationPlugin;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "uninstallAllPlugins", "(Lio/ktor/util/pipeline/Pipeline;)V", "uninstall", "(Lio/ktor/util/pipeline/Pipeline;Lio/ktor/server/application/Plugin;)V", "Lio/ktor/util/AttributeKey;", Action.KEY_ATTRIBUTE, "uninstallPlugin", "(Lio/ktor/util/pipeline/Pipeline;Lio/ktor/util/AttributeKey;)V", "Lio/ktor/util/Attributes;", "pluginRegistryKey", "Lio/ktor/util/AttributeKey;", "getPluginRegistryKey", "()Lio/ktor/util/AttributeKey;", "getPluginRegistry", "(Lio/ktor/util/pipeline/Pipeline;)Lio/ktor/util/Attributes;", "pluginRegistry", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ApplicationPluginKt {
    private static final AttributeKey<Attributes> pluginRegistryKey;

    static {
        fgh fghVarB;
        ceh cehVarB = tos.a.b(Attributes.class);
        try {
            fghVarB = tos.b(Attributes.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        pluginRegistryKey = new AttributeKey<>("ApplicationPluginRegistry", new TypeInfo(cehVarB, fghVarB));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Attributes _get_pluginRegistry_$lambda$0() {
        return AttributesJvmKt.Attributes(true);
    }

    private static final <B, F, TSubject, TContext, P extends Pipeline<TSubject, TContext>> void addAllInterceptors(P p, P p2, BaseRouteScopedPlugin<B, F> baseRouteScopedPlugin, F f) {
        for (PipelinePhase pipelinePhase : p.getItems()) {
            Iterator<T> it = p2.interceptorsForPhase(pipelinePhase).iterator();
            while (it.hasNext()) {
                p.intercept(pipelinePhase, new ApplicationPluginKt$addAllInterceptors$1$1$1(baseRouteScopedPlugin, f, (y3e) it.next(), null));
            }
        }
    }

    public static final <A extends Pipeline<?, PipelineCall>> Attributes getPluginRegistry(A a) {
        a.getClass();
        return (Attributes) a.getAttributes().computeIfAbsent(pluginRegistryKey, new bk((byte) 3));
    }

    public static final AttributeKey<Attributes> getPluginRegistryKey() {
        return pluginRegistryKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <P extends Pipeline<?, PipelineCall>, B, F> F install(P p, Plugin<? super P, ? extends B, F> plugin, Function1<? super B, Unit> function1) throws DuplicatePluginException {
        p.getClass();
        plugin.getClass();
        function1.getClass();
        if ((p instanceof RoutingNode) && (plugin instanceof BaseRouteScopedPlugin)) {
            return (F) installIntoRoute((RoutingNode) p, (BaseRouteScopedPlugin) plugin, function1);
        }
        Attributes pluginRegistry = getPluginRegistry(p);
        F f = (F) pluginRegistry.getOrNull(plugin.getKey());
        if (f == null) {
            F fInstall = plugin.install(p, function1);
            pluginRegistry.put(plugin.getKey(), fInstall);
            return fInstall;
        }
        if (f.equals(plugin)) {
            return f;
        }
        throw new DuplicatePluginException("Please make sure that you use unique name for the plugin and don't install it twice. Conflicting application plugin is already installed with the same key as `" + plugin.getKey().getName() + '`');
    }

    public static /* synthetic */ Object install$default(Pipeline pipeline, Plugin plugin, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new wd1((byte) 11);
        }
        return install(pipeline, (Plugin<? super Pipeline, ? extends B, F>) plugin, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit install$lambda$1(Object obj) {
        obj.getClass();
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit install$lambda$5(Object obj) {
        obj.getClass();
        return Unit.a;
    }

    private static final <B, F> F installIntoRoute(RoutingNode routingNode, BaseRouteScopedPlugin<B, F> baseRouteScopedPlugin, Function1<? super B, Unit> function1) throws DuplicatePluginException {
        if (getPluginRegistry(routingNode).getOrNull(baseRouteScopedPlugin.getKey()) != null) {
            throw new DuplicatePluginException("Please make sure that you use unique name for the plugin and don't install it twice. Plugin `" + baseRouteScopedPlugin.getKey().getName() + "` is already installed to the pipeline " + routingNode);
        }
        if (getPluginRegistry(RoutingRootKt.getApplication(routingNode)).getOrNull(baseRouteScopedPlugin.getKey()) != null) {
            throw new DuplicatePluginException("Installing RouteScopedPlugin to application and route is not supported. Consider moving application level install to routing root.");
        }
        ApplicationCallPipeline routingRoot = routingNode instanceof RoutingRoot ? new RoutingRoot(((RoutingRoot) routingNode).getApplication()) : new RoutingNode(routingNode.getParent(), routingNode.getSelector(), routingNode.getDevelopmentMode(), routingNode.getEnvironment());
        F fInstall = baseRouteScopedPlugin.install(routingRoot, function1);
        getPluginRegistry(routingNode).put(baseRouteScopedPlugin.getKey(), fInstall);
        routingNode.mergePhases(routingRoot);
        routingNode.getReceivePipeline().mergePhases(routingRoot.getReceivePipeline());
        routingNode.getSendPipeline().mergePhases(routingRoot.getSendPipeline());
        addAllInterceptors(routingNode, routingRoot, baseRouteScopedPlugin, fInstall);
        addAllInterceptors(routingNode.getReceivePipeline(), routingRoot.getReceivePipeline(), baseRouteScopedPlugin, fInstall);
        addAllInterceptors(routingNode.getSendPipeline(), routingRoot.getSendPipeline(), baseRouteScopedPlugin, fInstall);
        return fInstall;
    }

    public static /* synthetic */ Object installIntoRoute$default(RoutingNode routingNode, BaseRouteScopedPlugin baseRouteScopedPlugin, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new wd1((byte) 10);
        }
        return installIntoRoute(routingNode, baseRouteScopedPlugin, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit installIntoRoute$lambda$2(Object obj) {
        obj.getClass();
        return Unit.a;
    }

    public static final <A extends Pipeline<?, PipelineCall>, F> F plugin(A a, Plugin<?, ?, F> plugin) {
        a.getClass();
        plugin.getClass();
        F f = a instanceof RoutingNode ? (F) RouteScopedPluginKt.findPluginInRoute((RoutingNode) a, plugin) : (F) pluginOrNull(a, plugin);
        if (f != null) {
            return f;
        }
        throw new MissingApplicationPluginException(plugin.getKey());
    }

    public static final <A extends Pipeline<?, PipelineCall>, F> F pluginOrNull(A a, Plugin<?, ?, F> plugin) {
        a.getClass();
        plugin.getClass();
        return (F) getPluginRegistry(a).getOrNull(plugin.getKey());
    }

    @v39
    public static final <A extends Pipeline<?, PipelineCall>, B, F> void uninstall(A a, Plugin<? super A, ? extends B, F> plugin) throws Exception {
        a.getClass();
        plugin.getClass();
        uninstallPlugin(a, plugin.getKey());
    }

    @v39
    public static final <A extends Pipeline<?, PipelineCall>> void uninstallAllPlugins(A a) throws Exception {
        a.getClass();
        Iterator<T> it = getPluginRegistry(a).getAllKeys().iterator();
        while (it.hasNext()) {
            AttributeKey attributeKey = (AttributeKey) it.next();
            attributeKey.getClass();
            uninstallPlugin(a, attributeKey);
        }
    }

    @v39
    public static final <A extends Pipeline<?, PipelineCall>, F> void uninstallPlugin(A a, AttributeKey<F> attributeKey) throws Exception {
        Object orNull;
        a.getClass();
        attributeKey.getClass();
        Attributes attributes = (Attributes) a.getAttributes().getOrNull(pluginRegistryKey);
        if (attributes == null || (orNull = attributes.getOrNull(attributeKey)) == null) {
            return;
        }
        if (orNull instanceof AutoCloseable) {
            yjx.v((AutoCloseable) orNull);
        }
        attributes.remove(attributeKey);
    }

    public static /* synthetic */ Object install$default(RoutingNode routingNode, BaseApplicationPlugin baseApplicationPlugin, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new wd1((byte) 9);
        }
        return install(routingNode, (BaseApplicationPlugin<? super RoutingNode, ? extends B, F>) baseApplicationPlugin, function1);
    }

    @v39
    public static final <P extends RoutingNode, B, F> F install(P p, BaseApplicationPlugin<? super P, ? extends B, F> baseApplicationPlugin, Function1<? super B, Unit> function1) {
        p.getClass();
        baseApplicationPlugin.getClass();
        function1.getClass();
        return (F) install(p, (Plugin<? super P, ? extends B, F>) baseApplicationPlugin, (Function1) function1);
    }
}
