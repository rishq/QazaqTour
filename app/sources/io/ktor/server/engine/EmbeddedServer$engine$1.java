package io.ktor.server.engine;

import defpackage.v4e;
import io.ktor.server.application.Application;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class EmbeddedServer$engine$1 extends v4e implements Function0<Application> {
    public EmbeddedServer$engine$1(Object obj) {
        super(0, obj, EmbeddedServer.class, "currentApplication", "currentApplication()Lio/ktor/server/application/Application;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Application invoke() {
        return ((EmbeddedServer) this.receiver).currentApplication();
    }
}
