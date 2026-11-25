package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import defpackage.dm6;
import defpackage.r3b;
import defpackage.tj20;
import defpackage.z2b;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class ExpandableBehavior extends dm6 {
    public int a = 0;

    public ExpandableBehavior() {
    }

    @Override // defpackage.dm6
    public abstract boolean b(View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dm6
    public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        Object obj = (r3b) view2;
        boolean z = ((FloatingActionButton) obj).p.a;
        int i = this.a;
        if (z) {
            if (i != 0 && i != 2) {
                return false;
            }
        } else if (i != 1) {
            return false;
        }
        boolean z2 = ((FloatingActionButton) obj).p.a;
        this.a = z2 ? 1 : 2;
        v((View) obj, view, z2, true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dm6
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i) {
        r3b r3bVar;
        WeakHashMap weakHashMap = tj20.a;
        if (!view.isLaidOut()) {
            List listK = coordinatorLayout.k(view);
            int size = listK.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    r3bVar = null;
                    break;
                }
                View view2 = (View) listK.get(i2);
                if (b(view, view2)) {
                    r3bVar = (r3b) view2;
                    break;
                }
                i2++;
            }
            if (r3bVar != null) {
                boolean z = ((FloatingActionButton) r3bVar).p.a;
                int i3 = this.a;
                if (!z ? i3 == 1 : !(i3 != 0 && i3 != 2)) {
                    int i4 = z ? 1 : 2;
                    this.a = i4;
                    view.getViewTreeObserver().addOnPreDrawListener(new z2b(this, view, i4, r3bVar));
                }
            }
        }
        return false;
    }

    public abstract void v(View view, View view2, boolean z, boolean z2);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }
}
