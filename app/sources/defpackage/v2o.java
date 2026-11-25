package defpackage;

import io.ktor.client.engine.okhttp.OkHttpConfig;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class v2o implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nvg c;

    public /* synthetic */ v2o(nvg nvgVar, byte b) {
        this.b = b;
        this.c = nvgVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        nvg nvgVar = this.c;
        t2o t2oVar = (t2o) obj;
        switch (b) {
            case 0:
                return OkHttpConfig.addNetworkInterceptor$lambda$3(nvgVar, t2oVar);
            default:
                return OkHttpConfig.addInterceptor$lambda$2(nvgVar, t2oVar);
        }
    }
}
