package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.ui.map.MapDownloadIndicatorView;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsConfirmationDialogFragment;
import com.alltrails.alltrails.ui.sharing.MapShareFragment;
import com.alltrails.alltrails.ui.trail.MapAlreadyDownloadedDialog;
import io.ktor.utils.io.LookAheadSuspendSession;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r3j implements Function1 {
    public final /* synthetic */ byte b;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                q2q q2qVar = (q2q) obj;
                bx9 bx9Var = AndroidCompositionLocals_androidKt.b;
                q2qVar.getClass();
                Context baseContext = (Context) hzg.N(q2qVar, bx9Var);
                while (baseContext instanceof ContextWrapper) {
                    if (baseContext instanceof Activity) {
                        return (Activity) baseContext;
                    }
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                }
                baseContext = null;
                return (Activity) baseContext;
            case 1:
                ayx ayxVar = (ayx) obj;
                ayxVar.getClass();
                ayxVar.l("location highlight image");
                ayxVar.i(true);
                ayxVar.k();
                return ayxVar;
            case 2:
                List list = (List) obj;
                list.getClass();
                return Boolean.valueOf(list.size() > 0);
            case 3:
                z8h z8hVar = (z8h) obj;
                z8hVar.getClass();
                z8hVar.e = true;
                z8hVar.a = true;
                return Unit.a;
            case 4:
                ((miv) obj).getClass();
                return Unit.a;
            case 5:
                ((miv) obj).getClass();
                return Unit.a;
            case 6:
                ((gej) obj).getClass();
                return Unit.a;
            case 7:
                aqa aqaVar = (aqa) obj;
                aqaVar.getClass();
                Integer num = aqaVar.r;
                if (num != null) {
                    return num;
                }
                return 0;
            case 8:
                aqa aqaVar2 = (aqa) obj;
                aqaVar2.getClass();
                return Long.valueOf(aqaVar2.d);
            case 9:
                aqa aqaVar3 = (aqa) obj;
                aqaVar3.getClass();
                return Long.valueOf(aqaVar3.c);
            case 10:
                return LookAheadSuspendSession.request$lambda$0((ssw) obj);
            case 11:
                ((Long) obj).getClass();
                return Unit.a;
            case 12:
                ((MapAlreadyDownloadedDialog) obj).getClass();
                return Unit.a;
            case 13:
                ((List) obj).getClass();
                return Unit.a;
            case 14:
                ((ztq) obj).getClass();
                return Unit.a;
            case 15:
                ((Set) obj).getClass();
                return Unit.a;
            case 16:
                int i = MapDownloadIndicatorView.n;
                return Unit.a;
            case 17:
                int i2 = MapDownloadIndicatorView.n;
                return Unit.a;
            case 18:
                int i3 = MapDownloadIndicatorView.n;
                return Unit.a;
            case 19:
                kyj kyjVar = (kyj) obj;
                kyjVar.getClass();
                return Boolean.valueOf(Intrinsics.f(kyjVar, hyj.d) || Intrinsics.f(kyjVar, eyj.d));
            case 20:
                kyj kyjVar2 = (kyj) obj;
                kyjVar2.getClass();
                return Boolean.valueOf(Intrinsics.f(kyjVar2, jyj.d));
            case 21:
                kyj kyjVar3 = (kyj) obj;
                kyjVar3.getClass();
                return Boolean.valueOf((kyjVar3 instanceof iyj) || Intrinsics.f(kyjVar3, fyj.d));
            case 22:
                kyj kyjVar4 = (kyj) obj;
                kyjVar4.getClass();
                return Boolean.valueOf(Intrinsics.f(kyjVar4, gyj.d));
            case 23:
                ((MapOptionsConfirmationDialogFragment.Parameters) obj).getClass();
                return Unit.a;
            case 24:
                ((MapOptionsConfirmationDialogFragment.Parameters) obj).getClass();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                MapOptionsConfirmationDialogFragment.Parameters parameters = (MapOptionsConfirmationDialogFragment.Parameters) obj;
                parameters.getClass();
                MapOptionsConfirmationDialogFragment mapOptionsConfirmationDialogFragment = new MapOptionsConfirmationDialogFragment();
                Bundle bundle = new Bundle();
                bundle.putParcelable("MapOptionsConfirmationDialogFragment:parameters", parameters);
                mapOptionsConfirmationDialogFragment.setArguments(bundle);
                return mapOptionsConfirmationDialogFragment;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                Map.Entry entry = (Map.Entry) obj;
                return ((String) entry.getKey()) + "=" + ((Number) entry.getValue()).doubleValue();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                int i4 = MapShareFragment.E;
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                b40 b40Var = (b40) obj;
                b40Var.getClass();
                return Long.valueOf(b40Var.getRemoteId());
            default:
                ((gjz) obj).getClass();
                return Unit.a;
        }
    }

    public /* synthetic */ r3j(byte b) {
        this.b = b;
    }
}
