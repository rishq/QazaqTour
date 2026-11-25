package defpackage;

import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.custom.route.details.ui.CustomRouteDetailsActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x5o implements hd6 {
    public final Long a;
    public final Long b;
    public final qd0 c;

    public x5o(Long l, Long l2, qd0 qd0Var) {
        this.a = l;
        this.b = l2;
        this.c = qd0Var;
    }

    @Override // defpackage.hd6
    public final void a(ContentListFragment contentListFragment) {
        q qVarRequireActivity = contentListFragment.requireActivity();
        qVarRequireActivity.getClass();
        int i = CustomRouteDetailsActivity.z;
        qVarRequireActivity.startActivity(sx5.q(qVarRequireActivity, this.a, this.b, this.c, v77.Default));
    }
}
