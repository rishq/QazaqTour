package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z9k extends ek20 {
    public static final SparseIntArray t;
    public long s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        t = sparseIntArray;
        sparseIntArray.put(R.id.trailCountLoadingSwitcher, 1);
        sparseIntArray.put(R.id.searchResultBottomSheetText, 2);
        sparseIntArray.put(R.id.loadingAnim, 3);
        sparseIntArray.put(R.id.homepageTrailListRecycler, 4);
        sparseIntArray.put(R.id.noResultsVisibilityGroup, 5);
        sparseIntArray.put(R.id.noTrailsTitle, 6);
        sparseIntArray.put(R.id.trailListMidGuide, 7);
        sparseIntArray.put(R.id.noTrailsMessage, 8);
        sparseIntArray.put(R.id.showOtherResultsButton, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9k(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 10, null, t);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        this.s = -1L;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.s = 0L;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.s != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.s = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
