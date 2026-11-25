package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class smc extends qmc {
    public static final SparseIntArray y;
    public final ConstraintLayout v;
    public rmc w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.image, 1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public smc(View view) {
        Object[] objArrL = ek20.l(view, 2, null, y);
        super(null, view, (ImageView) objArrL[1]);
        this.x = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        this.v = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        rmc rmcVar;
        synchronized (this) {
            j = this.x;
            this.x = 0L;
        }
        ari ariVar = this.t;
        long j2 = j & 3;
        if (j2 == 0 || ariVar == null) {
            rmcVar = null;
        } else {
            rmcVar = this.w;
            if (rmcVar == null) {
                rmcVar = new rmc((byte) 0);
                this.w = rmcVar;
            }
            rmcVar.c = ariVar;
        }
        if (j2 != 0) {
            this.v.setOnClickListener(rmcVar);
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
