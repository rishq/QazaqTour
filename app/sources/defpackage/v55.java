package defpackage;

import android.util.SparseIntArray;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.e;
import com.alltrails.alltrails.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v55 extends u55 {
    public static final SparseIntArray A;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.connectionsAppBarLayout, 3);
        sparseIntArray.put(R.id.toolbar, 4);
        sparseIntArray.put(R.id.connectionsRefreshContainer, 5);
        sparseIntArray.put(R.id.errorSnackbar, 6);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Code duplicated, block: B:37:0x0078  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        boolean zR;
        List list;
        List list2;
        synchronized (this) {
            j = this.z;
            j2 = 0;
            this.z = 0L;
        }
        pl40 pl40Var = this.x;
        if ((31 & j) != 0) {
            if ((j & 25) == 0) {
                list2 = null;
            } else {
                i5n i5nVar = pl40Var != null ? (i5n) pl40Var.c : null;
                t(0, i5nVar);
                if (i5nVar != null) {
                    list2 = (List) i5nVar.d();
                } else {
                    list2 = null;
                }
            }
            if ((j & 26) != 0) {
                mgl mglVar = pl40Var != null ? (mgl) pl40Var.e : null;
                t(1, mglVar);
                zR = ek20.r(mglVar != null ? (Boolean) mglVar.d() : null);
            } else {
                zR = false;
            }
            if ((j & 28) == j2) {
                list = null;
            } else {
                i5n i5nVar2 = pl40Var != null ? (i5n) pl40Var.d : null;
                t(2, i5nVar2);
                if (i5nVar2 != null) {
                    list = (List) i5nVar2.d();
                } else {
                    list = null;
                }
            }
        } else {
            j2 = 0;
            zR = false;
            list = null;
            list2 = null;
        }
        if ((25 & j) != j2) {
            c5q.s(this.s, list2);
        }
        if ((j & 28) != j2) {
            RecyclerView recyclerView = this.v;
            recyclerView.getClass();
            c adapter = recyclerView.getAdapter();
            w7f w7fVar = adapter instanceof w7f ? (w7f) adapter : null;
            if (w7fVar == null) {
                w7fVar = new w7f();
                recyclerView.setAdapter(w7fVar);
            }
            w7fVar.k(list != null ? list : y9a.b, false);
            e layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.y0(0);
            }
        }
        if ((16 & j) != j2) {
            RecyclerView recyclerView2 = this.v;
            s2j.Q(recyclerView2, recyclerView2.getResources().getDimension(R.dimen.list_trailing_spacing));
            RecyclerView recyclerView3 = this.v;
            s2j.R(recyclerView3, recyclerView3.getResources().getDimension(R.dimen.space_16));
        }
        if ((j & 26) != j2) {
            RecyclerView recyclerView4 = this.v;
            recyclerView4.getClass();
            if (!zR) {
                if (recyclerView4.getVisibility() != 0) {
                    return;
                }
                recyclerView4.animate().alpha(0.0f).setDuration(300L).setListener(new bc(recyclerView4, (byte) 6));
            } else {
                if (recyclerView4.getVisibility() == 0) {
                    return;
                }
                recyclerView4.setAlpha(0.0f);
                recyclerView4.setVisibility(0);
                recyclerView4.animate().alpha(1.0f).setDuration(300L).setListener(null);
            }
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.z = 16L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 2;
            }
            return true;
        }
        if (i != 2) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 4;
        }
        return true;
    }
}
