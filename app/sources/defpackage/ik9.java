package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ik9 extends sjs {
    public static final int[] c = {R.attr.listDivider};
    public Drawable a;
    public final Rect b = new Rect();

    public ik9(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(c);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        this.a = drawable;
        if (drawable == null) {
            Log.w("DividerItem", "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void e(Drawable drawable) {
        this.a = drawable;
    }

    @Override // defpackage.sjs
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, fks fksVar) {
        Drawable drawable = this.a;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        }
    }

    @Override // defpackage.sjs
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, fks fksVar) {
        int width;
        int paddingLeft;
        if (recyclerView.getLayoutManager() == null || this.a == null) {
            return;
        }
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            Rect rect = this.b;
            RecyclerView.O(rect, childAt);
            int iRound = Math.round(childAt.getTranslationY()) + rect.bottom;
            this.a.setBounds(paddingLeft, iRound - this.a.getIntrinsicHeight(), width, iRound);
            this.a.draw(canvas);
        }
        canvas.restore();
    }
}
