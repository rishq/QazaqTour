package defpackage;

import io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class kco implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ OtelLimitsConfig c;

    public /* synthetic */ kco(OtelLimitsConfig otelLimitsConfig, byte b) {
        this.b = b;
        this.c = otelLimitsConfig;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        OtelLimitsConfig otelLimitsConfig = this.c;
        switch (b) {
            case 0:
                gej gejVar = (gej) obj;
                gejVar.getClass();
                gejVar.a(otelLimitsConfig.getMaxCustomAttributeCount() + otelLimitsConfig.getMaxSystemAttributeCount());
                break;
            default:
                vuw vuwVar = (vuw) obj;
                vuwVar.getClass();
                vuwVar.b(otelLimitsConfig.getMaxCustomEventCount() + otelLimitsConfig.getMaxSystemEventCount());
                vuwVar.a(otelLimitsConfig.getMaxCustomAttributeCount() + otelLimitsConfig.getMaxSystemAttributeCount());
                vuwVar.c(otelLimitsConfig.getMaxCustomLinkCount() + otelLimitsConfig.getMaxSystemLinkCount());
                break;
        }
        return Unit.a;
    }
}
