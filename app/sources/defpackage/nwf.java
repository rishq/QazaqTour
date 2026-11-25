package defpackage;

import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.homepage.HomepageFragment;
import com.alltrails.alltrails.ui.homepage.HomepageState;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeActivity;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nwf implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ HomepageActivity c;

    public /* synthetic */ nwf(HomepageActivity homepageActivity, byte b) {
        this.b = b;
        this.c = homepageActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        HomepageActivity homepageActivity = this.c;
        switch (b) {
            case 0:
                int i = HomepageActivity.O1;
                ijf ijfVarF = homepageActivity.getSupportFragmentManager().F("HomepageFragment");
                gzf gzfVar = ijfVarF instanceof gzf ? (gzf) ijfVarF : null;
                if (gzfVar != null) {
                    HomepageFragment homepageFragment = (HomepageFragment) gzfVar;
                    q3c q3cVarB0 = homepageFragment.b0();
                    if (q3cVarB0.Z1 > 0) {
                        q3cVarB0.V6();
                    } else {
                        ((dab) q3cVarB0.k).e();
                        q3cVarB0.i7(HomepageState.Default.c);
                    }
                    ExtendedFloatingActionButton extendedFloatingActionButton = homepageFragment.a0().e;
                    extendedFloatingActionButton.e(extendedFloatingActionButton.v);
                }
                break;
            default:
                int i2 = HomepageActivity.O1;
                try {
                    int i3 = PlusWelcomeActivity.c;
                    homepageActivity.startActivity(nv5.t(homepageActivity, null));
                } catch (Exception e) {
                    y.i("BaseActivity", "Error showing upgrade success dialog", e);
                }
                break;
        }
        return Unit.a;
    }
}
