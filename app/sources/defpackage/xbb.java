package defpackage;

import android.content.res.Resources;
import android.net.ConnectivityManager;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xbb implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ExploreFragment c;

    public /* synthetic */ xbb(ExploreFragment exploreFragment, byte b) {
        this.b = b;
        this.c = exploreFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        byte b2 = 6;
        byte b3 = 2;
        byte b4 = 8;
        byte b5 = 4;
        byte b6 = 3;
        ExploreFragment exploreFragment = this.c;
        switch (b) {
            case 0:
                dgh[] dghVarArr = ExploreFragment.O;
                return new ueb(exploreFragment.W(), exploreFragment.V(), exploreFragment.Y(), exploreFragment.X(), (f7k) exploreFragment.n.getValue(), (tbb) exploreFragment.U().h, (bfb) exploreFragment.U().k, new xbb(exploreFragment, (byte) 25), new xbb(exploreFragment, (byte) 26));
            case 1:
                dgh[] dghVarArr2 = ExploreFragment.O;
                return new vhb(exploreFragment.X(), (xak) exploreFragment.U().s, new xbb(exploreFragment, (byte) 27));
            case 2:
                dgh[] dghVarArr3 = ExploreFragment.O;
                return new tfb(exploreFragment.X(), exploreFragment.W(), exploreFragment.V(), (iek) exploreFragment.U().i, exploreFragment.u, (io6) exploreFragment.U().c, new acb(exploreFragment, (byte) 7), new acb(exploreFragment, b4), new acb(exploreFragment, (byte) 9));
            case 3:
                dgh[] dghVarArr4 = ExploreFragment.O;
                q3c q3cVarW = exploreFragment.W();
                g0k g0kVar = (g0k) exploreFragment.e.getValue();
                Object value = ((xvh) exploreFragment.U().L).getValue();
                value.getClass();
                return new qkb(q3cVarW, g0kVar, (baw) value, exploreFragment.s, (io6) exploreFragment.U().c, new acb(exploreFragment, b3), new acb(exploreFragment, b6));
            case 4:
                dgh[] dghVarArr5 = ExploreFragment.O;
                ExploreFragment exploreFragment2 = this.c;
                int i = 0;
                int i2 = 1;
                Class<ExploreFragment> cls = ExploreFragment.class;
                return new pub(exploreFragment2.W(), exploreFragment2.V(), exploreFragment2.Y(), (tbb) exploreFragment2.U().h, (iek) exploreFragment2.U().i, (ghb) exploreFragment2.v.getValue(), new ybb(exploreFragment2, b2), new acb(exploreFragment2, (byte) 10), new zbb(exploreFragment2), new adb(i2, exploreFragment2, cls, "applyMoreMapModeWindowColors", "applyMoreMapModeWindowColors(Z)V", i, (byte) 1), new adb(i2, exploreFragment2, cls, "clearFocusState", "clearFocusState(Z)V", i, (byte) 2));
            case 5:
                dgh[] dghVarArr6 = ExploreFragment.O;
                return new bhb(exploreFragment.W(), exploreFragment.X(), exploreFragment.Z(), (vhb) exploreFragment.y.getValue(), (xak) exploreFragment.U().s, (iek) exploreFragment.U().i, (hz0) exploreFragment.U().r, new acb(exploreFragment, (byte) 11), new acb(exploreFragment, (byte) 12), new acb(exploreFragment, HttpConstants.CR), new acb(exploreFragment, (byte) 14));
            case 6:
                dgh[] dghVarArr7 = ExploreFragment.O;
                Object value2 = ((xvh) exploreFragment.U().L).getValue();
                value2.getClass();
                byte b7 = 5;
                return new wib((baw) value2, (u8h) exploreFragment.U().C, exploreFragment.q, exploreFragment.r, new acb(exploreFragment, b5), new acb(exploreFragment, b7), new ybb(exploreFragment, b7), new acb(exploreFragment, b2));
            case 7:
                dgh[] dghVarArr8 = ExploreFragment.O;
                return exploreFragment.getViewModelFactory();
            case 8:
                dgh[] dghVarArr9 = ExploreFragment.O;
                ExploreFragment exploreFragment3 = this.c;
                return new oub(exploreFragment3.W(), exploreFragment3.V(), exploreFragment3.Y(), (hxf) exploreFragment3.m.getValue(), (m230) exploreFragment3.d.getValue(), exploreFragment3.e0(), new xbb(exploreFragment3, (byte) 23), new xbb(exploreFragment3, (byte) 24), new z7b(0, exploreFragment3, ExploreFragment.class, "showUnavailableOfflineDialog", "showUnavailableOfflineDialog()V", 0, (byte) 24));
            case 9:
                dgh[] dghVarArr10 = ExploreFragment.O;
                q qVarRequireActivity = exploreFragment.requireActivity();
                ybb ybbVar = new ybb(exploreFragment, b3);
                w7i w7iVarH = nn1.H(exploreFragment);
                l8i viewLifecycleOwner = exploreFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                hzb hzbVar = (hzb) exploreFragment.N.getValue();
                jiu jiuVar = (jiu) exploreFragment.U().m;
                v7b v7bVar = (v7b) exploreFragment.U().n;
                r7s r7sVar = (r7s) exploreFragment.U().p;
                jk activity = exploreFragment.getActivity();
                ahb ahbVar = activity instanceof ahb ? (ahb) activity : null;
                jk activity2 = exploreFragment.getActivity();
                return new zgz(qVarRequireActivity, ybbVar, w7iVarH, viewLifecycleOwner, "ExploreFragment", hzbVar, jiuVar, v7bVar, r7sVar, ahbVar, activity2 instanceof ii3 ? (ii3) activity2 : null, (ys00) exploreFragment.U().H);
            case 10:
                dgh[] dghVarArr11 = ExploreFragment.O;
                ExploreFragment exploreFragment4 = this.c;
                q activity3 = exploreFragment4.getActivity();
                activity3.getClass();
                return new bhz((z13) activity3, exploreFragment4, (jiu) exploreFragment4.U().m, (r7s) exploreFragment4.U().p, new adb(1, (ekb) exploreFragment4.o.getValue(), ekb.class, "onTrailCompletedToggle", "onTrailCompletedToggle-gfrnxcY(J)V", 0, (byte) 3));
            case 11:
                dgh[] dghVarArr12 = ExploreFragment.O;
                return new gdb(exploreFragment);
            case 12:
                dgh[] dghVarArr13 = ExploreFragment.O;
                q activity4 = exploreFragment.getActivity();
                activity4.getClass();
                return new r6p((z13) activity4, new ybb(exploreFragment, b4));
            case 13:
                dgh[] dghVarArr14 = ExploreFragment.O;
                q activity5 = exploreFragment.getActivity();
                activity5.getClass();
                return new pz1((z13) activity5, new ybb(exploreFragment, b6));
            case 14:
                dgh[] dghVarArr15 = ExploreFragment.O;
                ExploreFragment exploreFragment5 = this.c;
                return new p8o((zgz) exploreFragment5.G.getValue(), (ConnectivityManager) exploreFragment5.U().l, new z7b(0, exploreFragment5, ExploreFragment.class, "showUnavailableOfflineDialog", "showUnavailableOfflineDialog()V", 0, (byte) 8));
            case 15:
                dgh[] dghVarArr16 = ExploreFragment.O;
                nfd nfdVar = new nfd(exploreFragment.W().D2, exploreFragment.V().n, new v61(3, (Continuation) null, (byte) 4));
                l8i viewLifecycleOwner2 = exploreFragment.getViewLifecycleOwner();
                viewLifecycleOwner2.getClass();
                return oo3.U(nfdVar, vbh.B(viewLifecycleOwner2.getLifecycle()), i5w.a, da4.c);
            case 16:
                return new hzb((c6x) exploreFragment.M.getValue(), exploreFragment.W(), (hz0) exploreFragment.U().r, (v7b) exploreFragment.U().n);
            case 17:
                dgh[] dghVarArr17 = ExploreFragment.O;
                return exploreFragment.getViewModelFactory();
            case 18:
                dgh[] dghVarArr18 = ExploreFragment.O;
                return exploreFragment.getViewModelFactory();
            case 19:
                dgh[] dghVarArr19 = ExploreFragment.O;
                return exploreFragment.getViewModelFactory();
            case 20:
                dgh[] dghVarArr20 = ExploreFragment.O;
                return exploreFragment.getViewModelFactory();
            case 21:
                dgh[] dghVarArr21 = ExploreFragment.O;
                return exploreFragment.getViewModelFactory();
            case 22:
                dgh[] dghVarArr22 = ExploreFragment.O;
                return exploreFragment.getViewModelFactory();
            case 23:
                dgh[] dghVarArr23 = ExploreFragment.O;
                return vbh.B(exploreFragment.getLifecycle());
            case 24:
                dgh[] dghVarArr24 = ExploreFragment.O;
                return Boolean.valueOf(((gtj) exploreFragment.X().f.c.getValue()).e);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                dgh[] dghVarArr25 = ExploreFragment.O;
                return vbh.B(exploreFragment.getLifecycle());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                dgh[] dghVarArr26 = ExploreFragment.O;
                q activity6 = exploreFragment.getActivity();
                if (activity6 != null) {
                    return activity6.getIntent();
                }
                return null;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                dgh[] dghVarArr27 = ExploreFragment.O;
                return exploreFragment.c0().b();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                dgh[] dghVarArr28 = ExploreFragment.O;
                y supportFragmentManager = exploreFragment.requireActivity().getSupportFragmentManager();
                supportFragmentManager.getClass();
                return supportFragmentManager;
            default:
                dgh[] dghVarArr29 = ExploreFragment.O;
                Resources resources = exploreFragment.requireContext().getResources();
                resources.getClass();
                return resources;
        }
    }
}
