package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zf20 extends sjs {
    public final int a;
    public final int b;
    public final int c;

    public zf20(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i4;
    }

    @Override // defpackage.sjs
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, fks fksVar) {
        rect.getClass();
        view.getClass();
        fksVar.getClass();
        int i = this.b;
        rect.left = i;
        rect.right = i;
        int i2 = this.a;
        rect.bottom = i2;
        if (RecyclerView.L(view) == 0) {
            rect.top = i2 + this.c;
        }
        c adapter = recyclerView.getAdapter();
        if (RecyclerView.L(view) == (adapter != null ? adapter.getItemCount() : 0) - 1) {
            rect.bottom = rect.bottom;
        }
    }
}
