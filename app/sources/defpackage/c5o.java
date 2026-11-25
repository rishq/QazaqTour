package defpackage;

import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.ui.list.createactivity.CreateListFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c5o implements d610 {
    public static final c5o a = new c5o();

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        CreateListFragment createListFragment = (CreateListFragment) fragment;
        createListFragment.getClass();
        createListFragment.d0();
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof c5o);
    }

    public final int hashCode() {
        return 1515909432;
    }

    public final String toString() {
        return "OnFinishFragmentEvent";
    }
}
