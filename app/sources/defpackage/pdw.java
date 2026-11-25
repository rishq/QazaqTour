package defpackage;

import android.content.Context;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostFragment;
import com.alltrails.invalid.localponent.ConfirmationDialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pdw implements i4e, Function1 {
    public final /* synthetic */ SingleCommunityFeedPostFragment b;

    public pdw(SingleCommunityFeedPostFragment singleCommunityFeedPostFragment) {
        this.b = singleCommunityFeedPostFragment;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pdw) {
            return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        return new v4e(1, this.b, SingleCommunityFeedPostFragment.class, "showDeleteConfirmationDialog", "showDeleteConfirmationDialog(Lcom/alltrails/alltrails/community/reactions/model/comments/Comment;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        q15 q15Var = (q15) obj;
        q15Var.getClass();
        usu usuVar = SingleCommunityFeedPostFragment.D;
        SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = this.b;
        kx50 kx50Var = singleCommunityFeedPostFragment.n;
        if (kx50Var == null) {
            Intrinsics.l("commentDeleteConfirmationDialogFactory");
            throw null;
        }
        Context contextRequireContext = singleCommunityFeedPostFragment.requireContext();
        contextRequireContext.getClass();
        esu esuVar = new esu(1, singleCommunityFeedPostFragment.d0(), la5.class, "onDeleteConfirmed", "onDeleteConfirmed(Lcom/alltrails/alltrails/community/reactions/model/comments/Comment;)V", 0, (byte) 19);
        ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
        sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 1000, confirmationDialogFragment);
        confirmationDialogFragment.g0(contextRequireContext.getString(R.string.delete_comment_dialog_title));
        confirmationDialogFragment.c0(contextRequireContext.getString(((hm2) kx50Var.c).k.r(q15Var.getAuthor().getRemoteId()) ? R.string.delete_comment_dialog_message_first_party : R.string.delete_comment_dialog_message_third_party));
        String string = contextRequireContext.getString(R.string.keep);
        string.getClass();
        confirmationDialogFragment.d0(string);
        confirmationDialogFragment.f0(contextRequireContext.getString(R.string.delete));
        confirmationDialogFragment.u = new t15(esuVar, q15Var);
        q activity = singleCommunityFeedPostFragment.getActivity();
        if (activity != null && (activity instanceof z13)) {
            z13 z13Var = (z13) activity;
            if (z13Var.g && !z13Var.isFinishing()) {
                try {
                    try {
                        confirmationDialogFragment.b0(singleCommunityFeedPostFragment.getFragmentManager(), "ConfirmationDialogFragment");
                    } catch (IllegalStateException e) {
                        y.i("BaseFragment", "Unable to display error", e);
                    }
                } catch (Exception e2) {
                    y.b("BaseFragment", "Unable to accept", e2);
                }
            }
        }
        return Unit.a;
    }
}
