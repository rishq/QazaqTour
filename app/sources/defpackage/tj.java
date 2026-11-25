package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tj extends ek20 {
    public static final c9j y;
    public static final SparseIntArray z;
    public final ComposeView s;
    public final ComposeView t;
    public final wcs u;
    public xcs v;
    public final awd w;
    public long x;

    static {
        c9j c9jVar = new c9j(5);
        y = c9jVar;
        c9jVar.w(0, new int[]{1, 2}, new int[]{R.layout.fragment_container, R.layout.recording_detail_toolbar}, new String[]{"fragment_container", "recording_detail_toolbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.toastContainer, 3);
        sparseIntArray.put(R.id.bottomSheetContainer, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj(View view) {
        super(null, view, 2);
        Object[] objArrL = ek20.l(view, 5, y, z);
        ComposeView composeView = (ComposeView) objArrL[4];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrL[0];
        ComposeView composeView2 = (ComposeView) objArrL[3];
        wcs wcsVar = (wcs) objArrL[2];
        this.s = composeView;
        this.t = composeView2;
        this.u = wcsVar;
        this.x = -1L;
        awd awdVar = (awd) objArrL[1];
        this.w = awdVar;
        if (awdVar != null) {
            awdVar.i = this;
        }
        coordinatorLayout.setTag(null);
        if (wcsVar != null) {
            wcsVar.i = this;
        }
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        int iQ;
        synchronized (this) {
            j = this.x;
            this.x = 0L;
        }
        xcs xcsVar = this.v;
        long j2 = 14 & j;
        if (j2 != 0) {
            mtk mtkVar = xcsVar != null ? xcsVar.g : null;
            t(1, mtkVar);
            iQ = ek20.q(mtkVar != null ? (Integer) mtkVar.d() : null);
        } else {
            iQ = 0;
        }
        if ((j & 12) != 0) {
            wcs wcsVar = this.u;
            wcsVar.v = xcsVar;
            synchronized (wcsVar) {
                wcsVar.z |= 32;
            }
            wcsVar.m(56);
            wcsVar.p();
        }
        if (j2 != 0) {
            this.u.d.setVisibility(iQ);
        }
        this.w.e();
        this.u.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.x != 0) {
                    return true;
                }
                return this.w.h() || this.u.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.x = 8L;
        }
        this.w.j();
        this.u.j();
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 1;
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
            this.x |= 2;
        }
        return true;
    }

    @Override // defpackage.ek20
    public final void s(l8i l8iVar) {
        super.s(l8iVar);
        this.w.s(l8iVar);
        this.u.s(l8iVar);
    }

    public final void u(xcs xcsVar) {
        this.v = xcsVar;
        synchronized (this) {
            this.x |= 4;
        }
        m(52);
        p();
    }
}
