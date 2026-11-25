package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import com.alltrails.ui.alerts.compose.UiAlertDialogFragment;
import com.alltrails.ui.alerts.domain.UiAlert$Parameters;
import io.ktor.server.application.ServerConfigBuilder;
import io.ktor.server.application.hooks.MonitoringEvent;
import io.ktor.server.engine.EmbeddedServerKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k5a implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ k5a(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                return EmbeddedServerKt.embeddedServer$lambda$6(function1, (ServerConfigBuilder) obj);
            case 1:
                ddc ddcVar = (ddc) obj;
                ddcVar.getClass();
                function1.invoke(ddcVar);
                return Unit.a;
            case 2:
                String str = (String) obj;
                str.getClass();
                function1.invoke(new jf2(str));
                return Unit.a;
            case 3:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                function1.invoke(m0iVar);
                return Unit.a;
            case 4:
                p5b p5bVar = (p5b) obj;
                p5bVar.getClass();
                function1.invoke(p5bVar.a);
                return Unit.a;
            case 5:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                function1.invoke(guhVar);
                return Unit.a;
            case 6:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                function1.invoke(bool);
                return Unit.a;
            case 7:
                ddc ddcVar2 = (ddc) obj;
                if (ddcVar2 != null) {
                    function1.invoke(ddcVar2);
                }
                return Unit.a;
            case 8:
                function1.invoke((w30) obj);
                return Unit.a;
            case 9:
                fr00 fr00Var = (fr00) obj;
                if (!(fr00Var instanceof nke)) {
                    k530.f("Node is not a GestureNode instance");
                    return null;
                }
                Boolean bool2 = (Boolean) function1.invoke(((nke) fr00Var).p);
                bool2.getClass();
                return bool2;
            case 10:
                bmf bmfVar = (bmf) obj;
                bmfVar.getClass();
                function1.invoke(new imf(bmfVar));
                return Unit.a;
            case 11:
                ymf ymfVar = (ymf) obj;
                ymfVar.getClass();
                function1.invoke(new jmf(ymfVar));
                return Unit.a;
            case 12:
                nm2 nm2Var = (nm2) obj;
                nm2Var.getClass();
                function1.invoke(new hf2(nm2Var));
                return Unit.a;
            case 13:
                Uri uri = (Uri) obj;
                uri.getClass();
                function1.invoke(uri);
                return Unit.a;
            case 14:
                ((Boolean) obj).booleanValue();
                function1.invoke(et1.a);
                return Unit.a;
            case 15:
                String str2 = (String) obj;
                str2.getClass();
                function1.invoke(new re2(str2));
                return Unit.a;
            case 16:
                UiAlertDialogFragment uiAlertDialogFragment = (UiAlertDialogFragment) obj;
                uiAlertDialogFragment.getClass();
                uiAlertDialogFragment.s = function1;
                return Unit.a;
            case 17:
                function1.invoke((UiAlert$Parameters) obj);
                return Unit.a;
            case 18:
                function1.invoke((UiAlert$Parameters) obj);
                return Unit.a;
            case 19:
                function1.invoke(new udk(((Boolean) obj).booleanValue()));
                return Unit.a;
            case 20:
                function1.invoke((List) obj);
                return Unit.a;
            case 21:
                List list = (List) obj;
                list.getClass();
                function1.invoke(new nsk(list));
                return Unit.a;
            case 22:
                Bitmap bitmap = (Bitmap) obj;
                bitmap.getClass();
                function1.invoke(new uzv(bitmap));
                return Unit.a;
            case 23:
                Bitmap bitmap2 = (Bitmap) obj;
                bitmap2.getClass();
                function1.invoke(new xzv(bitmap2));
                return Unit.a;
            case 24:
                Bitmap bitmap3 = (Bitmap) obj;
                bitmap3.getClass();
                function1.invoke(bitmap3);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return MonitoringEvent.install$lambda$0(function1, obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return io.ktor.client.plugins.api.MonitoringEvent.install$lambda$0(function1, obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((r8i) obj).getClass();
                function1.invoke(fwl.b);
                return new ql((byte) 3);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((r8i) obj).getClass();
                function1.invoke(kp2.b);
                return new ql((byte) 4);
            default:
                n03 n03Var = (n03) obj;
                n03Var.getClass();
                function1.invoke(new v010(n03Var));
                return Unit.a;
        }
    }
}
