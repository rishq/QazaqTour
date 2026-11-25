package defpackage;

import android.util.SparseIntArray;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.snackbar.SnackbarView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xxd extends wxd {
    public static final SparseIntArray y;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.feed_recycler, 3);
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.x;
            this.x = 0L;
        }
        yqi yqiVar = this.v;
        long j2 = 3 & j;
        if ((j & 2) != 0) {
            SnackbarView snackbarView = this.s;
            snackbarView.setDrawableStart(cn1.Q(snackbarView.getContext(), R.drawable.ic_denali_error));
        }
        if (j2 != 0) {
            this.u.setOnRefreshListener(yqiVar);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.x = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
