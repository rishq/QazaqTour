package io.embrace.android.embracesdk.internal.config.instrumented.schema;

import defpackage.aaa;
import defpackage.y9a;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0014\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bH\u0016¨\u0006\u000b"}, d2 = {"Lio/embrace/android/embracesdk/internal/config/instrumented/schema/NetworkCaptureConfig;", "", "getRequestLimitPerDomain", "", "getLimitsByDomain", "", "", "getIgnoredRequestPatternList", "", "getNetworkBodyCapturePublicKey", "getTraceparentOnlyAllowDomains", "embrace-android-sdk:embrace-android-payload"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface NetworkCaptureConfig {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static List<String> getIgnoredRequestPatternList(NetworkCaptureConfig networkCaptureConfig) {
            return y9a.b;
        }

        public static Map<String, String> getLimitsByDomain(NetworkCaptureConfig networkCaptureConfig) {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            return aaaVar;
        }

        public static String getNetworkBodyCapturePublicKey(NetworkCaptureConfig networkCaptureConfig) {
            return null;
        }

        public static int getRequestLimitPerDomain(NetworkCaptureConfig networkCaptureConfig) {
            return 1000;
        }

        public static List<String> getTraceparentOnlyAllowDomains(NetworkCaptureConfig networkCaptureConfig) {
            return null;
        }
    }

    List<String> getIgnoredRequestPatternList();

    Map<String, String> getLimitsByDomain();

    String getNetworkBodyCapturePublicKey();

    int getRequestLimitPerDomain();

    List<String> getTraceparentOnlyAllowDomains();
}
