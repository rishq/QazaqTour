package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.list.createactivity.CreateListActivity;
import com.qazaqtour.cmty.collab.lists.ui.ListLeaveArguments;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s6o implements hd6 {
    @Override // defpackage.hd6
    public final void a(ContentListFragment contentListFragment) {
        int i = CreateListActivity.q;
        Context contextRequireContext = contentListFragment.requireContext();
        contextRequireContext.getClass();
        ck0 ck0Var = ck0.SavedTab;
        ListLeaveArguments.DeleteList deleteList = ListLeaveArguments.DeleteList.b;
        Intent intentF = cv5.f(contextRequireContext, null, rt6.b, fu6.None, ck0Var, ListLeaveArguments.DeleteList.b);
        q activity = contentListFragment.getActivity();
        if (activity != null) {
            activity.startActivity(intentF);
        }
    }
}
