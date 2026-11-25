package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.dm6;
import defpackage.ecf;
import defpackage.gk20;
import defpackage.owm;
import defpackage.tj20;
import defpackage.v7;
import defpackage.xwx;
import io.ktor.utils.io.ByteChannelKt;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class SwipeDismissBehavior<V extends View> extends dm6 {
    public gk20 a;
    public owm b;
    public boolean c;
    public byte d = 2;
    public float e = 0.0f;
    public float f = 0.5f;
    public final xwx g = new xwx(this);

    @Override // defpackage.dm6
    public boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zO = this.c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zO = coordinatorLayout.o(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.c = zO;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.c = false;
        }
        if (!zO) {
            return false;
        }
        gk20 gk20Var = this.a;
        if (gk20Var == null) {
            gk20Var = new gk20(coordinatorLayout.getContext(), coordinatorLayout, this.g);
            this.a = gk20Var;
        }
        return gk20Var.r(motionEvent);
    }

    @Override // defpackage.dm6
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i) {
        WeakHashMap weakHashMap = tj20.a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            tj20.l(view, ByteChannelKt.CHANNEL_MAX_SIZE);
            tj20.h(view, 0);
            if (v(view)) {
                tj20.m(view, v7.o, null, new ecf((Object) this, (byte) 25));
            }
        }
        return false;
    }

    @Override // defpackage.dm6
    public final boolean u(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        gk20 gk20Var = this.a;
        if (gk20Var == null) {
            return false;
        }
        gk20Var.k(motionEvent);
        return true;
    }

    public boolean v(View view) {
        return true;
    }
}
