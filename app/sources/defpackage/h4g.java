package defpackage;

import io.ktor.client.HttpClientConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h4g implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ h4g(Function1 function1, Function1 function2, byte b) {
        this.b = b;
        this.c = function1;
        this.d = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function1 function1 = this.d;
        Function1 function2 = this.c;
        switch (b) {
            case 0:
                return HttpClientConfig.install$lambda$3(function2, function1, obj);
            case 1:
                function2.invoke(obj);
                function1.invoke(obj);
                return Unit.a;
            default:
                function2.invoke(obj);
                function1.invoke(obj);
                return Unit.a;
        }
    }
}
