package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kxd extends jxd {
    public static final c9j w;
    public static final SparseIntArray x;
    public long v;

    static {
        c9j c9jVar = new c9j(3);
        w = c9jVar;
        c9jVar.w(0, new int[]{1}, new int[]{R.layout.toolbar}, new String[]{"toolbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.content_recycler, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public kxd(View view) {
        Object[] objArrL = ek20.l(view, 3, w, x);
        super(null, view, (RecyclerView) objArrL[2], (a1z) objArrL[1]);
        this.v = -1L;
        ((ConstraintLayout) objArrL[0]).setTag(null);
        a1z a1zVar = this.t;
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
        this.t.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.v != 0) {
                    return true;
                }
                return this.t.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.v = 2L;
        }
        this.t.j();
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
            this.v |= 1;
        }
        return true;
    }

    @Override // defpackage.ek20
    public final void s(l8i l8iVar) {
        super.s(l8iVar);
        this.t.s(l8iVar);
    }
}
