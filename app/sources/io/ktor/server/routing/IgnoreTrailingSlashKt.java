package io.ktor.server.routing;

import defpackage.ceh;
import defpackage.fgh;
import defpackage.hyf;
import defpackage.tos;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.application.ApplicationPlugin;
import io.ktor.server.application.CreatePluginUtilsKt;
import io.ktor.server.application.PluginBuilder;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"(\u0010\u000b\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00058@@BX\u0080\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\"\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, d2 = {"Lio/ktor/util/AttributeKey;", "", "IgnoreTrailingSlashAttributeKey", "Lio/ktor/util/AttributeKey;", "Lio/ktor/server/application/ApplicationCall;", "", "value", "getIgnoreTrailingSlash", "(Lio/ktor/server/application/ApplicationCall;)Z", "setIgnoreTrailingSlash", "(Lio/ktor/server/application/ApplicationCall;Z)V", "ignoreTrailingSlash", "Lio/ktor/server/application/ApplicationPlugin;", "IgnoreTrailingSlash", "Lio/ktor/server/application/ApplicationPlugin;", "()Lio/ktor/server/application/ApplicationPlugin;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IgnoreTrailingSlashKt {
    private static final ApplicationPlugin<Unit> IgnoreTrailingSlash;
    private static final AttributeKey<Unit> IgnoreTrailingSlashAttributeKey;

    static {
        fgh fghVarB;
        ceh cehVarB = tos.a.b(Unit.class);
        try {
            fghVarB = tos.b(Unit.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        IgnoreTrailingSlashAttributeKey = new AttributeKey<>("IgnoreTrailingSlashAttributeKey", new TypeInfo(cehVarB, fghVarB));
        IgnoreTrailingSlash = CreatePluginUtilsKt.createApplicationPlugin("IgnoreTrailingSlash", new hyf((byte) 15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IgnoreTrailingSlash$lambda$0(PluginBuilder pluginBuilder) {
        pluginBuilder.getClass();
        pluginBuilder.onCall(new IgnoreTrailingSlashKt$IgnoreTrailingSlash$1$1(null));
        return Unit.a;
    }

    public static final boolean getIgnoreTrailingSlash(ApplicationCall applicationCall) {
        applicationCall.getClass();
        return applicationCall.getAttributes().contains(IgnoreTrailingSlashAttributeKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setIgnoreTrailingSlash(ApplicationCall applicationCall, boolean z) {
        if (z) {
            applicationCall.getAttributes().put(IgnoreTrailingSlashAttributeKey, Unit.a);
        } else {
            applicationCall.getAttributes().remove(IgnoreTrailingSlashAttributeKey);
        }
    }

    public static final ApplicationPlugin<Unit> getIgnoreTrailingSlash() {
        return IgnoreTrailingSlash;
    }
}
