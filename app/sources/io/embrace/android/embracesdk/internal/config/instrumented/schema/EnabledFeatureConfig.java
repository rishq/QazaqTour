package io.embrace.android.embracesdk.internal.config.instrumented.schema;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016¨\u0006\u001d"}, d2 = {"Lio/embrace/android/embracesdk/internal/config/instrumented/schema/EnabledFeatureConfig;", "", "isActivityBreadcrumbCaptureEnabled", "", "isComposeClickCaptureEnabled", "isViewClickCoordinateCaptureEnabled", "isPowerSaveModeCaptureEnabled", "isNetworkConnectivityCaptureEnabled", "isThreadBlockageCaptureEnabled", "isDiskUsageCaptureEnabled", "isJvmCrashCaptureEnabled", "isNativeCrashCaptureEnabled", "isAeiCaptureEnabled", "is3rdPartySigHandlerDetectionEnabled", "isBackgroundActivityCaptureEnabled", "isWebViewBreadcrumbCaptureEnabled", "isWebViewBreadcrumbQueryParamCaptureEnabled", "isFcmPiiDataCaptureEnabled", "isRequestContentLengthCaptureEnabled", "isOkHttpResponseBodySizeCaptureEnabled", "isHttpUrlConnectionCaptureEnabled", "isHucLiteInstrumentationEnabled", "isNetworkSpanForwardingEnabled", "isTraceparentInjectionEnabled", "isUiLoadTracingEnabled", "isUiLoadTracingTraceAll", "isEndStartupWithAppReadyEnabled", "isOtelKotlinSdkEnabled", "isActivityProcessLifecycleTrackerEnabled", "embrace-android-sdk:embrace-android-payload"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface EnabledFeatureConfig {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean is3rdPartySigHandlerDetectionEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return false;
        }

        public static boolean isActivityBreadcrumbCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return true;
        }

        public static boolean isActivityProcessLifecycleTrackerEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return false;
        }

        public static boolean isAeiCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return true;
        }

        public static boolean isBackgroundActivityCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return false;
        }

        public static boolean isComposeClickCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return false;
        }

        public static boolean isDiskUsageCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return true;
        }

        public static boolean isEndStartupWithAppReadyEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return false;
        }

        public static boolean isFcmPiiDataCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return false;
        }

        public static boolean isHttpUrlConnectionCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return false;
        }

        public static boolean isHucLiteInstrumentationEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return true;
        }

        public static boolean isJvmCrashCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return true;
        }

        public static boolean isNativeCrashCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return true;
        }

        public static boolean isNetworkConnectivityCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return true;
        }

        public static boolean isNetworkSpanForwardingEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return false;
        }

        public static boolean isOkHttpResponseBodySizeCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return false;
        }

        public static boolean isOtelKotlinSdkEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return false;
        }

        public static boolean isPowerSaveModeCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return true;
        }

        public static boolean isRequestContentLengthCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return false;
        }

        public static boolean isThreadBlockageCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return true;
        }

        public static boolean isTraceparentInjectionEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return false;
        }

        public static boolean isUiLoadTracingEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return true;
        }

        public static boolean isUiLoadTracingTraceAll(EnabledFeatureConfig enabledFeatureConfig) {
            return true;
        }

        public static boolean isViewClickCoordinateCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return false;
        }

        public static boolean isWebViewBreadcrumbCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return true;
        }

        public static boolean isWebViewBreadcrumbQueryParamCaptureEnabled(EnabledFeatureConfig enabledFeatureConfig) {
            return true;
        }
    }

    boolean is3rdPartySigHandlerDetectionEnabled();

    boolean isActivityBreadcrumbCaptureEnabled();

    boolean isActivityProcessLifecycleTrackerEnabled();

    boolean isAeiCaptureEnabled();

    boolean isBackgroundActivityCaptureEnabled();

    boolean isComposeClickCaptureEnabled();

    boolean isDiskUsageCaptureEnabled();

    boolean isEndStartupWithAppReadyEnabled();

    boolean isFcmPiiDataCaptureEnabled();

    boolean isHttpUrlConnectionCaptureEnabled();

    boolean isHucLiteInstrumentationEnabled();

    boolean isJvmCrashCaptureEnabled();

    boolean isNativeCrashCaptureEnabled();

    boolean isNetworkConnectivityCaptureEnabled();

    boolean isNetworkSpanForwardingEnabled();

    boolean isOkHttpResponseBodySizeCaptureEnabled();

    boolean isOtelKotlinSdkEnabled();

    boolean isPowerSaveModeCaptureEnabled();

    boolean isRequestContentLengthCaptureEnabled();

    boolean isThreadBlockageCaptureEnabled();

    boolean isTraceparentInjectionEnabled();

    boolean isUiLoadTracingEnabled();

    boolean isUiLoadTracingTraceAll();

    boolean isViewClickCoordinateCaptureEnabled();

    boolean isWebViewBreadcrumbCaptureEnabled();

    boolean isWebViewBreadcrumbQueryParamCaptureEnabled();
}
