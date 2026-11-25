package defpackage;

import com.alltrails.ui.alerts.compose.UiAlertSnackbarDialogFragment;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.engine.HttpClientEngineKt;
import io.ktor.client.engine.okhttp.OkHttpConfig;
import io.ktor.server.http.content.StaticContentConfig;
import io.ktor.websocket.Frame;
import io.ktor.websocket.WebSocketDeflateExtension;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i4g implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ i4g(Function1 function1, Function1 function2, byte b) {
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
                return HttpClientConfig.engine$lambda$1(function2, function1, (HttpClientEngineConfig) obj);
            case 1:
                return HttpClientEngineKt.AnonymousClass1.create$lambda$0(function2, function1, (HttpClientEngineConfig) obj);
            case 2:
                UiAlertSnackbarDialogFragment uiAlertSnackbarDialogFragment = (UiAlertSnackbarDialogFragment) obj;
                uiAlertSnackbarDialogFragment.getClass();
                uiAlertSnackbarDialogFragment.t = new k5a(function2, (byte) 17);
                uiAlertSnackbarDialogFragment.u = new k5a(function1, (byte) 18);
                return Unit.a;
            case 3:
                return OkHttpConfig.config$lambda$1(function2, function1, (t2o) obj);
            case 4:
                g1m g1mVar = (g1m) obj;
                g1mVar.getClass();
                tom tomVar = g1mVar.a;
                et9 analyticsSection = tomVar.getAnalyticsSection();
                u0m u0mVar = g1mVar instanceof u0m ? (u0m) g1mVar : null;
                function2.invoke(new t3m(analyticsSection, true, u0mVar != null ? u0mVar.b() : null));
                function1.invoke(tomVar);
                return Unit.a;
            case 5:
                tom tomVar2 = (tom) obj;
                tomVar2.getClass();
                if (tomVar2 == tom.PersistentFooterDrivingDirections) {
                    function2.invoke(r3m.b);
                }
                function1.invoke(tomVar2);
                return Unit.a;
            case 6:
                String str = (String) obj;
                str.getClass();
                function2.invoke(str);
                function1.invoke(new qkt(str));
                return Unit.a;
            case 7:
                return Boolean.valueOf(StaticContentConfig.exclude$lambda$4(function2, function1, obj));
            case 8:
                return Boolean.valueOf(WebSocketDeflateExtension.Config.compressIf$lambda$3(function2, function1, (Frame) obj));
            default:
                return WebSocketDeflateExtension.Config.configureProtocols$lambda$2(function2, function1, (List) obj);
        }
    }
}
