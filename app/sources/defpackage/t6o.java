package defpackage;

import android.os.Parcelable;
import com.alltrails.alltrails.ui.content.ListId;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.cmty.collab.lists.ui.ListLeaveArguments;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t6o implements hd6 {
    public final ListId a;
    public final tt6 b;
    public final fu6 c;
    public final ListLeaveArguments d;

    static {
        Parcelable.Creator<ListId> creator = ListId.CREATOR;
    }

    public t6o(ListId listId, tt6 tt6Var, fu6 fu6Var, ListLeaveArguments listLeaveArguments) {
        fu6Var.getClass();
        this.a = listId;
        this.b = tt6Var;
        this.c = fu6Var;
        this.d = listLeaveArguments;
    }

    @Override // defpackage.hd6
    public final void a(ContentListFragment contentListFragment) {
        contentListFragment.X.a(new wt6(this.a, this.b, this.c, ck0.SavedTab, this.d), null);
    }
}
