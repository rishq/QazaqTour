package io.embrace.android.embracesdk.internal.config.instrumented.schema;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lio/embrace/android/embracesdk/internal/config/instrumented/schema/InstrumentedConfig;", "", "baseUrls", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/BaseUrlConfig;", "getBaseUrls", "()Lio/embrace/android/embracesdk/internal/config/instrumented/schema/BaseUrlConfig;", "enabledFeatures", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/EnabledFeatureConfig;", "getEnabledFeatures", "()Lio/embrace/android/embracesdk/internal/config/instrumented/schema/EnabledFeatureConfig;", "networkCapture", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/NetworkCaptureConfig;", "getNetworkCapture", "()Lio/embrace/android/embracesdk/internal/config/instrumented/schema/NetworkCaptureConfig;", "otelLimits", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/OtelLimitsConfig;", "getOtelLimits", "()Lio/embrace/android/embracesdk/internal/config/instrumented/schema/OtelLimitsConfig;", "project", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/ProjectConfig;", "getProject", "()Lio/embrace/android/embracesdk/internal/config/instrumented/schema/ProjectConfig;", "redaction", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/RedactionConfig;", "getRedaction", "()Lio/embrace/android/embracesdk/internal/config/instrumented/schema/RedactionConfig;", "symbols", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/Base64SharedObjectFilesMap;", "getSymbols", "()Lio/embrace/android/embracesdk/internal/config/instrumented/schema/Base64SharedObjectFilesMap;", "embrace-android-sdk:embrace-android-payload"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface InstrumentedConfig {
    BaseUrlConfig getBaseUrls();

    EnabledFeatureConfig getEnabledFeatures();

    NetworkCaptureConfig getNetworkCapture();

    OtelLimitsConfig getOtelLimits();

    ProjectConfig getProject();

    RedactionConfig getRedaction();

    Base64SharedObjectFilesMap getSymbols();
}
