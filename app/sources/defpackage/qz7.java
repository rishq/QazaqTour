package defpackage;

import com.qazaqtour.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import com.qazaqtour.invalid.localmunity.connections.integrations.permission.ConnectPermissionPromptFragment;
import com.qazaqtour.invalid.localmunity.connections.integrations.suggestions.ConnectSuggestionsFragment;
import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import com.qazaqtour.qazaqtour.ui.user.profile.feed.UserProfileFeedFragment;
import com.qazaqtour.qazaqtour.ui.user.profile.photo.UserProfilePhotoFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.FirstPartyReviewsFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.ThirdPartyReviewsFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.otheruserreviews.OtherUserReviewsFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.selfreviews.SelfReviewsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qz7 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final q18 c;

    public /* synthetic */ qz7(p28 p28Var, q18 q18Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = q18Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        q18 q18Var = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                us5 us5Var = new us5((byte) 11, false);
                vo5 vo5Var = new vo5();
                return new b350(this.b, this.c, us5Var, vo5Var, (FirstPartyReviewsFragment) obj);
            case 1:
                return new gw7(p28Var, q18Var);
            case 2:
                return new sb60(p28Var, q18Var, new vo5(), new vo5());
            case 3:
                hw5 hw5Var = new hw5();
                vo5 vo5Var2 = new vo5();
                return new xe7(this.b, this.c, hw5Var, vo5Var2, (OtherUserReviewsFragment) obj);
            case 4:
                igu iguVar = new igu((byte) 1);
                vo5 vo5Var3 = new vo5();
                return new b350(this.b, this.c, iguVar, vo5Var3, (SelfReviewsFragment) obj);
            case 5:
                dbu dbuVar = new dbu((byte) 5);
                vo5 vo5Var4 = new vo5();
                return new xe7(this.b, this.c, dbuVar, vo5Var4, (ThirdPartyReviewsFragment) obj);
            case 6:
                onu onuVar = new onu((byte) 7);
                vo5 vo5Var5 = new vo5();
                bkc bkcVar = new bkc();
                return new c38(this.b, this.c, onuVar, vo5Var5, bkcVar, (UserDetailsFragment) obj);
            case 7:
                bkc bkcVar2 = new bkc();
                us5 us5Var2 = new us5((byte) 10, false);
                xic xicVar = new xic();
                o420 o420Var = new o420();
                vo5 vo5Var6 = new vo5();
                pk5 pk5Var = new pk5((byte) 27);
                return new sx7(this.b, this.c, bkcVar2, us5Var2, xicVar, o420Var, vo5Var6, pk5Var, (UserProfileFeedFragment) obj);
            case 8:
                w5u w5uVar = new w5u((byte) 8);
                ir5 ir5Var = new ir5();
                return new vhi(this.b, this.c, w5uVar, ir5Var, (UserProfilePhotoFragment) obj);
            case 9:
                return new xs4(p28Var, q18Var, new us5((byte) 1, false));
            case 10:
                return new ry7(p28Var, q18Var, new cv5(), (ConnectionsFragment) obj);
            case 11:
                return new xs4(p28Var, q18Var, new pw5());
            case 12:
                return new m38(p28Var, q18Var, new fb20((byte) 29), (ConnectPermissionPromptFragment) obj);
            case 13:
                return new dl(p28Var, q18Var, new sx5(), (ConnectSuggestionsFragment) obj);
            case 14:
                return new n38(p28Var, q18Var, new elv(), new vo5());
            case 15:
                nv5 nv5Var = new nv5();
                vo5 vo5Var7 = new vo5();
                return new o38(this.b, this.c, nv5Var, vo5Var7, (ConnectionsListFragment) obj);
            case 16:
                return new mq50(p28Var, q18Var);
            case 17:
                sx5 sx5Var = new sx5();
                vo5 vo5Var8 = new vo5();
                pk5 pk5Var2 = new pk5((byte) 27);
                ypu ypuVar = new ypu((byte) 7);
                igu iguVar2 = new igu((byte) 8);
                dbu dbuVar2 = new dbu((byte) 7);
                return new sx7(this.b, this.c, sx5Var, vo5Var8, pk5Var2, ypuVar, iguVar2, dbuVar2, (ContentListFragment) obj);
            default:
                return new xs4(p28Var, q18Var, new pk5((byte) 27));
        }
    }
}
