package io.embrace.android.embracesdk.internal.config.instrumented;

import io.embrace.android.embracesdk.internal.config.instrumented.schema.ProjectConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@EmbraceInstrumented
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/embrace/android/embracesdk/internal/config/instrumented/ProjectConfigImpl;", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/ProjectConfig;", "<init>", "()V", "embrace-android-sdk:embrace-android-payload"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProjectConfigImpl implements ProjectConfig {
    public static final ProjectConfigImpl INSTANCE = new ProjectConfigImpl();

    private ProjectConfigImpl() {
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.ProjectConfig
    public /* bridge */ String getAppFramework() {
        return ProjectConfig.DefaultImpls.getAppFramework(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.ProjectConfig
    public /* bridge */ String getAppId() {
        ProjectConfig.DefaultImpls.getAppId(this);
        return "rEvQ4";
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.ProjectConfig
    public /* bridge */ String getBuildFlavor() {
        ProjectConfig.DefaultImpls.getBuildFlavor(this);
        return "production";
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.ProjectConfig
    public /* bridge */ String getBuildId() {
        ProjectConfig.DefaultImpls.getBuildId(this);
        return "875CBB03E279450389DF58F34A30D512";
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.ProjectConfig
    public /* bridge */ String getBuildType() {
        ProjectConfig.DefaultImpls.getBuildType(this);
        return "release";
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.ProjectConfig
    public /* bridge */ String getPackageName() {
        ProjectConfig.DefaultImpls.getPackageName(this);
        return "com.qazaqtour.qazaqtour";
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.ProjectConfig
    public /* bridge */ String getReactNativeBundleId() {
        return ProjectConfig.DefaultImpls.getReactNativeBundleId(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.ProjectConfig
    public /* bridge */ String getVersionCode() {
        ProjectConfig.DefaultImpls.getVersionCode(this);
        return "60564";
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.ProjectConfig
    public /* bridge */ String getVersionName() {
        ProjectConfig.DefaultImpls.getVersionName(this);
        return "26.11.30";
    }
}
