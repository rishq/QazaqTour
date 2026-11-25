package defpackage;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.FilterKt;
import com.qazaqtour.model.filter.LocationFilter;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class acb implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ExploreFragment c;

    public /* synthetic */ acb(ExploreFragment exploreFragment, byte b) {
        this.b = b;
        this.c = exploreFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v1, types: [mk1] */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BottomNavigationView bottomNavigationView;
        Object value;
        osy osyVarE;
        osy osyVarE2;
        byte b = this.b;
        byte b2 = 1;
        ?? height = 0;
        height = 0;
        ?? r8 = 0;
        ExploreFragment exploreFragment = this.c;
        switch (b) {
            case 0:
                dgh[] dghVarArr = ExploreFragment.O;
                View viewRequireView = exploreFragment.requireView();
                viewRequireView.getClass();
                return viewRequireView;
            case 1:
                dgh[] dghVarArr2 = ExploreFragment.O;
                q activity = exploreFragment.getActivity();
                r8 = activity instanceof HomepageActivity ? (HomepageActivity) activity : 0;
                if (r8 != 0 && (bottomNavigationView = (BottomNavigationView) r8.findViewById(R.id.bottom_navigation_view)) != null) {
                    height = bottomNavigationView.getHeight();
                }
                return Integer.valueOf((int) height);
            case 2:
                dgh[] dghVarArr3 = ExploreFragment.O;
                l8i viewLifecycleOwner = exploreFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                return vbh.B(viewLifecycleOwner.getLifecycle());
            case 3:
                dgh[] dghVarArr4 = ExploreFragment.O;
                q qVarRequireActivity = exploreFragment.requireActivity();
                qVarRequireActivity.getClass();
                return qVarRequireActivity;
            case 4:
                dgh[] dghVarArr5 = ExploreFragment.O;
                q qVarRequireActivity2 = exploreFragment.requireActivity();
                qVarRequireActivity2.getClass();
                return qVarRequireActivity2;
            case 5:
                dgh[] dghVarArr6 = ExploreFragment.O;
                Context contextRequireContext = exploreFragment.requireContext();
                contextRequireContext.getClass();
                return contextRequireContext;
            case 6:
                dgh[] dghVarArr7 = ExploreFragment.O;
                gf30 gf30Var = ((irj) exploreFragment.Z().a.d.c.getValue()).c;
                return Double.valueOf(gf30Var != null ? gf30Var.a : 0.0d);
            case 7:
                dgh[] dghVarArr8 = ExploreFragment.O;
                return nn1.H(exploreFragment);
            case 8:
                dgh[] dghVarArr9 = ExploreFragment.O;
                return (MapView) exploreFragment.t.getValue(exploreFragment, ExploreFragment.O[0]);
            case 9:
                dgh[] dghVarArr10 = ExploreFragment.O;
                exploreFragment.e0().b.E6(f7w.Collapsed);
                return Unit.a;
            case 10:
                dgh[] dghVarArr11 = ExploreFragment.O;
                return ((mek) exploreFragment.Z().a.c.a.getValue()).a.d;
            case 11:
                dgh[] dghVarArr12 = ExploreFragment.O;
                gf30 gf30Var2 = ((irj) exploreFragment.Z().a.d.c.getValue()).c;
                return Double.valueOf(gf30Var2 != null ? gf30Var2.a : 0.0d);
            case 12:
                dgh[] dghVarArr13 = ExploreFragment.O;
                return ((l4k) exploreFragment.X().h.e.getValue()).a;
            case 13:
                dgh[] dghVarArr14 = ExploreFragment.O;
                return exploreFragment.c0().b();
            case 14:
                dgh[] dghVarArr15 = ExploreFragment.O;
                return Boolean.valueOf(exploreFragment.c0().c());
            case 15:
                dgh[] dghVarArr16 = ExploreFragment.O;
                q3c q3cVarW = exploreFragment.W();
                b6x b6xVar = q3cVarW.d;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((r3c) b6xVar.U4()).getClass();
                } while (!e6xVar.k(value, r3c.m(q3cVarW.U4(), null, null, null, null, false, null, null, false, false, null, null, null, null, false, false, null, false, false, false, null, null, null, null, 33423359)));
                hz0 hz0Var = q3cVarW.n;
                oj0 oj0Var = q3cVarW.j2;
                if (oj0Var == null) {
                    oj0Var = oj0.SwipedClosed;
                }
                hz0Var.b(new bhu(oj0Var, ((r3c) b6xVar.d.b.getValue()).s ? qj0.Tmobile : qj0.Generic));
                exploreFragment.V().E6(f7w.Collapsed);
                q3c q3cVarW2 = exploreFragment.W();
                ln1.f0(a930.G(q3cVarW2), null, null, new t0c(q3cVarW2, r8, b2), 3);
                return Unit.a;
            case 16:
                dgh[] dghVarArr17 = ExploreFragment.O;
                exploreFragment.W().B6(true);
                return Unit.a;
            case 17:
                dgh[] dghVarArr18 = ExploreFragment.O;
                return exploreFragment.getViewModelFactory();
            case 18:
                dgh[] dghVarArr19 = ExploreFragment.O;
                tfb tfbVarZ = exploreFragment.Z();
                hvb hvbVar = tfbVarZ.c;
                return tfbVarZ.a(new eek(((k7w) hvbVar.h.b.getValue()).g, ((k7w) hvbVar.h.b.getValue()).e, 0, 0));
            case 19:
                dgh[] dghVarArr20 = ExploreFragment.O;
                ((hz0) exploreFragment.U().r).b(new mvb(exploreFragment.d0()));
                return Unit.a;
            case 20:
                dgh[] dghVarArr21 = ExploreFragment.O;
                exploreFragment.W().B6(true);
                return Unit.a;
            case 21:
                dgh[] dghVarArr22 = ExploreFragment.O;
                q3c q3cVarW3 = exploreFragment.W();
                q3cVarW3.v.a(uh0.ClearFilter);
                tbb tbbVar = q3cVarW3.k;
                dab dabVar = (dab) tbbVar;
                if (FilterKt.isDistanceAwayApplied(dabVar.d())) {
                    Filter filterD = dabVar.d();
                    LocationFilter location = dabVar.d().getLocation();
                    tbb.a(dabVar, Filter.copy$default(filterD, null, null, false, location != null ? LocationFilter.copy$default(location, null, null, null, null, null, false, 59, null) : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554423, null), 6);
                }
                tbb.a(tbbVar, new Filter(null, null, false, dabVar.d().getLocation(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554423, null), 6);
                q3cVarW3.k3(kpb.a);
                nbb nbbVar = exploreFragment.k;
                if (nbbVar != null) {
                    nbbVar.B3();
                }
                return Unit.a;
            case 22:
                dgh[] dghVarArr23 = ExploreFragment.O;
                exploreFragment.W().B6(true);
                return Unit.a;
            case 23:
                dgh[] dghVarArr24 = ExploreFragment.O;
                ExploreFragment exploreFragment2 = this.c;
                l8i viewLifecycleOwner2 = exploreFragment2.getViewLifecycleOwner();
                un8 un8VarC = u.c(viewLifecycleOwner2, viewLifecycleOwner2);
                eh4 eh4Var = exploreFragment2.W().O1;
                k7i k7iVar = k7i.STARTED;
                Continuation continuation = null;
                ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new qcb(un8VarC, k7iVar, eh4Var, continuation, exploreFragment2, (byte) 2), 3);
                ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new qcb(un8VarC, k7iVar, j740.v(new qz(exploreFragment2.Y().d.d, (byte) 23)), continuation, exploreFragment2, (byte) 3), 3);
                ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new s36(un8VarC, k7iVar, (ycd) exploreFragment2.W().L2, (Continuation) null, (Object) exploreFragment2.Y(), (byte) 16), 3);
                q3c q3cVarW4 = exploreFragment2.W();
                y1x y1xVar = q3cVarW4.b2;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                q3cVarW4.b2 = ln1.f0(a930.G(q3cVarW4), null, null, new o0c(q3cVarW4, r8, (byte) 16), 3);
                ucb ucbVar = new ucb(exploreFragment2.X().h.e, exploreFragment2, height);
                l8i viewLifecycleOwner3 = exploreFragment2.getViewLifecycleOwner();
                viewLifecycleOwner3.getClass();
                ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new v6b((Object) exploreFragment2, (Object) ucbVar, (Continuation) r8, (byte) 5), 3);
                ((ghb) exploreFragment2.v.getValue()).b(exploreFragment2.W().Y1 ? yhb.MoreMap : yhb.MapFullBleed);
                return Unit.a;
            case 24:
                dgh[] dghVarArr25 = ExploreFragment.O;
                exploreFragment.X().J4(new g8d(9.0d));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                dgh[] dghVarArr26 = ExploreFragment.O;
                jk activity2 = exploreFragment.getActivity();
                psy psyVar = activity2 instanceof psy ? (psy) activity2 : null;
                if (psyVar != null && (osyVarE = psyVar.e()) != null) {
                    return osyVarE;
                }
                k530.l("tileDownloadStatusResourceProvider is required, but is null");
                return null;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                dgh[] dghVarArr27 = ExploreFragment.O;
                jk activity3 = exploreFragment.getActivity();
                psy psyVar2 = activity3 instanceof psy ? (psy) activity3 : null;
                if (psyVar2 != null && (osyVarE2 = psyVar2.e()) != null) {
                    return osyVarE2;
                }
                k530.l("tileDownloadStatusResourceProvider is required, but is null");
                return null;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                dgh[] dghVarArr28 = ExploreFragment.O;
                return Boolean.valueOf(((swp) ((twp) exploreFragment.U().b)).b());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                dgh[] dghVarArr29 = ExploreFragment.O;
                return Integer.valueOf(((ghb) exploreFragment.v.getValue()).a());
            default:
                dgh[] dghVarArr30 = ExploreFragment.O;
                gf30 gf30Var3 = ((irj) exploreFragment.Z().a.d.c.getValue()).c;
                return Double.valueOf(gf30Var3 != null ? gf30Var3.a : 0.0d);
        }
    }
}
