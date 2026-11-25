package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import com.alltrails.snackbar.SnackbarView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ayd extends zxd {
    public static final SparseIntArray v;
    public long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.dragHandle, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ayd(View view) {
        Object[] objArrL = ek20.l(view, 4, null, v);
        super(null, view, (SnackbarView) objArrL[2], (RecyclerView) objArrL[1]);
        this.u = -1L;
        this.s.setTag(null);
        ((ConstraintLayout) objArrL[0]).setTag(null);
        this.t.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.u;
            this.u = 0L;
        }
        if ((j & 1) != 0) {
            SnackbarView snackbarView = this.s;
            snackbarView.setDrawableStart(cn1.Q(snackbarView.getContext(), R.drawable.ic_denali_error));
            RecyclerView recyclerView = this.t;
            s2j.R(recyclerView, recyclerView.getResources().getDimension(R.dimen.space_16));
            RecyclerView recyclerView2 = this.t;
            s2j.Q(recyclerView2, recyclerView2.getResources().getDimension(R.dimen.space_24));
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
