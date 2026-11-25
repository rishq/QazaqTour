package defpackage;

import io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class al3 {
    public final mys a;
    public final EnabledFeatureConfig b;

    public al3(InstrumentedConfig instrumentedConfig, mys mysVar) {
        instrumentedConfig.getClass();
        this.a = mysVar;
        this.b = instrumentedConfig.getEnabledFeatures();
    }

    public final int a() {
        i910 i910Var;
        Integer num;
        mys mysVar = this.a;
        if (mysVar == null || (i910Var = mysVar.e) == null || (num = i910Var.a) == null) {
            return 100;
        }
        return num.intValue();
    }
}
