package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class kks extends m7 {
    public final RecyclerView e;
    public final jks f;

    public kks(RecyclerView recyclerView) {
        this.e = recyclerView;
        m7 m7VarJ = j();
        if (m7VarJ == null || !(m7VarJ instanceof jks)) {
            this.f = new jks(this);
        } else {
            this.f = (jks) m7VarJ;
        }
    }

    @Override // defpackage.m7
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.e.R()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().b0(accessibilityEvent);
        }
    }

    @Override // defpackage.m7
    public void d(View view, b8 b8Var) {
        this.b.onInitializeAccessibilityNodeInfo(view, b8Var.a);
        RecyclerView recyclerView = this.e;
        if (recyclerView.R() || recyclerView.getLayoutManager() == null) {
            return;
        }
        e layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.c;
        layoutManager.c0(recyclerView2.d, recyclerView2.F1, b8Var);
    }

    @Override // defpackage.m7
    public final boolean g(View view, int i, Bundle bundle) {
        if (super.g(view, i, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.e;
        if (recyclerView.R() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        e layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.c;
        return layoutManager.q0(recyclerView2.d, recyclerView2.F1, i, bundle);
    }

    public m7 j() {
        return this.f;
    }
}
