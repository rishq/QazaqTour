package defpackage;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cc implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ActionBarOverlayLayout c;

    public /* synthetic */ cc(ActionBarOverlayLayout actionBarOverlayLayout, byte b) {
        this.b = b;
        this.c = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        switch (b) {
            case 0:
                actionBarOverlayLayout.j();
                actionBarOverlayLayout.x = actionBarOverlayLayout.e.animate().translationY(0.0f).setListener(actionBarOverlayLayout.y);
                break;
            default:
                actionBarOverlayLayout.j();
                actionBarOverlayLayout.x = actionBarOverlayLayout.e.animate().translationY(-actionBarOverlayLayout.e.getHeight()).setListener(actionBarOverlayLayout.y);
                break;
        }
    }
}
