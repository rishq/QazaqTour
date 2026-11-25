package defpackage;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.connections.integrations.suggestions.ConnectSuggestionsFragment;
import com.alltrails.alltrails.ui.list.createactivity.CreateListFragment;
import com.alltrails.alltrails.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig;
import com.alltrails.alltrails.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wx5 implements d610 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ wx5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ConnectSuggestionsFragment connectSuggestionsFragment = (ConnectSuggestionsFragment) fragment;
                connectSuggestionsFragment.getClass();
                Context context = connectSuggestionsFragment.getContext();
                if (context == null) {
                    return;
                }
                tvd tvdVar = connectSuggestionsFragment.d;
                if (tvdVar == null) {
                    Intrinsics.l("binding");
                    throw null;
                }
                ConstraintLayout constraintLayout = tvdVar.y;
                constraintLayout.getClass();
                tvd tvdVar2 = connectSuggestionsFragment.d;
                if (tvdVar2 == null) {
                    Intrinsics.l("binding");
                    throw null;
                }
                ConstraintLayout constraintLayout2 = tvdVar2.A;
                constraintLayout2.getClass();
                w2l.u.getClass();
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.fade_out_400_ms);
                animationLoadAnimation.setAnimationListener(new qp00((yx5) obj, constraintLayout2, AnimationUtils.loadAnimation(context, R.anim.fade_in_400_ms)));
                constraintLayout.startAnimation(animationLoadAnimation);
                return;
            default:
                CreateListFragment createListFragment = (CreateListFragment) fragment;
                createListFragment.getClass();
                new xh("CollabListActionModalDialogFragment", createListFragment, new kb((byte) 26), new ft4(1, CollabListActionModalDialogFragment.w, gt4.class, "newInstance", "newInstance(Lcom/alltrails/alltrails/ui/list/createactivity/collablists/actiondialog/CollabListActionModalDialogConfig;)Lcom/alltrails/alltrails/ui/list/createactivity/collablists/actiondialog/CollabListActionModalDialogFragment;", 0, (byte) 0), new et4(createListFragment, (byte) 0)).I((CollabListActionModalDialogConfig) obj);
                return;
        }
    }
}
