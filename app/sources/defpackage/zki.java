package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zki extends ek20 {
    public static final c9j u;
    public static final SparseIntArray v;
    public final fzf s;
    public long t;

    static {
        c9j c9jVar = new c9j(4);
        u = c9jVar;
        c9jVar.w(1, new int[]{2}, new int[]{R.layout.homepage_map_bottom_sheet}, new String[]{"homepage_map_bottom_sheet"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(R.id.mapRootView, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zki(View view) {
        super(null, view, 1);
        Object[] objArrL = ek20.l(view, 4, u, v);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrL[1];
        fzf fzfVar = (fzf) objArrL[2];
        this.s = fzfVar;
        this.t = -1L;
        coordinatorLayout.setTag(null);
        ((ConstraintLayout) objArrL[0]).setTag(null);
        if (fzfVar != null) {
            fzfVar.i = this;
        }
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.t = 0L;
        }
        this.s.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.t != 0) {
                    return true;
                }
                return this.s.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.t = 2L;
        }
        this.s.j();
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i != 0) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.t |= 1;
        }
        return true;
    }

    @Override // defpackage.ek20
    public final void s(l8i l8iVar) {
        super.s(l8iVar);
        this.s.s(l8iVar);
    }
}
