package io.ktor.server.application;

import ch.qos.logback.core.joran.action.Action;
import defpackage.bwm;
import defpackage.ceh;
import defpackage.fgh;
import defpackage.tos;
import io.ktor.server.routing.Route;
import io.ktor.server.routing.RoutingNode;
import io.ktor.server.routing.RoutingRootKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BG\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\b\b\u0012\u001d\u0010\f\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0002\b\b¢\u0006\u0004\b\r\u0010\u000eJ0\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00072\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R%\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\b\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R+\u0010\f\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0002\b\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lio/ktor/server/application/RouteScopedPluginImpl;", "", "PluginConfigT", "Lio/ktor/server/application/RouteScopedPlugin;", "", "name", "Lkotlin/Function1;", "Lio/ktor/server/application/ApplicationCallPipeline;", "Lr5c;", "createConfiguration", "Lio/ktor/server/application/RouteScopedPluginBuilder;", "", "body", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "pipeline", "configure", "Lio/ktor/server/application/PluginInstance;", "install", "(Lio/ktor/server/application/ApplicationCallPipeline;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/application/PluginInstance;", "Lkotlin/jvm/functions/Function1;", "Lio/ktor/util/AttributeKey;", Action.KEY_ATTRIBUTE, "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class RouteScopedPluginImpl<PluginConfigT> implements RouteScopedPlugin<PluginConfigT> {
    private final Function1<RouteScopedPluginBuilder<PluginConfigT>, Unit> body;
    private final Function1<ApplicationCallPipeline, PluginConfigT> createConfiguration;
    private final AttributeKey<PluginInstance> key;

    /* JADX WARN: Multi-variable type inference failed */
    public RouteScopedPluginImpl(String str, Function1<? super ApplicationCallPipeline, ? extends PluginConfigT> function1, Function1<? super RouteScopedPluginBuilder<PluginConfigT>, Unit> function2) {
        fgh fghVarB;
        str.getClass();
        function1.getClass();
        function2.getClass();
        this.createConfiguration = function1;
        this.body = function2;
        ceh cehVarB = tos.a.b(PluginInstance.class);
        try {
            fghVarB = tos.b(PluginInstance.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        this.key = new AttributeKey<>(str, new TypeInfo(cehVarB, fghVarB));
    }

    @Override // io.ktor.server.application.Plugin
    public AttributeKey<PluginInstance> getKey() {
        return this.key;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.server.application.Plugin
    public PluginInstance install(ApplicationCallPipeline pipeline, Function1<? super PluginConfigT, Unit> configure) {
        Application application;
        pipeline.getClass();
        configure.getClass();
        if (pipeline instanceof RoutingNode) {
            application = RoutingRootKt.getApplication((Route) pipeline);
        } else {
            if (!(pipeline instanceof Application)) {
                bwm.v(tos.a.b(pipeline.getClass()), "Unsupported pipeline type: ");
                return null;
            }
            application = (Application) pipeline;
        }
        return CreatePluginUtilsKt.createRouteScopedPluginInstance(this, application, pipeline, this.body, this.createConfiguration, configure);
    }
}
