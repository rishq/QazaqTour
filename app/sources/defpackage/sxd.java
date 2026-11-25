package defpackage;

import android.util.SparseIntArray;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sxd extends rxd {
    public static final SparseIntArray B;
    public long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.nullStateContainer, 4);
        sparseIntArray.put(R.id.appBarLayout, 5);
        sparseIntArray.put(R.id.toolbar, 6);
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        int i;
        int iQ;
        synchronized (this) {
            j = this.A;
            this.A = 0L;
        }
        xme xmeVar = this.y;
        yqi yqiVar = this.x;
        int iQ2 = 0;
        if ((23 & j) != 0) {
            if ((j & 21) != 0) {
                g1s g1sVar = xmeVar != null ? (g1s) xmeVar.c : null;
                bb20.N0(this, 0, g1sVar);
                iQ = ek20.q(g1sVar != null ? (Integer) g1sVar.b.getValue() : null);
            } else {
                iQ = 0;
            }
            if ((j & 22) != 0) {
                g1s g1sVar2 = xmeVar != null ? (g1s) xmeVar.d : null;
                bb20.N0(this, 1, g1sVar2);
                iQ2 = ek20.q(g1sVar2 != null ? (Integer) g1sVar2.b.getValue() : null);
            }
            i = iQ2;
            iQ2 = iQ;
        } else {
            i = 0;
        }
        long j2 = 24 & j;
        if ((21 & j) != 0) {
            this.s.setVisibility(iQ2);
        }
        if ((j & 22) != 0) {
            this.t.setVisibility(i);
        }
        if (j2 != 0) {
            this.u.setOnRefreshListener(yqiVar);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.A = 16L;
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
                this.A |= 1;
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
            this.A |= 2;
        }
        return true;
    }
}
