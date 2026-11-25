package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Environment;
import android.view.MenuItem;
import androidx.activity.ComponentActivity;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.connections.connectionrequestspage.ConnectionRequestsFragment;
import com.alltrails.alltrails.ui.settings.contacts.sync.ContactSettingsFragment;
import com.alltrails.alltrails.ui.user.CalorieInfoFragment;
import com.alltrails.cmty.collab.lists.ui.collaboratorsdrawer.CollaboratorsDrawerFragment;
import com.alltrails.shared.device.integration.ui.settings.ConnectedDeviceSettingsFragment;
import io.ktor.http.cio.CIOHeaders;
import io.ktor.http.content.CompressedContentKt;
import io.ktor.http.content.OutgoingContent;
import java.io.File;
import java.io.Serializable;
import java.text.DateFormat;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class in3 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ in3(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Continuation continuation = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new aq8("satellite_iam", wl6.d, (g0r) obj);
            case 1:
                return CIOHeaders.names_delegate$lambda$1((CIOHeaders) obj);
            case 2:
                DateFormat dateFormat = CalorieInfoFragment.q;
                Bundle arguments = ((CalorieInfoFragment) obj).getArguments();
                return Boolean.valueOf(arguments != null ? arguments.getBoolean("arg:show_own_chrome") : false);
            case 3:
                File externalFilesDir = ((Context) ((mq50) obj).c).getExternalFilesDir(Environment.DIRECTORY_PICTURES);
                File file = externalFilesDir != null ? new File(externalFilesDir, "observations") : null;
                if (file != null && !file.exists() && !file.mkdirs()) {
                    y.c("CameraUtil", "Cannot create album storage dir", true);
                }
                if (file == null) {
                    y.h("CameraFileManager", "Cannot access camera directory: observations");
                    return null;
                }
                if (file.exists()) {
                    return file;
                }
                y.h("CameraFileManager", "Camera directory does not exist: observations");
                return null;
            case 4:
                return Integer.valueOf(((qh) obj).a.size());
            case 5:
                int i = CollaboratorsDrawerFragment.v;
                el20 el20Var = ((CollaboratorsDrawerFragment) obj).r;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 6:
                Function0 function0 = ((g15) obj).N;
                if (function0 != null) {
                    function0.invoke();
                }
                return Boolean.TRUE;
            case 7:
                a25 a25Var = (a25) obj;
                q15 q15Var = a25Var.e.a;
                qdw qdwVar = a25Var.g;
                long remoteId = q15Var.getAuthor().getRemoteId();
                String strM626getIdDKY8Xjw = q15Var.m626getIdDKY8Xjw();
                strM626getIdDKY8Xjw.getClass();
                la5 la5Var = qdwVar.b;
                la5Var.getClass();
                ln1.f0(a930.G(la5Var), null, null, new b22((Object) la5Var, remoteId, (Serializable) strM626getIdDKY8Xjw, (Continuation) null, (byte) 1), 3);
                return Unit.a;
            case 8:
                m35 m35Var = (m35) obj;
                u35 u35Var = m35Var.b;
                e35 e35Var = m35Var.a;
                sb60 sb60Var = m35Var.c;
                u35Var.getClass();
                sb60Var.getClass();
                return new e45((w25) u35Var.a.get(), e35Var, sb60Var);
            case 9:
                y1x y1xVar = (y1x) ((m45) obj).i;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                return Unit.a;
            case 10:
                h65 h65Var = (h65) obj;
                Object obj2 = h65Var.b.get();
                obj2.getClass();
                Context contextRequireContext = h65Var.a.b.requireContext();
                contextRequireContext.getClass();
                Resources resources = contextRequireContext.getResources();
                resources.getClass();
                return new flc((mnc) obj2, resources, h65Var.e, h65Var.f, h65Var.g);
            case 11:
                return (g2q) ((l85) obj).l.get();
            case 12:
                return ((sd5) obj).a();
            case 13:
                v2y v2yVar = ((td5) obj).a;
                return new j5n((auw) v2yVar.getValue(), (auw) v2yVar.getValue());
            case 14:
                hf5 hf5Var = (hf5) obj;
                return new te(hf5Var.b, hf5Var.a, hf5Var.c);
            case 15:
                int i2 = ComponentActivity.b;
                ((ComponentActivity) obj).reportFullyDrawn();
                return Unit.a;
            case 16:
                return CompressedContentKt.compressed$lambda$1((OutgoingContent.ByteArrayContent) obj);
            case 17:
                return ((ConnectedDeviceSettingsFragment) obj).getViewModelFactory();
            case 18:
                ((nz5) obj).J6(R.string.garmin_settings_error_unable_to_connect);
                return Unit.a;
            case 19:
                c16 c16Var = (c16) obj;
                c16Var.g.invoke(Long.valueOf(c16Var.e.c));
                return Unit.a;
            case 20:
                return ((zk60) obj).a(":memory:");
            case 21:
                el20 el20Var2 = ((ConnectionRequestsFragment) obj).f;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 22:
                qhn qhnVar = ((q26) obj).f;
                f84 f84Var = new f84(new oi5((byte) 23), (byte) 18);
                qhnVar.getClass();
                return new qin(qhnVar, f84Var, (byte) 0);
            case 23:
                ((MenuItem) ((ko40) obj).c).setOnActionExpandListener(null);
                return Unit.a;
            case 24:
                el20 el20Var3 = ((ContactSettingsFragment) obj).b;
                if (el20Var3 != null) {
                    return el20Var3;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                uo1 uo1VarA = ((bf6) obj).d.a();
                if (uo1VarA != null) {
                    return uo1VarA.getAnalyticsId();
                }
                return null;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((x5i) obj).h();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new fly((lbo) obj, 0.0f);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((no6) obj).m = null;
                return Unit.a;
            default:
                i27 i27Var = (i27) obj;
                return ued.c(i27Var.a.a(i27Var.b, "CurrentLocationUseCaseImpl"), new v8(continuation, (Object) i27Var, (byte) 14));
        }
    }
}
