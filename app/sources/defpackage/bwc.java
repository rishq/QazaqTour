package defpackage;

import android.os.HandlerThread;
import androidx.compose.runtime.b;
import com.qazaqtour.qazaqtour.ui.flyover.FlyoverAnimationView;
import com.qazaqtour.qazaqtour.ui.navigator.GetDirectionsToTrailModalDialog;
import com.qazaqtour.qazaqtour.ui.user.reviews.FirstPartyReviewsFragment;
import io.ktor.http.FileContentTypeKt;
import java.lang.annotation.Annotation;
import java.time.LocalTime;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bwc implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ bwc(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return FileContentTypeKt.extensionsByContentType_delegate$lambda$3();
            case 1:
                return Unit.a;
            case 2:
                try {
                    Class.forName("java.nio.file.Files");
                    return new mr5();
                } catch (ClassNotFoundException unused) {
                    return new ga6();
                }
            case 3:
                return new fp9(32.0f);
            case 4:
                return Unit.a;
            case 5:
                dgh[] dghVarArr = FirstPartyReviewsFragment.o;
                ArrayList arrayList = new ArrayList(5);
                for (int i = 0; i < 5; i++) {
                    arrayList.add(new qmt(i));
                }
                return arrayList;
            case 6:
                int i2 = FlyoverAnimationView.l;
                return Unit.a;
            case 7:
                return new mgn("com.qazaqtour.shared.page.ui.domain.foryou.nav.ForYouRootKey", ksd.INSTANCE, new Annotation[0]);
            case 8:
                return Unit.a;
            case 9:
                return Unit.a;
            case 10:
                return Unit.a;
            case 11:
                return Unit.a;
            case 12:
                return Unit.a;
            case 13:
                return Unit.a;
            case 14:
                return Unit.a;
            case 15:
                return Unit.a;
            case 16:
                HandlerThread handlerThread = new HandlerThread("LocationUpdateHandlerThread");
                handlerThread.start();
                return handlerThread;
            case 17:
                return f8j.Companion.serializer();
            case 18:
                return Unit.a;
            case 19:
                return new a52(new a52(new a52(ql9.a, (byte) 0), (byte) 0), (byte) 0);
            case 20:
                return Unit.a;
            case 21:
                return Unit.a;
            case 22:
                return Unit.a;
            case 23:
                return Unit.a;
            case 24:
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new GetDirectionsToTrailModalDialog();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new a52(g2t.a, (byte) 0);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ir7.NetworkDisconnected;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return LocalTime.of(23, 59);
            default:
                return b.d(null, vlf.t);
        }
    }
}
