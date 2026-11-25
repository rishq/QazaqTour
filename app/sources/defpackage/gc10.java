package defpackage;

import androidx.appcompat.widget.SearchView;
import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.alltrails.ui.photo.UserPhotoFragment;
import com.alltrails.alltrails.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import com.alltrails.alltrails.ui.waypoints.bottomsheet.WaypointListBottomSheetFragment;
import com.alltrails.feature.sunset.UpgradeRequiredActivity;
import com.alltrails.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration;
import com.mapbox.bindgen.Value;
import com.mapbox.common.TileDataDomain;
import com.mapbox.common.TileStore;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gc10 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gc10(UserContentListActivity userContentListActivity, dv4 dv4Var) {
        this.b = (byte) 3;
        this.c = dv4Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ffc efcVar;
        byte b = this.b;
        int i = 0;
        Object obj = this.c;
        switch (b) {
            case 0:
                hc10 hc10Var = (hc10) obj;
                hc10Var.i.b(hc10Var.e, kf0.ServerError, gf0.Retry);
                hc10Var.f.invoke();
                return Unit.a;
            case 1:
                kvf kvfVar = ((UpgradeRequiredActivity) obj).c;
                if (kvfVar == null) {
                    Intrinsics.l("launchPlatformStore");
                    throw null;
                }
                nn3.Companion.getClass();
                kvfVar.u(new erh(mn3.a().getBundleId()));
                return Unit.a;
            case 2:
                mnx mnxVar = mnx.INSTANCE;
                switch (lp10.a[((ccc) obj).ordinal()]) {
                    case 1:
                        efcVar = new efc(mnxVar, true, new j2t(i2t.Retention30, f2t.DisablingAutoRenew));
                        break;
                    case 2:
                        efcVar = new efc(mnxVar, false, new j2t(i2t.Retention30, f2t.DisablingAutoRenew));
                        break;
                    case 3:
                        efcVar = new gec(mnxVar, "Jan 1, 2027", true);
                        break;
                    case 4:
                        efcVar = new afc(mnxVar, "Jan 1, 2027", "debug.product.id");
                        break;
                    case 5:
                        efcVar = new kec(new g7b(iaj.i0(z20.a, null, new kkx(false), 2), z20.b, new j2t(i2t.Retention30, f2t.Explore)));
                        break;
                    case 6:
                        efcVar = new wec(mnxVar, 48L);
                        break;
                    case 7:
                        efcVar = new sec(mnxVar);
                        break;
                    case 8:
                        efcVar = new oec(mnxVar);
                        break;
                    default:
                        k530.a();
                        return null;
                }
                return new xo10(efcVar);
            case 3:
                dv4 dv4Var = (dv4) obj;
                int i2 = UserContentListActivity.Q;
                us5 us5Var = PrivacyPreferenceChooserBottomSheetFragment.w;
                PrivacyPreferenceType.List list = new PrivacyPreferenceType.List(dv4Var.b);
                a aVar = dv4Var.c;
                long j = dv4Var.a;
                PrivacyPreferenceChooserConfiguration.List list2 = new PrivacyPreferenceChooserConfiguration.List(list, aVar, Long.valueOf(j), t7r.Save, dv4Var.d);
                us5Var.getClass();
                return us5.i(list2);
            case 4:
                return pw5.q(ContentListFragment.i1, (kzi) obj, null, 6);
            case 5:
                ((UserPhotoFragment) obj).y.b(new iyv(null, 3));
                return Unit.a;
            case 6:
                u420 u420Var = (u420) obj;
                cot cotVar = u420Var.e.a;
                u420Var.i.g3(cotVar.a, cotVar.c, cr0.ThirdPartyProfile);
                return Unit.a;
            case 7:
                return Integer.valueOf(((w820) obj).c.b().b.size());
            case 8:
                ((v820) obj).D6();
                return Unit.a;
            case 9:
                rb20 rb20Var = (rb20) obj;
                TileStore tileStoreCreate = TileStore.create();
                tileStoreCreate.getClass();
                tileStoreCreate.setOption("tile-region-max-tile-count", TileDataDomain.MAPS, Value.valueOf(30000L));
                tfj.b(rb20Var.d.a(), "V11OfflineManagerBehavior", "setting tile store concurrency overrides #downloads", null, 12);
                tileStoreCreate.setOption("tile-load-concurrency", new Value(4L));
                tileStoreCreate.setOption("group-tile-load-concurrency", new Value(4L));
                if (!rb20Var.f) {
                    tileStoreCreate.addObserver(rb20Var.e);
                }
                return tileStoreCreate;
            case 10:
                int i3 = vg20.a[((x2t) obj).ordinal()];
                if (i3 == 1) {
                    i = 2;
                } else if (i3 != 2) {
                    k530.a();
                    return null;
                }
                return Integer.valueOf(i);
            case 11:
                ((SearchView) obj).setOnQueryTextListener(null);
                return Unit.a;
            default:
                el20 el20Var = ((WaypointListBottomSheetFragment) obj).r;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
        }
    }

    public /* synthetic */ gc10(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
