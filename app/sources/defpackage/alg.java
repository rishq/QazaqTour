package defpackage;

import androidx.compose.runtime.b;
import com.alltrails.infra.ui.compose.map.layer.menu.component.dialog.LayerMenuErrorDialog;
import com.alltrails.infra.ui.compose.map.layer.menu.component.dialog.LayerMenuWifiOnlyDownloadDialog;
import io.ktor.util.debug.IntellijIdeaDebugDetector;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class alg implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ alg(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return new t7a();
            case 1:
                return blg.e();
            case 2:
                return Unit.a;
            case 3:
                return Unit.a;
            case 4:
                return Boolean.valueOf(IntellijIdeaDebugDetector.isDebuggerConnected_delegate$lambda$0());
            case 5:
                return 10;
            case 6:
                return Unit.a;
            case 7:
                return Unit.a;
            case 8:
                return b.d(Boolean.FALSE, vlf.t);
            case 9:
                return kah.b;
            case 10:
                return z9h.b;
            case 11:
                return w9h.b;
            case 12:
                return dah.b;
            case 13:
                return y8h.b;
            case 14:
                return Unit.a;
            case 15:
                return Unit.a;
            case 16:
                return Unit.a;
            case 17:
                return al6.L(u8h.d, new cpg(HttpConstants.CR));
            case 18:
                return Unit.a;
            case 19:
                return new LayerMenuErrorDialog();
            case 20:
                return Unit.a;
            case 21:
                return Unit.a;
            case 22:
                return Unit.a;
            case 23:
                return new LayerMenuWifiOnlyDownloadDialog();
            case 24:
                return new ywh(0, 0);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new a52(gdx.a, (byte) 0);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return kuq.Companion.serializer();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new a52(ha2.a, (byte) 0);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Unit.a;
            default:
                return Unit.a;
        }
    }
}
