package defpackage;

import io.ktor.client.plugins.HttpRequestRetryConfig;
import io.ktor.client.plugins.HttpRetryDelayContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b5g implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function2 d;

    public /* synthetic */ b5g(boolean z, Function2 function2) {
        this.c = z;
        this.d = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function2 function2 = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                return Long.valueOf(HttpRequestRetryConfig.delayMillis$lambda$6(z, function2, (HttpRetryDelayContext) obj, ((Integer) obj2).intValue()));
            default:
                ((Integer) obj2).getClass();
                egj.w(z, function2, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ b5g(boolean z, Function2 function2, int i) {
        this.c = z;
        this.d = function2;
    }
}
