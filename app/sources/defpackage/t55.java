package defpackage;

import android.util.SparseIntArray;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t55 extends s55 {
    public static final SparseIntArray v;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.shimmerThumbnail, 1);
        sparseIntArray.put(R.id.horizontalCenterGuideline, 2);
        sparseIntArray.put(R.id.nameTextShimmer, 3);
        sparseIntArray.put(R.id.subtextShimmer, 4);
        sparseIntArray.put(R.id.loadingButtonSwitcher, 5);
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.u = 0L;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.u != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.u = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
