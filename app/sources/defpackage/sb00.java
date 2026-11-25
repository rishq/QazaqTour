package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.map.MapDownloadIndicatorView;
import com.alltrails.denali.view.DenaliLinkPrimarySmall;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sb00 extends rb00 {
    public static final SparseIntArray G;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.miniCardConstraintLayout, 1);
        sparseIntArray.put(R.id.trailMiniCardImage, 2);
        sparseIntArray.put(R.id.trailMiniCardCompletedBadge, 3);
        sparseIntArray.put(R.id.trailMiniCardDismissIcon, 4);
        sparseIntArray.put(R.id.trailMiniCardSaveIcon, 5);
        sparseIntArray.put(R.id.trailMiniCardTitle, 6);
        sparseIntArray.put(R.id.trailMiniCardLocation, 7);
        sparseIntArray.put(R.id.trailMiniCardDifficultyAndRating, 8);
        sparseIntArray.put(R.id.trailMiniCardDifficultyIcon, 9);
        sparseIntArray.put(R.id.trailMiniCardStats, 10);
        sparseIntArray.put(R.id.trailMiniCardDownloadIcon, 11);
        sparseIntArray.put(R.id.trailMiniCardCloseButton, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public sb00(View view) {
        Object[] objArrL = ek20.l(view, 13, null, G);
        super(null, view, (DenaliLinkPrimarySmall) objArrL[12], (ImageView) objArrL[3], (TextView) objArrL[8], (ImageView) objArrL[9], (ImageView) objArrL[4], (MapDownloadIndicatorView) objArrL[11], (ImageView) objArrL[2], (TextView) objArrL[7], (ImageView) objArrL[5], (TextView) objArrL[10], (TextView) objArrL[6], (CardView) objArrL[0]);
        this.F = -1L;
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.F = 0L;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.F = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
