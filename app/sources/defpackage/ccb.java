package defpackage;

import android.content.Context;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.l;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ccb implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ExploreFragment c;

    public /* synthetic */ ccb(ExploreFragment exploreFragment, byte b) {
        this.b = b;
        this.c = exploreFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BottomNavigationView bottomNavigationView;
        byte b = this.b;
        int height = 0;
        height = 0;
        ExploreFragment exploreFragment = this.c;
        switch (b) {
            case 0:
                dgh[] dghVarArr = ExploreFragment.O;
                q activity = exploreFragment.getActivity();
                HomepageActivity homepageActivity = activity instanceof HomepageActivity ? (HomepageActivity) activity : null;
                if (homepageActivity != null && (bottomNavigationView = (BottomNavigationView) homepageActivity.findViewById(R.id.bottom_navigation_view)) != null) {
                    height = bottomNavigationView.getHeight();
                }
                return Integer.valueOf(height);
            case 1:
                dgh[] dghVarArr2 = ExploreFragment.O;
                return cn1.i(exploreFragment.b0());
            case 2:
                dgh[] dghVarArr3 = ExploreFragment.O;
                return new ghb((iek) exploreFragment.U().i, exploreFragment.V(), new xbb(exploreFragment, (byte) 29), new acb(exploreFragment, height), new acb(exploreFragment, (byte) 1));
            case 3:
                dgh[] dghVarArr4 = ExploreFragment.O;
                i550 i550Var = (i550) exploreFragment.U().E;
                Context contextRequireContext = exploreFragment.requireContext();
                contextRequireContext.getClass();
                q3c q3cVarW = exploreFragment.W();
                hvb hvbVarV = exploreFragment.V();
                nw3 nw3VarI = cn1.i(exploreFragment.b0());
                ccb ccbVar = new ccb(exploreFragment, (byte) 4);
                b6x b6xVar = q3cVarW.d;
                g1s g1sVar = b6xVar.d;
                nw3 nw3VarI2 = cn1.i((qgn) q3cVarW.Q1.getValue());
                nub nubVar = q3cVarW.G1;
                return j740.v(ut3.e0(b6xVar.d, j740.v(new qz(nubVar.e, (byte) 25)), j740.v(ut3.f0(g1sVar, nw3VarI2, j740.v(new qz(nubVar.e, (byte) 24)), nw3VarI, new gmb(i550Var, contextRequireContext, ccbVar, null))), hvbVarV.o, new nfd(q3cVarW.C2, q3cVarW.F2, emb.b), new fmb(i550Var, q3cVarW, contextRequireContext, null)));
            case 4:
                dgh[] dghVarArr5 = ExploreFragment.O;
                gf30 gf30Var = ((irj) exploreFragment.Z().a.d.c.getValue()).c;
                return (gf30Var != null ? gf30Var.a : 0.0d) <= 8.100000381469727d ? w6v.BROAD : w6v.NARROW;
            default:
                dgh[] dghVarArr6 = ExploreFragment.O;
                return new ogb(exploreFragment.X(), (vzf) exploreFragment.l.getValue(), exploreFragment.W(), (hz0) exploreFragment.U().r, (qdf) exploreFragment.U().z, (l) exploreFragment.U().x, (anc) exploreFragment.U().y, vbh.B(exploreFragment.getLifecycle()), new xbb(exploreFragment, (byte) 28));
        }
    }
}
