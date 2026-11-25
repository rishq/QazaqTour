package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q6q extends ek20 {
    public static final SparseIntArray w;
    public final ConstraintLayout s;
    public final ImageView t;
    public final FrameLayout u;
    public long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(R.id.imageviewContainer, 1);
        sparseIntArray.put(R.id.photo_imageview, 2);
        sparseIntArray.put(R.id.selected_layout, 3);
        sparseIntArray.put(R.id.selected_photo_border, 4);
        sparseIntArray.put(R.id.expand_photo, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6q(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 6, null, w);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[1];
        ImageView imageView = (ImageView) objArrL[2];
        FrameLayout frameLayout = (FrameLayout) objArrL[3];
        this.s = constraintLayout;
        this.t = imageView;
        this.u = frameLayout;
        this.v = -1L;
        ((CardView) objArrL[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.v = 0L;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.v = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
