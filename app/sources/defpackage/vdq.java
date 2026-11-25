package defpackage;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vdq extends udq {
    public static final c9j x;
    public long w;

    static {
        c9j c9jVar = new c9j(3);
        x = c9jVar;
        c9jVar.w(0, new int[]{2}, new int[]{R.layout.toolbar}, new String[]{"toolbar"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vdq(View view) {
        Object[] objArrL = ek20.l(view, 3, x, null);
        super(null, view, (RecyclerView) objArrL[1], (a1z) objArrL[2]);
        this.w = -1L;
        this.s.setTag(null);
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
        long j;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        n35 n35Var = this.u;
        long j2 = j & 14;
        List list = null;
        if (j2 != 0) {
            mtk mtkVar = n35Var != null ? (mtk) n35Var.f : null;
            t(1, mtkVar);
            if (mtkVar != null) {
                list = (List) mtkVar.d();
            }
        }
        if (j2 != 0) {
            c5q.s(this.s, list);
        }
        this.t.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.w != 0) {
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
            this.w = 8L;
        }
        this.t.j();
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.w |= 1;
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
            this.w |= 2;
        }
        return true;
    }

    @Override // defpackage.ek20
    public final void s(l8i l8iVar) {
        super.s(l8iVar);
        this.t.s(l8iVar);
    }
}
