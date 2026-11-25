package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.flyover.FlyoverAnimationView;
import com.qazaqtour.trails.ui.flyoverroutedetails.FlyoverRouteDetailsComponent;
import com.qazaqtour.trails.ui.playpause.PlayPauseComponent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class om00 extends nm00 {
    public static final SparseIntArray A;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.flyoverAnimationView, 1);
        sparseIntArray.put(R.id.loadingMapCover, 2);
        sparseIntArray.put(R.id.back_button, 3);
        sparseIntArray.put(R.id.loadingBar, 4);
        sparseIntArray.put(R.id.flyover_route_details, 5);
        sparseIntArray.put(R.id.play_pause_card, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public om00(View view) {
        Object[] objArrL = ek20.l(view, 7, null, A);
        super(null, view, (ImageButton) objArrL[3], (FlyoverAnimationView) objArrL[1], (FlyoverRouteDetailsComponent) objArrL[5], (ProgressBar) objArrL[4], (View) objArrL[2], (PlayPauseComponent) objArrL[6]);
        this.z = -1L;
        ((ConstraintLayout) objArrL[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.z = 0L;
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
            this.z = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
