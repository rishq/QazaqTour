package io.embrace.android.embracesdk.internal.config.instrumented;

import io.embrace.android.embracesdk.internal.config.instrumented.schema.NetworkCaptureConfig;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@EmbraceInstrumented
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/embrace/android/embracesdk/internal/config/instrumented/NetworkCaptureConfigImpl;", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/NetworkCaptureConfig;", "<init>", "()V", "embrace-android-sdk:embrace-android-payload"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NetworkCaptureConfigImpl implements NetworkCaptureConfig {
    public static final NetworkCaptureConfigImpl INSTANCE = new NetworkCaptureConfigImpl();

    private NetworkCaptureConfigImpl() {
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.NetworkCaptureConfig
    public /* bridge */ List<String> getIgnoredRequestPatternList() {
        return NetworkCaptureConfig.DefaultImpls.getIgnoredRequestPatternList(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.NetworkCaptureConfig
    public /* bridge */ Map<String, String> getLimitsByDomain() {
        return NetworkCaptureConfig.DefaultImpls.getLimitsByDomain(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.NetworkCaptureConfig
    public /* bridge */ String getNetworkBodyCapturePublicKey() {
        return NetworkCaptureConfig.DefaultImpls.getNetworkBodyCapturePublicKey(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.NetworkCaptureConfig
    public /* bridge */ int getRequestLimitPerDomain() {
        return NetworkCaptureConfig.DefaultImpls.getRequestLimitPerDomain(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.NetworkCaptureConfig
    public /* bridge */ List<String> getTraceparentOnlyAllowDomains() {
        return NetworkCaptureConfig.DefaultImpls.getTraceparentOnlyAllowDomains(this);
    }
}
