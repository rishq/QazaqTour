package defpackage;

import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import com.qazaqtour.qazaqtour.ui.user.profile.photo.UserProfilePhotoFragment;
import io.ktor.websocket.Frame;
import io.ktor.websocket.WebSocketDeflateExtension;
import io.ktor.websocket.WebSocketExtensionHeader;
import io.ktor.websocket.WebSocketExtensionsConfig;
import java.io.File;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pu10 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ pu10(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Boolean bool = (Boolean) obj;
                kmu kmuVar = UserDetailsFragment.z;
                bool.getClass();
                return bool;
            case 1:
                kx10 kx10Var = (kx10) obj;
                kx10Var.getClass();
                return kx10Var.q;
            case 2:
                ws10 ws10Var = (ws10) obj;
                ws10Var.getClass();
                return Long.valueOf(ws10Var.p());
            case 3:
                ws10 ws10Var2 = (ws10) obj;
                ws10Var2.getClass();
                return Long.valueOf(ws10Var2.p());
            case 4:
                ((bi9) obj).getClass();
                return new hvd();
            case 5:
                i2j i2jVar = (i2j) obj;
                u4u u4uVar = UserProfilePhotoFragment.k;
                i2jVar.getClass();
                return i2jVar.d;
            case 6:
                zi8 zi8Var = (zi8) obj;
                zi8Var.c(jg3.c(zi8Var, "user"), new dj8("userId"), new cj8("recording"), new dj8("recordingId"));
                zi8Var.c(new cj8("user"), new ej8("userSlug"), new cj8("recording"), new dj8("recordingId"));
                return Unit.a;
            case 7:
                bih bihVar = (bih) obj;
                bihVar.getClass();
                bihVar.U0("embrace.user_session", null);
                return Unit.a;
            case 8:
                zi8 zi8Var2 = (zi8) obj;
                zi8Var2.c(jg3.c(zi8Var2, "screen"), new cj8("profile"), new cj8("stats"));
                zi8Var2.c(new cj8("screen"), new cj8("profile"), new cj8("stats"), new cj8("achievement"), new ej8("achievement"));
                zi8Var2.c(new cj8("screen"), new cj8("stats"));
                return Unit.a;
            case 9:
                ((m0i) obj).getClass();
                return Unit.a;
            case 10:
                return Unit.a;
            case 11:
                return new tra();
            case 12:
                z8h z8hVar = (z8h) obj;
                z8hVar.getClass();
                z8hVar.c = true;
                z8hVar.b = false;
                z8hVar.a = true;
                z8hVar.k = true;
                return Unit.a;
            case 13:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return entry.getKey() + "=" + entry.getValue();
            case 14:
                return WebSocketDeflateExtension.Config.manualConfig$lambda$0((List) obj);
            case 15:
                return Boolean.valueOf(WebSocketDeflateExtension.Config.compressCondition$lambda$1((Frame) obj));
            case 16:
                return WebSocketExtensionHeader.parseParameters$lambda$0((String) obj);
            case 17:
                return WebSocketExtensionsConfig.install$lambda$0(obj);
            case 18:
                return ((p530) obj).l;
            case 19:
                return ((p530) obj).g;
            case 20:
                return ((p530) obj).f;
            case 21:
                return ((p530) obj).c;
            case 22:
                return ((p530) obj).e;
            case 23:
                x530 x530Var = (x530) obj;
                x530Var.getClass();
                return x530Var;
            case 24:
                File file = (File) obj;
                file.getClass();
                return new k1b(file);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj).getClass();
                return Boolean.FALSE;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                mfy mfyVar = (mfy) obj;
                mfyVar.getClass();
                mfyVar.f();
                mfyVar.e();
                return mfyVar;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                mfy mfyVar2 = (mfy) obj;
                mfyVar2.getClass();
                mfyVar2.f();
                mfyVar2.e();
                return mfyVar2;
            default:
                ((Throwable) obj).getClass();
                ZonedDateTime zonedDateTimeAtZone = Instant.now().atZone(ZoneId.systemDefault());
                zonedDateTimeAtZone.getClass();
                return zonedDateTimeAtZone;
        }
    }
}
