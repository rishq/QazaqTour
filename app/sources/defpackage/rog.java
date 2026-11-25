package defpackage;

import android.view.inputmethod.BaseInputConnection;
import androidx.compose.runtime.b;
import com.qazaqtour.qazaqtour.apiclient.MapDownloadDiskWriteInterceptor;
import com.qazaqtour.qazaqtour.ui.ads.InterstitialAdActivity;
import com.qazaqtour.qazaqtour.ui.navigator.listselection.ListSelectionFragment;
import com.qazaqtour.qazaqtour.util.debugdrawer.loglevel.LogLevelPickerFragment;
import com.qazaqtour.infra.db.database.liveshare.LiveShareDatabase_Impl;
import com.qazaqtour.inspiration.content.ui.InspirationalContentActivity;
import com.qazaqtour.navigator.liveshare.ui.LiveShareIntroScreen;
import com.qazaqtour.navigator.liveshare.ui.LiveShareNoConnectionDialog;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rog implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rog(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                int i = InspirationalContentActivity.f;
                ((InspirationalContentActivity) obj).getOnBackPressedDispatcher().c();
                return Unit.a;
            case 1:
                return Boolean.valueOf(((n030) ((vge) obj).c).k() == vok.Metric);
            case 2:
                return (File) ((c8a) obj).invoke();
            case 3:
                return (aih) ((ym6) obj).invoke();
            case 4:
                el20 el20Var = ((InterstitialAdActivity) obj).q;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 5:
                c3h c3hVar = (c3h) obj;
                return new a4y(c3hVar.a, c3hVar.b);
            case 6:
                Object obj2 = ((igh) obj).b;
                klh klhVar = obj2 instanceof klh ? (klh) obj2 : null;
                if (klhVar != null) {
                    return klhVar.findJavaDeclaration();
                }
                return null;
            case 7:
                os1 os1Var = (os1) obj;
                vie vieVarI = os1Var.i();
                return vieVarI == null ? os1Var.h() : vieVarI;
            case 8:
                Boolean bool = (Boolean) ((nqw) ((xtx) obj).a).getValue();
                bool.getClass();
                return bool;
            case 9:
                czh czhVar = ((fzh) obj).j;
                if (czhVar != null) {
                    hzg.y(czhVar);
                }
                return Unit.a;
            case 10:
                return b.d(Boolean.valueOf(((jk8) obj).a()), vlf.t);
            case 11:
                return new BaseInputConnection(((z5i) obj).a, false);
            case 12:
                return new jb6(((n7i) obj).c.l);
            case 13:
                return (o0v) ((nqw) ((fbi) obj).f).getValue();
            case 14:
                xsq xsqVar = (xsq) obj;
                Float f = (Float) xsqVar.b.getValue();
                return f == null ? (Float) xsqVar.a.getValue() : f;
            case 15:
                ((tki) obj).D6(vki.a);
                return Unit.a;
            case 16:
                el20 el20Var2 = ((ListSelectionFragment) obj).b;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 17:
                ((jpi) obj).W();
                return Unit.a;
            case 18:
                ((ee5) obj).a();
                return Unit.a;
            case 19:
                ((qew) obj).b(y9a.b);
                return Unit.a;
            case 20:
                return new pri((LiveShareDatabase_Impl) obj);
            case 21:
                return Long.valueOf(((j4d) ((k3l) obj).d).a("lifeline_notification_approaching_end_minutes_android"));
            case 22:
                ((LiveShareIntroScreen) obj).U();
                return Unit.a;
            case 23:
                ((LiveShareNoConnectionDialog) obj).V(false, false);
                return Unit.a;
            case 24:
                mnc mncVar = ((o4j) obj).e;
                wic wicVar = mncVar.i;
                if0 if0Var = mncVar.o;
                gf0 gf0Var = gf0.ChangeLocation;
                uo1 uo1VarA = mncVar.v.a();
                wd0 analyticsId = uo1VarA != null ? uo1VarA.getAnalyticsId() : null;
                wicVar.getClass();
                if0Var.getClass();
                gf0Var.getClass();
                wicVar.a.b(new a95(gf0Var, if0Var, kf0.NoContent, analyticsId));
                ((b55) mncVar.c.a).f();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                uo1 uo1VarA2 = ((t4j) obj).c.a();
                if (uo1VarA2 != null) {
                    return uo1VarA2.getAnalyticsId();
                }
                return null;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return (qaj) ((wvh) ((vge) obj).c).get();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                el20 el20Var3 = ((LogLevelPickerFragment) obj).r;
                if (el20Var3 != null) {
                    return el20Var3;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new ub2(((ad2) obj).c, Integer.MAX_VALUE, new LinkedHashMap());
            default:
                return MapDownloadDiskWriteInterceptor.FileDownloadResponseBody.bufferedSource_delegate$lambda$0((MapDownloadDiskWriteInterceptor.FileDownloadResponseBody) obj);
        }
    }
}
