package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l0g extends sjs {
    public final int a;

    public l0g(Context context) {
        context.getClass();
        this.a = context.getResources().getDimensionPixelSize(R.dimen.space_8);
    }

    @Override // defpackage.sjs
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, fks fksVar) {
        rect.getClass();
        view.getClass();
        fksVar.getClass();
        int i = this.a;
        rect.right = i;
        if (RecyclerView.L(view) == 0) {
            rect.left = i;
        }
    }
}
