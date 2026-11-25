package defpackage;

import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.user.stats.v2.UserStatsV2Activity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y5o implements hd6 {
    public final long a;
    public final mb20 b;

    public y5o(long j, mb20 mb20Var) {
        this.a = j;
        this.b = mb20Var;
    }

    @Override // defpackage.hd6
    public final void a(ContentListFragment contentListFragment) {
        q activity = contentListFragment.getActivity();
        if (activity != null) {
            int i = UserStatsV2Activity.q;
            contentListFragment.startActivity(mbj.c0(activity, this.a, this.b, null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001f  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y5o)) {
            return false;
        }
        y5o y5oVar = (y5o) obj;
        if (this.a != y5oVar.a) {
            return false;
        }
        mb20 mb20Var = y5oVar.b;
        mb20 mb20Var2 = this.b;
        if (mb20Var2 == null) {
            if (mb20Var == null) {
                zEquals = true;
            } else {
                zEquals = false;
            }
        } else if (mb20Var == null) {
            zEquals = false;
        } else {
            zEquals = mb20Var2.equals(mb20Var);
        }
        return zEquals;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        mb20 mb20Var = this.b;
        return iHashCode + (mb20Var == null ? 0 : mb20Var.hashCode());
    }

    public final String toString() {
        mb20 mb20Var = this.b;
        StringBuilder sbS = rr4.s(this.a, "OnNavigateToFirstPartyUserStatsEvent(userRemoteId=", ", userUuid=", mb20Var == null ? "null" : z30.a(mb20Var));
        sbS.append(")");
        return sbS.toString();
    }
}
