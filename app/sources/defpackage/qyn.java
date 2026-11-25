package defpackage;

import android.hardware.SensorManager;
import android.os.PowerManager;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.parkdownloadeducation.ParkDownloadEducationActivity;
import com.qazaqtour.qazaqtour.ui.parks.ParkDetailsActivity;
import com.qazaqtour.qazaqtour.ui.settings.privacy.settings.PrivacySettingsFragment;
import com.qazaqtour.onboarding.ui.education.PlusEducationHubActivity;
import com.qazaqtour.onboarding.ui.welcome.PlusWelcomeFragment;
import com.qazaqtour.parks.download.ui.education.navigation.ParkDownloadEducationFragment;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.http.content.PreCompressedResponse;
import io.ktor.server.plugins.OriginConnectionPointKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qyn implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qyn(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Map mapL;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                zdk zdkVar = (zdk) obj;
                return new ycn(((eaj) zdkVar.c).a((io6) zdkVar.d, "ObserveNearbySuggestionsByCanonicalIdUseCase"), (byte) 3);
            case 1:
                xme xmeVar = (xme) obj;
                return new m53((SensorManager) xmeVar.b, (ofy) xmeVar.c);
            case 2:
                kbt kbtVar = (kbt) obj;
                if (kbtVar != null && (mapL = sjk.l(kbtVar.g)) != null) {
                    return mapL;
                }
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                return aaaVar;
            case 3:
                return new x1b(((a5o) obj).a).a();
            case 4:
                return OriginConnectionPointKt._get_mutableOriginConnectionPoint_$lambda$0((ApplicationCall) obj);
            case 5:
                m4w m4wVar = ((v72) obj).l;
                Unit unit = Unit.a;
                m4wVar.a(unit);
                return unit;
            case 6:
                ParkDetailsActivity parkDetailsActivity = (ParkDetailsActivity) obj;
                int i = ParkDetailsActivity.A;
                y supportFragmentManager = parkDetailsActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                return new q06(parkDetailsActivity, supportFragmentManager);
            case 7:
                return new r8p(((p7p) obj).b);
            case 8:
                wvh wvhVar = ((ParkDownloadEducationActivity) obj).r;
                if (wvhVar != null) {
                    return (baw) wvhVar.get();
                }
                Intrinsics.l("lazyShowUpsell");
                throw null;
            case 9:
                ((ParkDownloadEducationFragment) obj).requireActivity().onBackPressed();
                return Unit.a;
            case 10:
                ((e4p) obj).u1();
                return Unit.a;
            case 11:
                spu spuVar = ((bqp) obj).d;
                spuVar.getClass();
                Long l = (Long) spuVar.b.h("parkId");
                if (l != null) {
                    return l;
                }
                k530.f("Missing parkId");
                return null;
            case 12:
                jqp jqpVar = (jqp) obj;
                return jqpVar.b.a(jqpVar.c);
            case 13:
                ((SnapshotStateList) obj).clear();
                return Unit.a;
            case 14:
                return ((isp) obj).g();
            case 15:
                out outVar = (out) ((mut) ((ktp) obj).a.getValue());
                if (((zs5) outVar.b).y == mo1.REACT_NATIVE && outVar.e.isDone()) {
                    return (String) outVar.e.get();
                }
                return null;
            case 16:
                return zx10.a(((j8a) ((rua) ((qua) obj)).a()).n(), null, null, null, null, 15);
            case 17:
                ((s80) obj).invoke(b7q.a);
                return Unit.a;
            case 18:
                ybq ybqVar = (ybq) obj;
                ybqVar.h.b(vzd.F(ybqVar.f), kf0.ServerError, gf0.Retry);
                ybqVar.g.a.b.a.g(Boolean.TRUE);
                return Unit.a;
            case 19:
                ybq ybqVar2 = (ybq) obj;
                ybqVar2.h.b(vzd.F(ybqVar2.f), kf0.NoContent, gf0.ExploreTrails);
                z13 z13Var = ybqVar2.g.a.a.a;
                z13 z13Var2 = z13Var != null ? z13Var : null;
                if (z13Var2 != null) {
                    z13Var2.w();
                }
                return Unit.a;
            case 20:
                ybq ybqVar3 = (ybq) obj;
                ybqVar3.h.b(vzd.F(ybqVar3.f), kf0.NoService, gf0.Retry);
                ybqVar3.g.a.b.a.g(Boolean.TRUE);
                return Unit.a;
            case 21:
                ((ncq) obj).u.k(ecq.a);
                return Unit.a;
            case 22:
                Iterator it = ((mgq) obj).h.iterator();
                while (it.hasNext()) {
                    zrr zrrVar = ((xrr) it.next()).a;
                    ofy ofyVar = zrrVar.e.a;
                    tfj.b(ofyVar.a(), "PurchasesManagerImpl", "onStoreDisconnected", null, 12);
                    tfj.b(ofyVar.a(), "PurchasesManagerImpl", "purchase_store_disconnected", luv.b(pfj.a), 4);
                    zrrVar.b();
                }
                return Unit.a;
            case 23:
                ((jsn) obj).invoke();
                return Unit.a;
            case 24:
                el20 el20Var = ((PlusEducationHubActivity) obj).d;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((PlusWelcomeFragment) obj).getViewModelFactory();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                xuq xuqVar = (xuq) obj;
                gmv gmvVarV = ut3.V("kotlinx.serialization.Polymorphic", uuq.u, new emv[0], new egn((Object) xuqVar, (byte) 24));
                ceh cehVar = xuqVar.a;
                cehVar.getClass();
                return new yi6(gmvVarV, cehVar);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return (PowerManager) ((dxq) obj).p.a("power");
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return PreCompressedResponse.headers_delegate$lambda$2((PreCompressedResponse) obj);
            default:
                el20 el20Var2 = ((PrivacySettingsFragment) obj).b;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
        }
    }
}
