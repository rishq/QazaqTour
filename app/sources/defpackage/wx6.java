package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wx6 extends ek20 {
    public static final c9j w;
    public static final SparseIntArray x;
    public final rpj s;
    public final View t;
    public final a1z u;
    public long v;

    static {
        c9j c9jVar = new c9j(6);
        w = c9jVar;
        c9jVar.w(0, new int[]{2}, new int[]{R.layout.toolbar}, new String[]{"toolbar"});
        c9jVar.w(1, new int[]{3}, new int[]{R.layout.map_bottom_sheet}, new String[]{"map_bottom_sheet"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.mapFragment, 4);
        sparseIntArray.put(R.id.shadowBottomSheet, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx6(View view) {
        super(null, view, 2);
        Object[] objArrL = ek20.l(view, 6, w, x);
        rpj rpjVar = (rpj) objArrL[3];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrL[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        View view2 = (View) objArrL[5];
        a1z a1zVar = (a1z) objArrL[2];
        this.s = rpjVar;
        this.t = view2;
        this.u = a1zVar;
        this.v = -1L;
        if (rpjVar != null) {
            rpjVar.i = this;
        }
        coordinatorLayout.setTag(null);
        constraintLayout.setTag(null);
        if (a1zVar != null) {
            a1zVar.i = this;
        }
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.v = 0L;
        }
        this.u.e();
        this.s.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.v != 0) {
                    return true;
                }
                return this.u.h() || this.s.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.v = 4L;
        }
        this.u.j();
        this.s.j();
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.v |= 1;
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.v |= 2;
        }
        return true;
    }

    @Override // defpackage.ek20
    public final void s(l8i l8iVar) {
        super.s(l8iVar);
        this.u.s(l8iVar);
        this.s.s(l8iVar);
    }
}
