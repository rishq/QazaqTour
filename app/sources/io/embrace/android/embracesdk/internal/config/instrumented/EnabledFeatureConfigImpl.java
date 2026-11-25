package io.embrace.android.embracesdk.internal.config.instrumented;

import io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@EmbraceInstrumented
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/embrace/android/embracesdk/internal/config/instrumented/EnabledFeatureConfigImpl;", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/EnabledFeatureConfig;", "<init>", "()V", "embrace-android-sdk:embrace-android-payload"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EnabledFeatureConfigImpl implements EnabledFeatureConfig {
    public static final EnabledFeatureConfigImpl INSTANCE = new EnabledFeatureConfigImpl();

    private EnabledFeatureConfigImpl() {
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean is3rdPartySigHandlerDetectionEnabled() {
        return EnabledFeatureConfig.DefaultImpls.is3rdPartySigHandlerDetectionEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isActivityBreadcrumbCaptureEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isActivityBreadcrumbCaptureEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isActivityProcessLifecycleTrackerEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isActivityProcessLifecycleTrackerEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isAeiCaptureEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isAeiCaptureEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isBackgroundActivityCaptureEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isBackgroundActivityCaptureEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isComposeClickCaptureEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isComposeClickCaptureEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isDiskUsageCaptureEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isDiskUsageCaptureEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isEndStartupWithAppReadyEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isEndStartupWithAppReadyEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isFcmPiiDataCaptureEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isFcmPiiDataCaptureEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isHttpUrlConnectionCaptureEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isHttpUrlConnectionCaptureEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isHucLiteInstrumentationEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isHucLiteInstrumentationEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isJvmCrashCaptureEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isJvmCrashCaptureEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isNativeCrashCaptureEnabled() {
        EnabledFeatureConfig.DefaultImpls.isNativeCrashCaptureEnabled(this);
        return true;
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isNetworkConnectivityCaptureEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isNetworkConnectivityCaptureEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isNetworkSpanForwardingEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isNetworkSpanForwardingEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isOkHttpResponseBodySizeCaptureEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isOkHttpResponseBodySizeCaptureEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isOtelKotlinSdkEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isOtelKotlinSdkEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isPowerSaveModeCaptureEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isPowerSaveModeCaptureEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isRequestContentLengthCaptureEnabled() {
        EnabledFeatureConfig.DefaultImpls.isRequestContentLengthCaptureEnabled(this);
        return true;
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isThreadBlockageCaptureEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isThreadBlockageCaptureEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isTraceparentInjectionEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isTraceparentInjectionEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isUiLoadTracingEnabled() {
        EnabledFeatureConfig.DefaultImpls.isUiLoadTracingEnabled(this);
        return true;
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isUiLoadTracingTraceAll() {
        EnabledFeatureConfig.DefaultImpls.isUiLoadTracingTraceAll(this);
        return true;
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isViewClickCoordinateCaptureEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isViewClickCoordinateCaptureEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isWebViewBreadcrumbCaptureEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isWebViewBreadcrumbCaptureEnabled(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig
    public /* bridge */ boolean isWebViewBreadcrumbQueryParamCaptureEnabled() {
        return EnabledFeatureConfig.DefaultImpls.isWebViewBreadcrumbQueryParamCaptureEnabled(this);
    }
}
