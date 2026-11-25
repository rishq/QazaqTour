package io.embrace.android.embracesdk.internal.config.instrumented;

import io.embrace.android.embracesdk.internal.config.instrumented.schema.Base64SharedObjectFilesMap;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.BaseUrlConfig;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.NetworkCaptureConfig;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.ProjectConfig;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.RedactionConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@EmbraceInstrumented
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lio/embrace/android/embracesdk/internal/config/instrumented/InstrumentedConfigImpl;", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/InstrumentedConfig;", "<init>", "()V", "baseUrls", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/BaseUrlConfig;", "getBaseUrls", "()Lio/embrace/android/embracesdk/internal/config/instrumented/schema/BaseUrlConfig;", "enabledFeatures", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/EnabledFeatureConfig;", "getEnabledFeatures", "()Lio/embrace/android/embracesdk/internal/config/instrumented/schema/EnabledFeatureConfig;", "networkCapture", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/NetworkCaptureConfig;", "getNetworkCapture", "()Lio/embrace/android/embracesdk/internal/config/instrumented/schema/NetworkCaptureConfig;", "otelLimits", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/OtelLimitsConfig;", "getOtelLimits", "()Lio/embrace/android/embracesdk/internal/config/instrumented/schema/OtelLimitsConfig;", "project", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/ProjectConfig;", "getProject", "()Lio/embrace/android/embracesdk/internal/config/instrumented/schema/ProjectConfig;", "redaction", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/RedactionConfig;", "getRedaction", "()Lio/embrace/android/embracesdk/internal/config/instrumented/schema/RedactionConfig;", "symbols", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/Base64SharedObjectFilesMap;", "getSymbols", "()Lio/embrace/android/embracesdk/internal/config/instrumented/schema/Base64SharedObjectFilesMap;", "embrace-android-sdk:embrace-android-payload"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InstrumentedConfigImpl implements InstrumentedConfig {
    public static final InstrumentedConfigImpl INSTANCE = new InstrumentedConfigImpl();
    private static final BaseUrlConfig baseUrls = BaseUrlConfigImpl.INSTANCE;
    private static final EnabledFeatureConfig enabledFeatures = EnabledFeatureConfigImpl.INSTANCE;
    private static final NetworkCaptureConfig networkCapture = NetworkCaptureConfigImpl.INSTANCE;
    private static final OtelLimitsConfig otelLimits = OtelLimitsConfigImpl.INSTANCE;
    private static final ProjectConfig project = ProjectConfigImpl.INSTANCE;
    private static final RedactionConfig redaction = RedactionConfigImpl.INSTANCE;
    private static final Base64SharedObjectFilesMap symbols = Base64SharedObjectFilesMapImpl.INSTANCE;

    private InstrumentedConfigImpl() {
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig
    public BaseUrlConfig getBaseUrls() {
        return baseUrls;
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig
    public EnabledFeatureConfig getEnabledFeatures() {
        return enabledFeatures;
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig
    public NetworkCaptureConfig getNetworkCapture() {
        return networkCapture;
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig
    public OtelLimitsConfig getOtelLimits() {
        return otelLimits;
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig
    public ProjectConfig getProject() {
        return project;
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig
    public RedactionConfig getRedaction() {
        return redaction;
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig
    public Base64SharedObjectFilesMap getSymbols() {
        return symbols;
    }
}
