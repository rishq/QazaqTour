package defpackage;

import android.view.View;
import androidx.recyclerview.widget.f;
import androidx.recyclerview.widget.h;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vci {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;
    public boolean l;

    public final void a(View view) {
        int layoutPosition;
        int size = this.k.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((h) this.k.get(i2)).itemView;
            vjs vjsVar = (vjs) view3.getLayoutParams();
            if (view3 != view && !vjsVar.b.isRemoved() && (layoutPosition = (vjsVar.b.getLayoutPosition() - this.d) * this.e) >= 0 && layoutPosition < i) {
                view2 = view3;
                if (layoutPosition == 0) {
                    break;
                } else {
                    i = layoutPosition;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((vjs) view2.getLayoutParams()).b.getLayoutPosition();
        }
    }

    public final View b(f fVar) {
        List list = this.k;
        if (list == null) {
            View view = fVar.k(this.d, Long.MAX_VALUE).itemView;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((h) this.k.get(i)).itemView;
            vjs vjsVar = (vjs) view2.getLayoutParams();
            if (!vjsVar.b.isRemoved() && this.d == vjsVar.b.getLayoutPosition()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
