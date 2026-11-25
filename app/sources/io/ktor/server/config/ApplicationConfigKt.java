package io.ktor.server.config;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/ktor/server/config/ApplicationConfig;", "", Action.KEY_ATTRIBUTE, "tryGetString", "(Lio/ktor/server/config/ApplicationConfig;Ljava/lang/String;)Ljava/lang/String;", "", "tryGetStringList", "(Lio/ktor/server/config/ApplicationConfig;Ljava/lang/String;)Ljava/util/List;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ApplicationConfigKt {
    public static final String tryGetString(ApplicationConfig applicationConfig, String str) {
        applicationConfig.getClass();
        str.getClass();
        ApplicationConfigValue applicationConfigValuePropertyOrNull = applicationConfig.propertyOrNull(str);
        if (applicationConfigValuePropertyOrNull != null) {
            return applicationConfigValuePropertyOrNull.getString();
        }
        return null;
    }

    public static final List<String> tryGetStringList(ApplicationConfig applicationConfig, String str) {
        applicationConfig.getClass();
        str.getClass();
        ApplicationConfigValue applicationConfigValuePropertyOrNull = applicationConfig.propertyOrNull(str);
        if (applicationConfigValuePropertyOrNull != null) {
            return applicationConfigValuePropertyOrNull.getList();
        }
        return null;
    }
}
