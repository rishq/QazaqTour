package io.embrace.android.embracesdk.internal.config.instrumented.schema;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0012"}, d2 = {"Lio/embrace/android/embracesdk/internal/config/instrumented/schema/OtelLimitsConfig;", "", "getMaxInternalNameLength", "", "getMaxNameLength", "getMaxCustomEventCount", "getMaxSystemEventCount", "getMaxCustomAttributeCount", "getMaxSystemAttributeCount", "getMaxEventAttributeCount", "getMaxCustomLinkCount", "getMaxSystemLinkCount", "getMaxInternalAttributeKeyLength", "getMaxInternalAttributeValueLength", "getMaxCustomAttributeKeyLength", "getMaxCustomAttributeValueLength", "getExceptionEventName", "", "embrace-android-sdk:embrace-android-payload"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface OtelLimitsConfig {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String getExceptionEventName(OtelLimitsConfig otelLimitsConfig) {
            return "exception";
        }

        public static int getMaxCustomAttributeCount(OtelLimitsConfig otelLimitsConfig) {
            return 100;
        }

        public static int getMaxCustomAttributeKeyLength(OtelLimitsConfig otelLimitsConfig) {
            return 128;
        }

        public static int getMaxCustomAttributeValueLength(OtelLimitsConfig otelLimitsConfig) {
            return 1024;
        }

        public static int getMaxCustomEventCount(OtelLimitsConfig otelLimitsConfig) {
            return 10;
        }

        public static int getMaxCustomLinkCount(OtelLimitsConfig otelLimitsConfig) {
            return 10;
        }

        public static int getMaxEventAttributeCount(OtelLimitsConfig otelLimitsConfig) {
            return 10;
        }

        public static int getMaxInternalAttributeKeyLength(OtelLimitsConfig otelLimitsConfig) {
            return 1000;
        }

        public static int getMaxInternalAttributeValueLength(OtelLimitsConfig otelLimitsConfig) {
            return 2000;
        }

        public static int getMaxInternalNameLength(OtelLimitsConfig otelLimitsConfig) {
            return 2000;
        }

        public static int getMaxNameLength(OtelLimitsConfig otelLimitsConfig) {
            return 128;
        }

        public static int getMaxSystemAttributeCount(OtelLimitsConfig otelLimitsConfig) {
            return 300;
        }

        public static int getMaxSystemEventCount(OtelLimitsConfig otelLimitsConfig) {
            return 2000;
        }

        public static int getMaxSystemLinkCount(OtelLimitsConfig otelLimitsConfig) {
            return 100;
        }
    }

    String getExceptionEventName();

    int getMaxCustomAttributeCount();

    int getMaxCustomAttributeKeyLength();

    int getMaxCustomAttributeValueLength();

    int getMaxCustomEventCount();

    int getMaxCustomLinkCount();

    int getMaxEventAttributeCount();

    int getMaxInternalAttributeKeyLength();

    int getMaxInternalAttributeValueLength();

    int getMaxInternalNameLength();

    int getMaxNameLength();

    int getMaxSystemAttributeCount();

    int getMaxSystemEventCount();

    int getMaxSystemLinkCount();
}
