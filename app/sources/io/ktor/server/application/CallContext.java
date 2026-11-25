package io.ktor.server.application;

import ch.qos.logback.core.CoreConstants;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.utils.io.KtorDsl;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@KtorDsl
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B#\b\u0000\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0010\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00050\u00048\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lio/ktor/server/application/CallContext;", "", "PluginConfig", "pluginConfig", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/server/application/PipelineCall;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Ljava/lang/Object;Lio/ktor/util/pipeline/PipelineContext;)V", "", "finish$ktor_server_core", "()V", "finish", "Ljava/lang/Object;", "getPluginConfig", "()Ljava/lang/Object;", "Lio/ktor/util/pipeline/PipelineContext;", "getContext", "()Lio/ktor/util/pipeline/PipelineContext;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class CallContext<PluginConfig> {
    private final PipelineContext<?, PipelineCall> context;
    private final PluginConfig pluginConfig;

    public CallContext(PluginConfig pluginconfig, PipelineContext<?, PipelineCall> pipelineContext) {
        pluginconfig.getClass();
        pipelineContext.getClass();
        this.pluginConfig = pluginconfig;
        this.context = pipelineContext;
    }

    public final void finish$ktor_server_core() {
        getContext().finish();
    }

    public PipelineContext<?, PipelineCall> getContext() {
        return this.context;
    }

    public final PluginConfig getPluginConfig() {
        return this.pluginConfig;
    }
}
