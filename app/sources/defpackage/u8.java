package defpackage;

import android.os.Bundle;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.activityMap.ActivityMapActivity;
import com.qazaqtour.qazaqtour.ui.areas.AreaTrailListActivity;
import com.qazaqtour.qazaqtour.ui.list.bottomsheet.SaveToListBottomSheetFragment;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;
import com.qazaqtour.qazaqtour.ui.sharing.BaseShareFragment;
import com.qazaqtour.ar.finder.ui.ArFinderPermissionFragment;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import com.qazaqtour.infra.map.area.download.AreaDownloadWorker;
import com.qazaqtour.infra.wear.datalayer.QazaqTourWearableListenerService;
import io.ktor.server.engine.BaseApplicationRequest;
import io.ktor.server.engine.BaseApplicationResponse;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u8 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u8(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Object[] objArr = 0;
        Continuation continuation = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                spu spuVar = ((b9) obj).d;
                spuVar.getClass();
                Long l = (Long) spuVar.b.h("parkId");
                if (l != null) {
                    return l;
                }
                k530.f("Missing parkId");
                return null;
            case 1:
                re reVar = (re) obj;
                return new te(reVar.a, reVar.b, reVar.c);
            case 2:
                al5 al5Var = new al5();
                ut3.l0(al5Var, ((of) obj).k);
                return al5Var;
            case 3:
                return Integer.valueOf(((ah) obj).a.b.size());
            case 4:
                int i = ActivityMapActivity.w;
                ((ActivityMapActivity) obj).finish();
                return Unit.a;
            case 5:
                return Boolean.valueOf(((c55) obj).e.a());
            case 6:
                Boolean bool = (Boolean) gn1.U(h.b, new rl((sl) obj, continuation, objArr == true ? 1 : 0));
                bool.getClass();
                return bool;
            case 7:
                ((jw8) obj).a();
                return Unit.a;
            case 8:
                SaveToListItem saveToListItem = (SaveToListItem) obj;
                saveToListItem.getClass();
                SaveToListBottomSheetFragment saveToListBottomSheetFragment = new SaveToListBottomSheetFragment();
                Bundle bundle = new Bundle();
                bundle.putParcelable("ListItemInfo", saveToListItem);
                saveToListBottomSheetFragment.setArguments(bundle);
                return saveToListBottomSheetFragment;
            case 9:
                spu spuVar2 = ((ty) obj).d;
                spuVar2.getClass();
                Long l2 = (Long) spuVar2.b.h("parkId");
                if (l2 != null) {
                    return l2;
                }
                k530.f("Missing parkId");
                return null;
            case 10:
                ss4 ss4Var = QazaqTourSettingsFragment.J1;
                ((j00) obj).invoke();
                return Unit.a;
            case 11:
                ((hvp) obj).e("Finished clearing QazaqTour tile layer cache");
                return Unit.a;
            case 12:
                QazaqTourWearableListenerService qazaqtourWearableListenerService = (QazaqTourWearableListenerService) obj;
                int i2 = QazaqTourWearableListenerService.r;
                return new te40(qazaqtourWearableListenerService, null, j740.m, tx20.b, j1f.c);
            case 13:
                hzg.y((r81) obj);
                return Unit.a;
            case 14:
                return ((ejy) obj).C();
            case 15:
                return Float.valueOf((float) ((mko) obj).b);
            case 16:
                xq1 xq1Var = (xq1) obj;
                xq1Var.c.n();
                xq1Var.g.invoke();
                return Unit.a;
            case 17:
                return ((ArFinderPermissionFragment) obj).getViewModelFactory();
            case 18:
                return Integer.valueOf(((uy1) obj).a.b.size());
            case 19:
                return Boolean.valueOf(((cz1) obj).c.k() == vok.Metric);
            case 20:
                return (i12) gn1.U(h.b, new gw((AreaDownloadWorker) obj, continuation, (byte) 6));
            case 21:
                AreaTrailListActivity areaTrailListActivity = (AreaTrailListActivity) obj;
                int i3 = AreaTrailListActivity.A;
                y supportFragmentManager = areaTrailListActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                return new q06(areaTrailListActivity, supportFragmentManager);
            case 22:
                return (w32) obj;
            case 23:
                return (rcg) ((nqw) ((n72) obj).s).getValue();
            case 24:
                ijc ijcVar = ((d03) obj).c;
                rmj rmjVar = (rmj) ijcVar.b;
                if (rmjVar instanceof qmj) {
                    return ((sz2) ijcVar.c).a(((qmj) rmjVar).a);
                }
                rz2.a.getClass();
                return qz2.b;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return BaseApplicationRequest.headers_delegate$lambda$0((BaseApplicationRequest) obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return BaseApplicationResponse.cookies_delegate$lambda$0((BaseApplicationResponse) obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return (a7g) ((wvh) ((i60) obj).b).get();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                BaseShareFragment baseShareFragment = (BaseShareFragment) obj;
                hvp hvpVar = baseShareFragment.j;
                hvpVar.getClass();
                hvpVar.e("Auto shutdown timer fired");
                vnh vnhVar = baseShareFragment.n;
                if (vnhVar != null) {
                    jj9.dispose(vnhVar);
                }
                ArrayList arrayList = baseShareFragment.m;
                if (arrayList == null || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((r63) it.next()).getHardFailure()) {
                            baseShareFragment.j0(r63.Timeout);
                        }
                    }
                    if (baseShareFragment.k0()) {
                        baseShareFragment.b0(true);
                        baseShareFragment.getActivity().invalidateOptionsMenu();
                    }
                } else if (baseShareFragment.k0()) {
                    baseShareFragment.b0(true);
                    baseShareFragment.getActivity().invalidateOptionsMenu();
                }
                return Unit.a;
            default:
                return (vf1) obj;
        }
    }
}
