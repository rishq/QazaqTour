package defpackage;

import android.os.Parcelable;
import com.alltrails.alltrails.ui.content.ListId;
import com.alltrails.cmty.collab.lists.ui.ListLeaveArguments;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wt6 {
    public final ListId a;
    public final tt6 b;
    public final fu6 c;
    public final ck0 d;
    public final ListLeaveArguments e;

    static {
        Parcelable.Creator<ListId> creator = ListId.CREATOR;
    }

    public wt6(ListId listId, tt6 tt6Var, fu6 fu6Var, ck0 ck0Var, ListLeaveArguments listLeaveArguments) {
        fu6Var.getClass();
        ck0Var.getClass();
        this.a = listId;
        this.b = tt6Var;
        this.c = fu6Var;
        this.d = ck0Var;
        this.e = listLeaveArguments;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wt6)) {
            return false;
        }
        wt6 wt6Var = (wt6) obj;
        return this.a.equals(wt6Var.a) && this.b.equals(wt6Var.b) && this.c == wt6Var.c && this.d == wt6Var.d && this.e.equals(wt6Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CreateListFragmentResultContractParams(existingListId=" + this.a + ", mode=" + this.b + ", startFocus=" + this.c + ", creationScreen=" + this.d + ", listLeaveArguments=" + this.e + ")";
    }
}
