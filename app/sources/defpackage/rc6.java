package defpackage;

import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import com.qazaqtour.qazaqtour.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import com.qazaqtour.shared.tooltips.domain.Tooltip;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rc6 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ContentListFragment c;

    public /* synthetic */ rc6(ContentListFragment contentListFragment, byte b) {
        this.b = b;
        this.c = contentListFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ContentListFragment contentListFragment = this.c;
        switch (b) {
            case 0:
                qn10 qn10Var = (qn10) obj;
                pw5 pw5Var = ContentListFragment.i1;
                qn10Var.getClass();
                re6 re6VarG0 = contentListFragment.g0();
                tfj.i(re6VarG0.K.a(), "ContentListFragmentViewModel", "Upsell result " + qn10Var, null, 12);
                if (qn10Var instanceof pn10) {
                    re6VarG0.W.g(new k5o((u8h) re6VarG0.j.f));
                }
                break;
            case 1:
                hd6 hd6Var = (hd6) obj;
                pw5 pw5Var2 = ContentListFragment.i1;
                hd6Var.getClass();
                hd6Var.a(contentListFragment);
                break;
            case 2:
                pw5 pw5Var3 = ContentListFragment.i1;
                ((dd6) obj).getClass();
                ad6 ad6Var = contentListFragment.K;
                if (ad6Var != null) {
                    ArrayList arrayList = contentListFragment.b0().s.i;
                    if (arrayList != null) {
                        arrayList.remove(ad6Var);
                    }
                    contentListFragment.K = null;
                }
                break;
            case 3:
                guh guhVar = (guh) obj;
                pw5 pw5Var4 = ContentListFragment.i1;
                guhVar.getClass();
                contentListFragment.f0().y6(a.c(Tooltip.RouteUpload.INSTANCE), guhVar, null);
                break;
            case 4:
                InviteInformationModalDialog inviteInformationModalDialog = (InviteInformationModalDialog) obj;
                inviteInformationModalDialog.getClass();
                inviteInformationModalDialog.w = new sog(0, this.c, ContentListFragment.class, "inviteCollaborators", "inviteCollaborators()V", 0, (byte) 15);
                break;
            case 5:
                ((xkg) obj).getClass();
                q qVarRequireActivity = contentListFragment.requireActivity();
                qVarRequireActivity.getClass();
                contentListFragment.requireActivity().startActivity(gn.a(qVarRequireActivity, null, true, wd0.Unknown));
                break;
            default:
                PrivateContentsInListModalDialog privateContentsInListModalDialog = (PrivateContentsInListModalDialog) obj;
                privateContentsInListModalDialog.getClass();
                privateContentsInListModalDialog.w = new xyp(0, this.c, ContentListFragment.class, "inviteCollaborators", "inviteCollaborators()V", 0, (byte) 19);
                break;
        }
        return Unit.a;
    }
}
