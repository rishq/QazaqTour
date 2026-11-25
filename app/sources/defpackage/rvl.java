package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.internal.NavigationMenuView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rvl extends kks {
    public final /* synthetic */ uvl g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rvl(uvl uvlVar, NavigationMenuView navigationMenuView) {
        super(navigationMenuView);
        this.g = uvlVar;
    }

    @Override // defpackage.kks, defpackage.m7
    public final void d(View view, b8 b8Var) {
        super.d(view, b8Var);
        uvl uvlVar = this.g.f.e;
        int i = uvlVar.c.getChildCount() == 0 ? 0 : 1;
        for (int i2 = 0; i2 < uvlVar.f.b.size(); i2++) {
            if (uvlVar.f.getItemViewType(i2) == 0) {
                i++;
            }
        }
        b8Var.a.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(i, 0, false));
    }
}
