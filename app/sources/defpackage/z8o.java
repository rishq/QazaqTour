package defpackage;

import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z8o extends v4e implements Function0 {
    public static final z8o b = new z8o(0, nat.class, "sdkDefaultResource", "sdkDefaultResource()Lio/opentelemetry/kotlin/resource/Resource;", 1);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new jat(new ub2(Integer.MAX_VALUE, sjk.f(new Pair("service.name", "unknown_service"), new Pair("telemetry.sdk.name", "opentelemetry"), new Pair("telemetry.sdk.language", "kotlin"), new Pair("telemetry.sdk.version", "0.6.0")), 2), null);
    }
}
