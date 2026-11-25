package io.ktor.server.config;

import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lio/ktor/server/config/ConfigLoader;", "", "", "path", "Lio/ktor/server/config/ApplicationConfig;", "load", "(Ljava/lang/String;)Lio/ktor/server/config/ApplicationConfig;", "Companion", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ConfigLoader {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/ktor/server/config/ConfigLoader$Companion;", "", "<init>", "()V", "", "path", "Lio/ktor/server/config/ApplicationConfig;", "load", "(Ljava/lang/String;)Lio/ktor/server/config/ApplicationConfig;", "loadDefault", "()Lio/ktor/server/config/ApplicationConfig;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public static /* synthetic */ ApplicationConfig load$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.load(str);
        }

        private final ApplicationConfig loadDefault() {
            for (String str : ConfigLoadersJvmKt.getCONFIG_PATH()) {
                Iterator<ConfigLoader> it = ConfigLoadersJvmKt.getConfigLoaders().iterator();
                while (it.hasNext()) {
                    ApplicationConfig applicationConfigLoad = it.next().load(str);
                    if (applicationConfigLoad != null) {
                        return applicationConfigLoad;
                    }
                }
            }
            return null;
        }

        public final ApplicationConfig load(String path) {
            ApplicationConfig applicationConfigLoadDefault;
            if (path == null && (applicationConfigLoadDefault = loadDefault()) != null) {
                return applicationConfigLoadDefault;
            }
            Iterator<ConfigLoader> it = ConfigLoadersJvmKt.getConfigLoaders().iterator();
            while (it.hasNext()) {
                ApplicationConfig applicationConfigLoad = it.next().load(path);
                if (applicationConfigLoad != null) {
                    return applicationConfigLoad;
                }
            }
            return new MapApplicationConfig();
        }
    }

    ApplicationConfig load(String path);
}
