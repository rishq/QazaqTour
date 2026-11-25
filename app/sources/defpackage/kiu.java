package defpackage;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.feed.singlepost.SingleCommunityFeedPostFragment;
import com.alltrails.alltrails.ui.navigator.overflowmenu.settings.SettingsFragment;
import com.alltrails.alltrails.ui.navigator.overflowmenu.settings.units.UnitsFragment;
import com.alltrails.alltrails.ui.sharing.BaseShareFragment;
import com.alltrails.alltrails.ui.sharing.ShareActivity;
import com.alltrails.alltrails.ui.user.CalorieInfoFragment;
import com.alltrails.alltrails.ui.user.reviews.selfreviews.SelfReviewsFragment;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.saved.parks.ui.sort.SavedParksSortFragment;
import com.alltrails.shared.premium.upsell.ui.embedded.SettingsButtonUpsell$Type;
import java.text.DateFormat;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kiu implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kiu(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        nnu nnuVarB6;
        Object value2;
        tsu tsuVar;
        Object value3;
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        byte b = this.b;
        boolean z = false;
        Object[] objArr = 0;
        byte b2 = 2;
        byte b3 = 1;
        Continuation continuation = null;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.e(mivVar, new dz4(((hiu) obj2).b.b.size() + 1, 1));
                return Unit.a;
            case 1:
                ((eju) obj2).c(obj);
                return Unit.a;
            case 2:
                ((ActivityResult) obj).getClass();
                ((usf) obj2).C6();
                return Unit.a;
            case 3:
                SavedParksSortFragment savedParksSortFragment = (SavedParksSortFragment) obj2;
                ymu ymuVar = (ymu) obj;
                ymuVar.getClass();
                mnu mnuVar = (mnu) savedParksSortFragment.t.getValue();
                b6x b6xVar = mnuVar.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((nnu) b6xVar.U4()).getClass();
                    onu onuVar = mnuVar.g;
                    nnuVarB6 = mnuVar.U4();
                    onuVar.getClass();
                    nnuVarB6.getClass();
                } while (!e6xVar.k(value, nnu.c(nnuVarB6, umu.a(nnuVarB6.b, null, false, ymuVar, false, 47), null, null, null, 30)));
                savedParksSortFragment.T();
                return Unit.a;
            case 4:
                osu osuVar = (osu) obj2;
                r8i r8iVar = (r8i) obj;
                r8iVar.getClass();
                if (!osuVar.s) {
                    y1x y1xVar = osuVar.x;
                    if (y1xVar != null) {
                        y1xVar.a(null);
                    }
                    osuVar.x = ln1.f0(a930.G(osuVar), null, null, new nsu(objArr == true ? 1 : 0, osuVar, continuation), 3);
                }
                osuVar.w = uq50.O(new ced(osuVar.v, new jsu(b3, osuVar, continuation), b2), a930.G(osuVar));
                return new psd(r8iVar, osuVar, b2);
            case 5:
                pqu pquVar = (pqu) obj2;
                mru mruVar = (mru) obj;
                mruVar.getClass();
                int i = fsu.a[mruVar.ordinal()];
                byte b4 = 29;
                if (i == 1) {
                    dl20 dl20Var = ((osu) pquVar).d;
                    dl20Var.getClass();
                    qxa qxaVar = dl20Var.c;
                    rru rruVar = rru.a;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(rruVar);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, rruVar, continuation, b4), 3);
                } else if (i == 2) {
                    dl20 dl20Var2 = ((osu) pquVar).d;
                    dl20Var2.getClass();
                    qxa qxaVar2 = dl20Var2.c;
                    vru vruVar = vru.a;
                    if (qxaVar2 != null) {
                        ((p8b) qxaVar2).b(vruVar);
                    }
                    ln1.f0(a930.G(dl20Var2), null, null, new qs00(dl20Var2, vruVar, continuation, b4), 3);
                } else {
                    if (i != 3) {
                        k530.a();
                        return null;
                    }
                    osu osuVar2 = (osu) pquVar;
                    b6x b6xVar2 = osuVar2.c;
                    b6xVar2.getClass();
                    e6x e6xVar2 = b6xVar2.c;
                    do {
                        value2 = e6xVar2.getValue();
                        tsuVar = (tsu) b6xVar2.U4();
                        tsuVar.getClass();
                        osuVar2.h.getClass();
                    } while (!e6xVar2.k(value2, tsu.c(tsuVar, null, null, null, null, false, xqu.a, 31)));
                }
                return Unit.a;
            case 6:
                ((gj9) obj).getClass();
                return new ik((ssa) obj2, (byte) 23);
            case 7:
                ((gj9) obj).getClass();
                return new ik((uz4) obj2, (byte) 22);
            case 8:
                ((sqw) obj2).remove(obj);
                return Unit.a;
            case 9:
                uzu uzuVar = (uzu) obj2;
                return new z1o(uzuVar.c(uzuVar.k, ((z1o) obj).a, uzuVar.j));
            case 10:
                return ((q9x) ((r9x) obj2).b.get(((Integer) obj).intValue())).a;
            case 11:
                float fFloatValue = ((Float) obj).floatValue();
                fqw fqwVar = ((fr9) obj2).a;
                fqwVar.h(fqwVar.g() + fFloatValue);
                return Unit.a;
            case 12:
                ((rp9) obj2).a.invoke();
                return Unit.a;
            case 13:
                dvh dvhVar = (dvh) obj;
                dvhVar.getClass();
                dvhVar.a();
                yr9.K(dvhVar, (rci) obj2, 0L, 0L, 0.0f, null, 62);
                return Unit.a;
            case 14:
                ssq ssqVar = (ssq) obj;
                if (((ubl) obj2).g(ssqVar.c)) {
                    ssqVar.a();
                }
                return Unit.a;
            case 15:
                SelfReviewsFragment selfReviewsFragment = (SelfReviewsFragment) obj2;
                oyr oyrVar = (oyr) obj;
                oyrVar.getClass();
                long j = selfReviewsFragment.l;
                l8i viewLifecycleOwner = selfReviewsFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                return new pyr(j, viewLifecycleOwner, oyrVar);
            case 16:
                vjv vjvVar = (vjv) obj2;
                ActivityResult activityResult = (ActivityResult) obj;
                activityResult.getClass();
                int i2 = activityResult.b;
                Intent intent = activityResult.c;
                if (i2 == -1) {
                    String str = (intent == null || (stringExtra3 = intent.getStringExtra("extra:oauth2Code")) == null) ? null : stringExtra3;
                    String str2 = (intent == null || (stringExtra2 = intent.getStringExtra("extra:oauth2State")) == null) ? null : stringExtra2;
                    String str3 = (intent == null || (stringExtra = intent.getStringExtra("extra:callerState")) == null) ? null : stringExtra;
                    e6x e6xVar3 = vjvVar.l;
                    do {
                        value3 = e6xVar3.getValue();
                        ((wjv) value3).getClass();
                    } while (!e6xVar3.k(value3, new wjv(kjv.b)));
                    ln1.f0(a930.G(vjvVar), null, null, new djq((Object) vjvVar, (Object) str, (Object) str2, (Object) str3, (Continuation) null, (byte) 16), 3);
                } else if (i2 == 0) {
                    tfj.b(vjvVar.e, "SendToCorosViewModel", "Coros auth cancelled", null, 12);
                    vjvVar.B6();
                }
                return Unit.a;
            case 17:
                IntRange intRange = (IntRange) obj2;
                oo00 oo00Var = (oo00) obj;
                oo00Var.getClass();
                for (int i3 : oo00Var.a) {
                    if (intRange.n(i3)) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
                return Boolean.valueOf(z);
            case 18:
                egh eghVar = (egh) obj2;
                ((List) obj).getClass();
                return eghVar;
            case 19:
                jhv jhvVar = (jhv) obj2;
                wuv wuvVar = (wuv) obj;
                wuvVar.getClass();
                if (jhvVar.i instanceof SettingsButtonUpsell$Type) {
                    if (!wuvVar.equals(wuv.a)) {
                        k530.a();
                        return null;
                    }
                    jhvVar.F6(UpsellTrigger.Generic.SettingsUpgradeCta);
                }
                return Unit.a;
            case 20:
                bvv bvvVar = (bvv) obj2;
                y20 y20Var = (y20) obj;
                y20Var.getClass();
                if (!(y20Var instanceof x20)) {
                    return new bpy(R.string.unlock_more_with_plus);
                }
                g1e g1eVar = bvvVar.c;
                x20 x20Var = (x20) y20Var;
                n20 n20Var = x20Var.c;
                g1eVar.getClass();
                tfj.i(g1eVar.a, "FreeTrialCopyEngine.GetSettingsButtonText", "Getting settings text for " + x20Var, null, 12);
                if (coi.v(1, n20Var.a)) {
                    return new bpy(R.string.try_plus_free);
                }
                return coi.v(2, n20Var.a) ? new bpy(R.string.try_plus_free14) : new bpy(R.string.try_plus_free);
            case 21:
                SettingsFragment settingsFragment = (SettingsFragment) obj2;
                switch (((l4o) obj).a) {
                    case 0:
                        y supportFragmentManager = settingsFragment.requireActivity().getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        a aVar = new a(supportFragmentManager);
                        DateFormat dateFormat = CalorieInfoFragment.q;
                        CalorieInfoFragment calorieInfoFragment = new CalorieInfoFragment();
                        calorieInfoFragment.setArguments(ut3.X(new Pair("arg:show_own_chrome", Boolean.TRUE)));
                        aVar.n(R.id.content_root, calorieInfoFragment, "CalorieInfoFragment");
                        aVar.d("CalorieInfoFragment");
                        aVar.g();
                        break;
                    default:
                        y supportFragmentManager2 = settingsFragment.requireActivity().getSupportFragmentManager();
                        supportFragmentManager2.getClass();
                        a aVar2 = new a(supportFragmentManager2);
                        aVar2.n(R.id.content_root, new UnitsFragment(), "UnitsFragment");
                        aVar2.d("UnitsFragment");
                        aVar2.g();
                        break;
                }
                return Unit.a;
            case 22:
                ShareActivity shareActivity = (ShareActivity) obj2;
                int i4 = ShareActivity.I;
                ((c4o) obj).getClass();
                if (!shareActivity.isFinishing() && !shareActivity.getSupportFragmentManager().Z(-1, 0)) {
                    hz0 hz0Var = shareActivity.y;
                    if (hz0Var == null) {
                        Intrinsics.l("analyticsLogger");
                        throw null;
                    }
                    hz0Var.b(new uln((byte) 28));
                    BaseShareFragment baseShareFragment = shareActivity.v;
                    if (baseShareFragment != null && baseShareFragment.k0()) {
                        baseShareFragment.m0(r63.UserClosed.getAnalyticsName());
                    }
                    shareActivity.finish();
                }
                return Unit.a;
            case 23:
                usu usuVar = SingleCommunityFeedPostFragment.D;
                ((xkg) obj).getClass();
                q activity = ((SingleCommunityFeedPostFragment) obj2).getActivity();
                if (activity != null) {
                    activity.finish();
                }
                return Unit.a;
            case 24:
                jew jewVar = (jew) obj2;
                RecyclerView recyclerView = jewVar.b.w;
                recyclerView.post(new a6e(recyclerView, jewVar, (byte) 11));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                lew lewVar = (lew) obj2;
                Throwable th = (Throwable) obj;
                th.getClass();
                if (th instanceof bmc) {
                    return (u7f) lewVar.j.getValue();
                }
                if (th instanceof amc) {
                    return (u7f) lewVar.k.getValue();
                }
                if (th instanceof ync) {
                    return lewVar.b.a(new ppc(((ync) th).b), 0, null, s2l.p, evg.p);
                }
                return (u7f) lewVar.h.getValue();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                mgw mgwVar = (mgw) obj2;
                yiv yivVar = mgwVar.g;
                yivVar.getClass();
                if (!Intrinsics.f(mgwVar.g, yivVar)) {
                    fyq.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
                }
                ohl ohlVar = mgwVar.f;
                Object obj3 = mgwVar.d;
                if (ohlVar != null) {
                    if (obj3 != null) {
                        fyq.b("workingSoleWatchedObject must be null when workingWatchSet is non-null");
                    }
                    ohlVar.a(obj);
                } else if (obj3 == null) {
                    mgwVar.d = obj;
                } else {
                    ohl ohlVar2 = kuu.a;
                    ohl ohlVar3 = new ohl();
                    ohlVar3.a(obj3);
                    ohlVar3.a(obj);
                    mgwVar.f = ohlVar3;
                    mgwVar.d = null;
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Integer.valueOf(((bkw) obj2).d(nat.A(((ecl) obj).e)));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Boolean.valueOf(Intrinsics.f(((m9c) obj).c(), (how) obj2));
            default:
                ((jqw) obj2).h(((Long) obj).longValue());
                return Unit.a;
        }
    }
}
