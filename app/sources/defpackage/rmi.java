package defpackage;

import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rmi implements AbsListView.OnScrollListener {
    public final /* synthetic */ tmi a;

    public rmi(tmi tmiVar) {
        this.a = tmiVar;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        tmi tmiVar = this.a;
        qmi qmiVar = tmiVar.r;
        rl1 rl1Var = tmiVar.z;
        if (i != 1 || rl1Var.getInputMethodMode() == 2 || rl1Var.getContentView() == null) {
            return;
        }
        tmiVar.v.removeCallbacks(qmiVar);
        qmiVar.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
