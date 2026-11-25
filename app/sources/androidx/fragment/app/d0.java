package androidx.fragment.app;

import android.widget.ListView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 implements Runnable {
    public final /* synthetic */ ListFragment b;

    public d0(ListFragment listFragment) {
        this.b = listFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListView listView = this.b.mList;
        listView.focusableViewAvailable(listView);
    }
}
