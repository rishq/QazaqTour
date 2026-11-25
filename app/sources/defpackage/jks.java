package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jks extends m7 {
    public final kks e;
    public final WeakHashMap f = new WeakHashMap();

    public jks(kks kksVar) {
        this.e = kksVar;
    }

    @Override // defpackage.m7
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        m7 m7Var = (m7) this.f.get(view);
        return m7Var != null ? m7Var.a(view, accessibilityEvent) : this.b.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // defpackage.m7
    public final s0f b(View view) {
        m7 m7Var = (m7) this.f.get(view);
        return m7Var != null ? m7Var.b(view) : super.b(view);
    }

    @Override // defpackage.m7
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        m7 m7Var = (m7) this.f.get(view);
        if (m7Var != null) {
            m7Var.c(view, accessibilityEvent);
        } else {
            super.c(view, accessibilityEvent);
        }
    }

    @Override // defpackage.m7
    public final void d(View view, b8 b8Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = b8Var.a;
        kks kksVar = this.e;
        RecyclerView recyclerView = kksVar.e;
        RecyclerView recyclerView2 = kksVar.e;
        boolean zR = recyclerView.R();
        View.AccessibilityDelegate accessibilityDelegate = this.b;
        if (zR || recyclerView2.getLayoutManager() == null) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            return;
        }
        recyclerView2.getLayoutManager().d0(view, b8Var);
        m7 m7Var = (m7) this.f.get(view);
        if (m7Var != null) {
            m7Var.d(view, b8Var);
        } else {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }
    }

    @Override // defpackage.m7
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        m7 m7Var = (m7) this.f.get(view);
        if (m7Var != null) {
            m7Var.e(view, accessibilityEvent);
        } else {
            super.e(view, accessibilityEvent);
        }
    }

    @Override // defpackage.m7
    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        m7 m7Var = (m7) this.f.get(viewGroup);
        return m7Var != null ? m7Var.f(viewGroup, view, accessibilityEvent) : this.b.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // defpackage.m7
    public final boolean g(View view, int i, Bundle bundle) {
        kks kksVar = this.e;
        RecyclerView recyclerView = kksVar.e;
        RecyclerView recyclerView2 = kksVar.e;
        if (recyclerView.R() || recyclerView2.getLayoutManager() == null) {
            return super.g(view, i, bundle);
        }
        m7 m7Var = (m7) this.f.get(view);
        if (m7Var != null) {
            if (m7Var.g(view, i, bundle)) {
                return true;
            }
        } else if (super.g(view, i, bundle)) {
            return true;
        }
        f fVar = recyclerView2.getLayoutManager().c.d;
        return false;
    }

    @Override // defpackage.m7
    public final void h(View view, int i) {
        m7 m7Var = (m7) this.f.get(view);
        if (m7Var != null) {
            m7Var.h(view, i);
        } else {
            super.h(view, i);
        }
    }

    @Override // defpackage.m7
    public final void i(View view, AccessibilityEvent accessibilityEvent) {
        m7 m7Var = (m7) this.f.get(view);
        if (m7Var != null) {
            m7Var.i(view, accessibilityEvent);
        } else {
            super.i(view, accessibilityEvent);
        }
    }
}
