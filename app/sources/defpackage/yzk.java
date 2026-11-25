package defpackage;

import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yzk implements PopupWindow.OnDismissListener {
    public final /* synthetic */ zzk b;

    public yzk(zzk zzkVar) {
        this.b = zzkVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.b.d();
    }
}
