package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eiz extends ek20 {
    public static final SparseIntArray u;
    public final CardView s;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.shimmerCardBackground, 1);
        sparseIntArray.put(R.id.lowerBackground, 2);
        sparseIntArray.put(R.id.shimmer4, 3);
        sparseIntArray.put(R.id.shimmer3, 4);
        sparseIntArray.put(R.id.shimmer1, 5);
        sparseIntArray.put(R.id.shimmer2, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eiz(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 7, null, u);
        CardView cardView = (CardView) objArrL[0];
        this.s = cardView;
        this.t = -1L;
        this.s.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.t = 0L;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.t != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.t = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
