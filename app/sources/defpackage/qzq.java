package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.preference.PreferenceFragmentCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qzq extends sjs {
    public Drawable a;
    public int b;
    public boolean c = true;
    public final /* synthetic */ PreferenceFragmentCompat d;

    public qzq(PreferenceFragmentCompat preferenceFragmentCompat) {
        this.d = preferenceFragmentCompat;
    }

    public final boolean e(View view, RecyclerView recyclerView) {
        h hVarM = recyclerView.M(view);
        if (!(hVarM instanceof b0r) || !((b0r) hVarM).e) {
            return false;
        }
        boolean z = this.c;
        int iIndexOfChild = recyclerView.indexOfChild(view);
        if (iIndexOfChild >= recyclerView.getChildCount() - 1) {
            return z;
        }
        h hVarM2 = recyclerView.M(recyclerView.getChildAt(iIndexOfChild + 1));
        return (hVarM2 instanceof b0r) && ((b0r) hVarM2).d;
    }

    @Override // defpackage.sjs
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, fks fksVar) {
        if (e(view, recyclerView)) {
            rect.bottom = this.b;
        }
    }

    @Override // defpackage.sjs
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, fks fksVar) {
        if (this.a == null) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        int width = recyclerView.getWidth();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (e(childAt, recyclerView)) {
                int height = childAt.getHeight() + ((int) childAt.getY());
                this.a.setBounds(0, height, width, this.b + height);
                this.a.draw(canvas);
            }
        }
    }
}
