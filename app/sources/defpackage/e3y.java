package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e3y {
    public final b3y a;
    public final ArrayList b = new ArrayList();
    public zng c;
    public zng d;
    public int e;

    public e3y(ViewGroup viewGroup) {
        View childAt;
        zng zngVar = zng.e;
        this.c = zngVar;
        this.d = zngVar;
        Drawable background = viewGroup.getBackground();
        this.e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        b3y b3yVar = new b3y(this, viewGroup.getContext(), viewGroup);
        this.a = b3yVar;
        b3yVar.setVisibility(8);
        b3yVar.setWillNotDraw(true);
        s3x s3xVar = new s3x(this, (byte) 12);
        WeakHashMap weakHashMap = tj20.a;
        lj20.c(b3yVar, s3xVar);
        o430.a(b3yVar, new c3y(this));
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                childAt = null;
                break;
            }
            childAt = viewGroup.getChildAt(childCount);
            if (childAt.isAttachedToWindow() != viewGroup.isAttachedToWindow()) {
                break;
            } else {
                childCount--;
            }
        }
        if (childAt == null) {
            viewGroup.addView(b3yVar, 0);
        } else {
            childAt.addOnAttachStateChangeListener(new d3y(viewGroup, b3yVar));
        }
    }
}
