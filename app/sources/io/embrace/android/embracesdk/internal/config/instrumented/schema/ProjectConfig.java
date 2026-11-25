package io.embrace.android.embracesdk.internal.config.instrumented.schema;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\f"}, d2 = {"Lio/embrace/android/embracesdk/internal/config/instrumented/schema/ProjectConfig;", "", "getAppId", "", "getAppFramework", "getBuildId", "getBuildType", "getBuildFlavor", "getReactNativeBundleId", "getVersionName", "getVersionCode", "getPackageName", "embrace-android-sdk:embrace-android-payload"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ProjectConfig {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String getAppFramework(ProjectConfig projectConfig) {
            return null;
        }

        public static String getAppId(ProjectConfig projectConfig) {
            return null;
        }

        public static String getBuildFlavor(ProjectConfig projectConfig) {
            return null;
        }

        public static String getBuildId(ProjectConfig projectConfig) {
            return null;
        }

        public static String getBuildType(ProjectConfig projectConfig) {
            return null;
        }

        public static String getPackageName(ProjectConfig projectConfig) {
            return null;
        }

        public static String getReactNativeBundleId(ProjectConfig projectConfig) {
            return null;
        }

        public static String getVersionCode(ProjectConfig projectConfig) {
            return null;
        }

        public static String getVersionName(ProjectConfig projectConfig) {
            return null;
        }
    }

    String getAppFramework();

    String getAppId();

    String getBuildFlavor();

    String getBuildId();

    String getBuildType();

    String getPackageName();

    String getReactNativeBundleId();

    String getVersionCode();

    String getVersionName();
}
