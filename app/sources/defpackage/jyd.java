package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jyd extends ek20 {
    public static final SparseIntArray A;
    public final ProgressBar s;
    public final ImageView t;
    public final ImageView u;
    public final RecyclerView v;
    public final MotionLayout w;
    public final RecyclerView x;
    public his y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.upscrollPositionGuideline, 2);
        sparseIntArray.put(R.id.shareImageFrame, 3);
        sparseIntArray.put(R.id.shareImage, 4);
        sparseIntArray.put(R.id.shareImageOverlay, 5);
        sparseIntArray.put(R.id.shareImagesRecycler, 6);
        sparseIntArray.put(R.id.shareTargetRecycler, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jyd(View view) {
        super(null, view, 1);
        Object[] objArrL = ek20.l(view, 8, null, A);
        ProgressBar progressBar = (ProgressBar) objArrL[1];
        ImageView imageView = (ImageView) objArrL[4];
        ImageView imageView2 = (ImageView) objArrL[5];
        RecyclerView recyclerView = (RecyclerView) objArrL[6];
        MotionLayout motionLayout = (MotionLayout) objArrL[0];
        RecyclerView recyclerView2 = (RecyclerView) objArrL[7];
        this.s = progressBar;
        this.t = imageView;
        this.u = imageView2;
        this.v = recyclerView;
        this.w = motionLayout;
        this.x = recyclerView2;
        this.z = -1L;
        progressBar.setTag(null);
        motionLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.z;
            this.z = 0L;
        }
        his hisVar = this.y;
        long j2 = j & 13;
        int iQ = 0;
        if (j2 != 0) {
            mtk mtkVar = hisVar != null ? hisVar.f : null;
            t(0, mtkVar);
            iQ = ek20.q(mtkVar != null ? (Integer) mtkVar.d() : null);
        }
        if (j2 != 0) {
            this.s.setVisibility(iQ);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.z = 8L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i != 0) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 1;
        }
        return true;
    }
}
