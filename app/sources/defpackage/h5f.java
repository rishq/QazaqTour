package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h5f extends sjs {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public h5f(Context context) {
        context.getClass();
        this.b = context;
    }

    @Override // defpackage.sjs
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, fks fksVar) {
        byte b = this.a;
        rect.getClass();
        view.getClass();
        fksVar.getClass();
        switch (b) {
            case 0:
                float fApplyDimension = TypedValue.applyDimension(1, 2.0f, ((Context) this.b).getResources().getDisplayMetrics());
                int iL = RecyclerView.L(view);
                rect.top = iL < 3 ? 0 : gmk.b(fApplyDimension);
                rect.bottom = 0;
                int i = iL % 3;
                int iB = gmk.b(fApplyDimension / 2.0f);
                rect.left = i > 0 ? iB : 0;
                rect.right = i < 2 ? iB : 0;
                break;
            default:
                RecyclerView.L(view);
                super.getItemOffsets(rect, view, recyclerView, fksVar);
                break;
        }
    }

    @Override // defpackage.sjs
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, fks fksVar) {
        switch (this.a) {
            case 1:
                Drawable drawable = (Drawable) this.b;
                canvas.getClass();
                recyclerView.getClass();
                fksVar.getClass();
                super.onDrawOver(canvas, recyclerView, fksVar);
                int paddingLeft = recyclerView.getPaddingLeft();
                int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
                int childCount = recyclerView.getChildCount() - 1;
                for (int i = 0; i < childCount; i++) {
                    View childAt = recyclerView.getChildAt(i);
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    layoutParams.getClass();
                    int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((vjs) layoutParams)).bottomMargin;
                    drawable.setBounds(paddingLeft, bottom, width, drawable.getIntrinsicHeight() + bottom);
                    drawable.draw(canvas);
                }
                break;
            default:
                super.onDrawOver(canvas, recyclerView, fksVar);
                break;
        }
    }

    public h5f(Drawable drawable) {
        this.b = drawable;
    }
}
