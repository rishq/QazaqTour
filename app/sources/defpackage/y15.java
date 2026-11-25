package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y15 implements View.OnLongClickListener {
    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        Object parent = view.getParent();
        parent.getClass();
        View view2 = (View) parent;
        if (view2.isLongClickable()) {
            view2.setPressed(true);
            view2.performLongClick();
        }
        return true;
    }
}
