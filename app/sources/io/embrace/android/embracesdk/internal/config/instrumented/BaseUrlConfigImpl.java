package io.embrace.android.embracesdk.internal.config.instrumented;

import io.embrace.android.embracesdk.internal.config.instrumented.schema.BaseUrlConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@EmbraceInstrumented
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/embrace/android/embracesdk/internal/config/instrumented/BaseUrlConfigImpl;", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/BaseUrlConfig;", "<init>", "()V", "embrace-android-sdk:embrace-android-payload"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BaseUrlConfigImpl implements BaseUrlConfig {
    public static final BaseUrlConfigImpl INSTANCE = new BaseUrlConfigImpl();

    private BaseUrlConfigImpl() {
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.BaseUrlConfig
    public /* bridge */ String getConfig() {
        return BaseUrlConfig.DefaultImpls.getConfig(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.BaseUrlConfig
    public /* bridge */ String getData() {
        return BaseUrlConfig.DefaultImpls.getData(this);
    }
}
