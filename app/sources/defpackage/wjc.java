package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonFlatMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wjc extends vjc {
    public static final SparseIntArray z;
    public final FrameLayout x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.viewAllLink, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public wjc(View view) {
        Object[] objArrL = ek20.l(view, 4, null, z);
        super(null, view, (RecyclerView) objArrL[2], (TextView) objArrL[1], (DenaliButtonFlatMedium) objArrL[3]);
        this.y = -1L;
        this.s.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrL[0];
        this.x = frameLayout;
        frameLayout.setTag(null);
        this.t.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.y;
            this.y = 0L;
        }
        String str = this.v;
        long j2 = 3 & j;
        if ((j & 2) != 0) {
            RecyclerView recyclerView = this.s;
            vbh.g(recyclerView, recyclerView.getResources().getDimension(R.dimen.space_16));
            RecyclerView recyclerView2 = this.s;
            vbh.h(recyclerView2, recyclerView2.getResources().getDimension(R.dimen.space_24));
        }
        if (j2 != 0) {
            x9j.a0(this.t, str);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.y = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
