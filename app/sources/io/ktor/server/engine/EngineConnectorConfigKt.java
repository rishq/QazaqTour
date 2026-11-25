package io.ktor.server.engine;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\b"}, d2 = {"Lio/ktor/server/engine/ApplicationEngine$Configuration;", "Lkotlin/Function1;", "Lio/ktor/server/engine/EngineConnectorBuilder;", "", "Lr5c;", "builder", "connector", "(Lio/ktor/server/engine/ApplicationEngine$Configuration;Lkotlin/jvm/functions/Function1;)V", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EngineConnectorConfigKt {
    public static final void connector(ApplicationEngine.Configuration configuration, Function1<? super EngineConnectorBuilder, Unit> function1) {
        configuration.getClass();
        function1.getClass();
        List<EngineConnectorConfig> connectors = configuration.getConnectors();
        EngineConnectorBuilder engineConnectorBuilder = new EngineConnectorBuilder(null, 1, null);
        function1.invoke(engineConnectorBuilder);
        connectors.add(engineConnectorBuilder);
    }
}
