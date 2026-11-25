package defpackage;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tzk extends FrameLayout implements sy4 {
    public final CollapsibleActionView b;

    /* JADX WARN: Multi-variable type inference failed */
    public tzk(View view) {
        super(view.getContext());
        this.b = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // defpackage.sy4
    public final void onActionViewCollapsed() {
        this.b.onActionViewCollapsed();
    }

    @Override // defpackage.sy4
    public final void onActionViewExpanded() {
        this.b.onActionViewExpanded();
    }
}
