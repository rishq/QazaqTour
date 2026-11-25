package defpackage;

import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageFragment;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jdb implements il20 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jdb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.il20
    public final bl20 c(Class cls) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ExploreFragment exploreFragment = (ExploreFragment) obj;
                fx7 fx7Var = (fx7) exploreFragment.U().A;
                y4z y4zVar = y4z.ExploreList;
                Bundle arguments = exploreFragment.getArguments();
                return fx7Var.a(y4zVar, arguments != null ? arguments.getString("TOOLTIP_ID") : null);
            case 1:
                HomepageFragment homepageFragment = (HomepageFragment) obj;
                fx7 fx7Var2 = homepageFragment.q;
                if (fx7Var2 == null) {
                    Intrinsics.l("tooltipViewModelFactory");
                    throw null;
                }
                y4z y4zVar2 = y4z.ExploreList;
                Bundle arguments2 = homepageFragment.getArguments();
                return fx7Var2.a(y4zVar2, arguments2 != null ? arguments2.getString("TOOLTIP_ID") : null);
            default:
                k28 k28Var = ((UserContentListActivity) obj).E;
                if (k28Var != null) {
                    return (bl20) k28Var.get();
                }
                Intrinsics.l("collabListViewModelProvider");
                throw null;
        }
    }
}
