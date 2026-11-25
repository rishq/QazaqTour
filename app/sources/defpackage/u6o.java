package defpackage;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.ui.list.createactivity.CreateListFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u6o implements d610 {
    public final int a;

    public u6o(int i) {
        this.a = i;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        CreateListFragment createListFragment = (CreateListFragment) fragment;
        createListFragment.getClass();
        View view = createListFragment.getView();
        if (view == null) {
            return;
        }
        int[] iArr = gow.v;
        gow.o(view, view.getResources().getText(this.a), 0).k();
    }
}
