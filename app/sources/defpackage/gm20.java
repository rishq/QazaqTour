package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.f;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gm20 extends LinearLayoutManager {
    public final /* synthetic */ ViewPager2 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm20(ViewPager2 viewPager2, Context context) {
        super(context);
        this.F = viewPager2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void L0(fks fksVar, int[] iArr) {
        ViewPager2 viewPager2 = this.F;
        int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.L0(fksVar, iArr);
            return;
        }
        int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
        iArr[0] = pageSize;
        iArr[1] = pageSize;
    }

    @Override // androidx.recyclerview.widget.e
    public final void c0(f fVar, fks fksVar, b8 b8Var) {
        super.c0(fVar, fksVar, b8Var);
        this.F.u.getClass();
    }

    @Override // androidx.recyclerview.widget.e
    public final void e0(f fVar, fks fksVar, View view, b8 b8Var) {
        int iO;
        int iO2;
        ViewPager2 viewPager2 = (ViewPager2) this.F.u.f;
        if (viewPager2.getOrientation() == 1) {
            viewPager2.h.getClass();
            iO = e.O(view);
        } else {
            iO = 0;
        }
        if (viewPager2.getOrientation() == 0) {
            viewPager2.h.getClass();
            iO2 = e.O(view);
        } else {
            iO2 = 0;
        }
        b8Var.j(a8.b(iO, 1, iO2, 1, false));
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean q0(f fVar, fks fksVar, int i, Bundle bundle) {
        this.F.u.getClass();
        return super.q0(fVar, fksVar, i, bundle);
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean v0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }
}
