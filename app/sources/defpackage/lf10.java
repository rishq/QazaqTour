package defpackage;

import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lf10 {
    public final ContentListFragment a;
    public final bw4 b;
    public final y c;

    public lf10(ContentListFragment contentListFragment, bw4 bw4Var) {
        this.a = contentListFragment;
        this.b = bw4Var;
        y childFragmentManager = contentListFragment.getChildFragmentManager();
        childFragmentManager.getClass();
        this.c = childFragmentManager;
        childFragmentManager.k0(contentListFragment.getViewLifecycleOwner(), new ozz(this, (byte) 20));
    }
}
