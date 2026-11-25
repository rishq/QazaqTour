package io.embrace.android.embracesdk.internal.config.instrumented;

import io.embrace.android.embracesdk.internal.config.instrumented.schema.RedactionConfig;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@EmbraceInstrumented
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/embrace/android/embracesdk/internal/config/instrumented/RedactionConfigImpl;", "Lio/embrace/android/embracesdk/internal/config/instrumented/schema/RedactionConfig;", "<init>", "()V", "embrace-android-sdk:embrace-android-payload"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RedactionConfigImpl implements RedactionConfig {
    public static final RedactionConfigImpl INSTANCE = new RedactionConfigImpl();

    private RedactionConfigImpl() {
    }

    @Override // io.embrace.android.embracesdk.internal.config.instrumented.schema.RedactionConfig
    public /* bridge */ List<String> getSensitiveKeysDenylist() {
        return RedactionConfig.DefaultImpls.getSensitiveKeysDenylist(this);
    }
}
