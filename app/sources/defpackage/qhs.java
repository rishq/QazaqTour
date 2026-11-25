package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qhs extends ek20 {
    public static final SparseIntArray u;
    public final RecyclerView s;
    public long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(R.id.photoWidgetTitle, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qhs(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 3, null, u);
        RecyclerView recyclerView = (RecyclerView) objArrL[1];
        this.s = recyclerView;
        this.t = -1L;
        ((ConstraintLayout) objArrL[0]).setTag(null);
        recyclerView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.t;
            this.t = 0L;
        }
        if ((j & 1) != 0) {
            RecyclerView recyclerView = this.s;
            vbh.g(recyclerView, recyclerView.getResources().getDimension(R.dimen.space_8));
            RecyclerView recyclerView2 = this.s;
            vbh.h(recyclerView2, recyclerView2.getResources().getDimension(R.dimen.add_photo_widget_ends_margin));
            RecyclerView recyclerView3 = this.s;
            vbh.f(recyclerView3, recyclerView3.getResources().getDimension(R.dimen.add_photo_widget_ends_margin));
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
