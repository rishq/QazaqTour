package defpackage;

import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zbb implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ ExploreFragment c;

    public /* synthetic */ zbb(ExploreFragment exploreFragment) {
        this.c = exploreFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        ExploreFragment exploreFragment = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                dgh[] dghVarArr = ExploreFragment.O;
                exploreFragment.Content((rk5) obj, p45.i0(1));
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Function0 function0 = (Function0) obj2;
                dgh[] dghVarArr2 = ExploreFragment.O;
                function0.getClass();
                q activity = exploreFragment.getActivity();
                HomepageActivity homepageActivity = activity instanceof HomepageActivity ? (HomepageActivity) activity : null;
                if (homepageActivity != null) {
                    BottomNavigationView bottomNavigationView = (BottomNavigationView) homepageActivity.findViewById(R.id.bottom_navigation_view);
                    xp00.a(new bxf(function0), bottomNavigationView);
                    bottomNavigationView.setVisibility(doy.c(zBooleanValue));
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ zbb(ExploreFragment exploreFragment, int i) {
        this.c = exploreFragment;
    }
}
