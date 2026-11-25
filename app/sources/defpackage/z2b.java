package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.transformation.ExpandableBehavior;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class z2b implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ View b;
    public final /* synthetic */ int c;
    public final /* synthetic */ r3b d;
    public final /* synthetic */ ExpandableBehavior e;

    public z2b(ExpandableBehavior expandableBehavior, View view, int i, r3b r3bVar) {
        this.e = expandableBehavior;
        this.b = view;
        this.c = i;
        this.d = r3bVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.b;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        ExpandableBehavior expandableBehavior = this.e;
        if (expandableBehavior.a == this.c) {
            Object obj = this.d;
            expandableBehavior.v((View) obj, view, ((FloatingActionButton) obj).p.a, false);
        }
        return false;
    }
}
