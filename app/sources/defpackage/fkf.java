package defpackage;

import android.widget.OverScroller;
import com.alltrails.alltrails.ui.user.detail.HeaderScrollingConstraintLayout;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fkf implements Runnable {
    public final /* synthetic */ HeaderScrollingConstraintLayout b;
    public final /* synthetic */ AppBarLayout.Behavior c;

    public fkf(HeaderScrollingConstraintLayout headerScrollingConstraintLayout, AppBarLayout.Behavior behavior) {
        this.b = headerScrollingConstraintLayout;
        this.c = behavior;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HeaderScrollingConstraintLayout headerScrollingConstraintLayout = this.b;
        OverScroller overScroller = headerScrollingConstraintLayout.C;
        if (!overScroller.computeScrollOffset()) {
            headerScrollingConstraintLayout.D = null;
            headerScrollingConstraintLayout.s();
            return;
        }
        int currY = overScroller.getCurrY();
        AppBarLayout.Behavior behavior = this.c;
        int iV = behavior.v() - currY;
        if (iV != 0) {
            int[] iArr = new int[2];
            behavior.C(headerScrollingConstraintLayout.getCoordinator(), headerScrollingConstraintLayout.getAppBarLayout(), headerScrollingConstraintLayout, iV, iArr);
            int i = iV - iArr[1];
            if (i != 0) {
                behavior.D(headerScrollingConstraintLayout.getCoordinator(), headerScrollingConstraintLayout.getAppBarLayout(), i, new int[2]);
            }
        }
        headerScrollingConstraintLayout.getAppBarLayout().postOnAnimation(this);
    }
}
