package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.HomepageFragment;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageState;
import com.qazaqtour.shared.tooltips.domain.Tooltip;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lxf implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ HomepageFragment c;

    public /* synthetic */ lxf(HomepageFragment homepageFragment, byte b) {
        this.b = b;
        this.c = homepageFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        HomepageFragment homepageFragment = this.c;
        switch (b) {
            case 0:
                guh guhVar = (guh) obj;
                c56 c56Var = HomepageFragment.G;
                guhVar.getClass();
                ((q5z) homepageFragment.B.getValue()).y6(a.c(Tooltip.ExploreList.MapCta.INSTANCE), guhVar, null);
                break;
            case 1:
                c56 c56Var2 = HomepageFragment.G;
                ((Unit) obj).getClass();
                homepageFragment.b0().i7(HomepageState.HybridMapResults.c);
                break;
            case 2:
                c56 c56Var3 = HomepageFragment.G;
                ((Unit) obj).getClass();
                homepageFragment.b0().i7(HomepageState.HybridMapResults.c);
                break;
            case 3:
                c56 c56Var4 = HomepageFragment.G;
                ((Unit) obj).getClass();
                homepageFragment.b0().i7(HomepageState.HybridMapResults.c);
                q3c.d7(homepageFragment.b0(), true);
                break;
            default:
                String str = (String) obj;
                c56 c56Var5 = HomepageFragment.G;
                str.getClass();
                if (str.length() > 0) {
                    tfj.b(homepageFragment.getTelemetry().a(), "HomepageFragment", "Applying search text", null, 12);
                    homepageFragment.b0().i7(new HomepageState.InputMode(HomepageState.Default.c, str));
                }
                break;
        }
        return Unit.a;
    }
}
