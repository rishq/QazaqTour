package defpackage;

import com.alltrails.alltrails.community.activitytabs.ActivityTabsFragment;
import com.alltrails.alltrails.community.connections.connectpage.ConnectionsFragment;
import com.alltrails.alltrails.community.connections.integrations.permission.ConnectPermissionPromptFragment;
import com.alltrails.alltrails.community.connections.integrations.suggestions.ConnectSuggestionsFragment;
import com.alltrails.alltrails.community.feed.community.PagedCommunityFeedFragment;
import com.alltrails.alltrails.community.feed.community.b;
import com.alltrails.alltrails.community.feedpages.CommunityFeedPagesFragment;
import com.alltrails.alltrails.community.notifications.NotificationsInboxFragment;
import com.alltrails.alltrails.ui.connections.ConnectionsListFragment;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ux7 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final qy7 c;

    public /* synthetic */ ux7(p28 p28Var, qy7 qy7Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = qy7Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        qy7 qy7Var = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                return new wx7(p28Var, qy7Var, new w2l((byte) 23), (ActivityTabsFragment) obj);
            case 1:
                return new ry7(p28Var, qy7Var, new w2l((byte) 29), (CommunityFeedPagesFragment) obj);
            case 2:
                return new tb60(p28Var, qy7Var, false, (byte) 21);
            case 3:
                return new e18(p28Var, qy7Var, new nv5(), (NotificationsInboxFragment) obj);
            case 4:
                b bVar = new b();
                vo5 vo5Var = new vo5();
                wku wkuVar = new wku((byte) 4);
                bkc bkcVar = new bkc();
                us5 us5Var = new us5((byte) 10, false);
                xic xicVar = new xic();
                pk5 pk5Var = new pk5((byte) 27);
                return new yy7(this.b, this.c, bVar, vo5Var, wkuVar, bkcVar, us5Var, xicVar, pk5Var, (PagedCommunityFeedFragment) obj);
            case 5:
                return new xs4(p28Var, qy7Var, new us5((byte) 1, false));
            case 6:
                return new ry7(p28Var, qy7Var, new cv5(), (ConnectionsFragment) obj);
            case 7:
                return new xs4(p28Var, qy7Var, new pw5());
            case 8:
                return new m38(p28Var, qy7Var, new fb20((byte) 29), (ConnectPermissionPromptFragment) obj);
            case 9:
                return new dl(p28Var, qy7Var, new sx5(), (ConnectSuggestionsFragment) obj);
            case 10:
                return new n38(p28Var, qy7Var, new elv(), new vo5());
            case 11:
                nv5 nv5Var = new nv5();
                vo5 vo5Var2 = new vo5();
                return new xe7(this.b, this.c, nv5Var, vo5Var2, (ConnectionsListFragment) obj);
            case 12:
                return new pl40(p28Var, qy7Var);
            case 13:
                sx5 sx5Var = new sx5();
                vo5 vo5Var3 = new vo5();
                wku wkuVar2 = new wku((byte) 4);
                pk5 pk5Var2 = new pk5((byte) 27);
                ypu ypuVar = new ypu((byte) 7);
                igu iguVar = new igu((byte) 8);
                dbu dbuVar = new dbu((byte) 7);
                return new t38(this.b, this.c, sx5Var, vo5Var3, wkuVar2, pk5Var2, ypuVar, iguVar, dbuVar, (ContentListFragment) obj);
            default:
                return new xs4(p28Var, qy7Var, new pk5((byte) 27));
        }
    }
}
