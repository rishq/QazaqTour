package defpackage;

import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.alltrails.ui.contentlist.SortMenuBottomSheetDialogFragment;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y6o implements hd6 {
    public final ksw a;
    public final boolean b;

    public y6o(ksw kswVar, boolean z) {
        kswVar.getClass();
        this.a = kswVar;
        this.b = z;
    }

    @Override // defpackage.hd6
    public final void a(ContentListFragment contentListFragment) {
        q qVarRequireActivity = contentListFragment.requireActivity();
        qVarRequireActivity.getClass();
        y childFragmentManager = contentListFragment.getChildFragmentManager();
        childFragmentManager.getClass();
        if (qVarRequireActivity.isFinishing() || qVarRequireActivity.isDestroyed() || childFragmentManager.F("TrailReviewEditBottomSheet") != null) {
            return;
        }
        a aVar = new a(childFragmentManager);
        ksw kswVar = this.a;
        kswVar.getClass();
        SortMenuBottomSheetDialogFragment sortMenuBottomSheetDialogFragment = new SortMenuBottomSheetDialogFragment();
        sortMenuBottomSheetDialogFragment.setArguments(ut3.X(new Pair("arg:recently_added_initial_state", kswVar), new Pair("arg:show_downloaded_option", Boolean.valueOf(this.b))));
        aVar.j(0, sortMenuBottomSheetDialogFragment, "TrailReviewEditBottomSheet", 1);
        aVar.h(true, true);
    }
}
