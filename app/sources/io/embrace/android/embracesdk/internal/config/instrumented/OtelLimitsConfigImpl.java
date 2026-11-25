package io.embrace.android.embracesdk.internal.config.instrumented;

import io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@EmbraceInstrumented
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/embrace/android/embracesdk/internal/config/instrumented/OtelLimitsConfigImpl;", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/OtelLimitsConfig;", "<init>", "()V", "embrace-android-sdk:embrace-android-payload"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OtelLimitsConfigImpl implements OtelLimitsConfig {
    public static final OtelLimitsConfigImpl INSTANCE = new OtelLimitsConfigImpl();

    private OtelLimitsConfigImpl() {
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig
    public /* bridge */ String getExceptionEventName() {
        return OtelLimitsConfig.DefaultImpls.getExceptionEventName(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig
    public /* bridge */ int getMaxCustomAttributeCount() {
        return OtelLimitsConfig.DefaultImpls.getMaxCustomAttributeCount(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig
    public /* bridge */ int getMaxCustomAttributeKeyLength() {
        return OtelLimitsConfig.DefaultImpls.getMaxCustomAttributeKeyLength(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig
    public /* bridge */ int getMaxCustomAttributeValueLength() {
        return OtelLimitsConfig.DefaultImpls.getMaxCustomAttributeValueLength(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig
    public /* bridge */ int getMaxCustomEventCount() {
        return OtelLimitsConfig.DefaultImpls.getMaxCustomEventCount(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig
    public /* bridge */ int getMaxCustomLinkCount() {
        return OtelLimitsConfig.DefaultImpls.getMaxCustomLinkCount(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig
    public /* bridge */ int getMaxEventAttributeCount() {
        return OtelLimitsConfig.DefaultImpls.getMaxEventAttributeCount(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig
    public /* bridge */ int getMaxInternalAttributeKeyLength() {
        return OtelLimitsConfig.DefaultImpls.getMaxInternalAttributeKeyLength(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig
    public /* bridge */ int getMaxInternalAttributeValueLength() {
        return OtelLimitsConfig.DefaultImpls.getMaxInternalAttributeValueLength(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig
    public /* bridge */ int getMaxInternalNameLength() {
        return OtelLimitsConfig.DefaultImpls.getMaxInternalNameLength(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig
    public /* bridge */ int getMaxNameLength() {
        return OtelLimitsConfig.DefaultImpls.getMaxNameLength(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig
    public /* bridge */ int getMaxSystemAttributeCount() {
        return OtelLimitsConfig.DefaultImpls.getMaxSystemAttributeCount(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig
    public /* bridge */ int getMaxSystemEventCount() {
        return OtelLimitsConfig.DefaultImpls.getMaxSystemEventCount(this);
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig
    public /* bridge */ int getMaxSystemLinkCount() {
        return OtelLimitsConfig.DefaultImpls.getMaxSystemLinkCount(this);
    }
}
