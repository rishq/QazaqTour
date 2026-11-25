package io.ktor.server.engine;

import defpackage.wd1;
import io.ktor.server.application.ApplicationEnvironment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a(\u0010\u0006\u001a\u00020\u00052\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/Function1;", "Lio/ktor/server/engine/ApplicationEnvironmentBuilder;", "", "Lr5c;", "block", "Lio/ktor/server/application/ApplicationEnvironment;", "applicationEnvironment", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/server/application/ApplicationEnvironment;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ApplicationEnvironmentBuilderKt {
    public static final ApplicationEnvironment applicationEnvironment(Function1<? super ApplicationEnvironmentBuilder, Unit> function1) {
        function1.getClass();
        ApplicationEnvironmentBuilder applicationEnvironmentBuilder = new ApplicationEnvironmentBuilder();
        function1.invoke(applicationEnvironmentBuilder);
        return applicationEnvironmentBuilder.build();
    }

    public static /* synthetic */ ApplicationEnvironment applicationEnvironment$default(Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new wd1((byte) 6);
        }
        return applicationEnvironment(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit applicationEnvironment$lambda$0(ApplicationEnvironmentBuilder applicationEnvironmentBuilder) {
        applicationEnvironmentBuilder.getClass();
        return Unit.a;
    }
}
