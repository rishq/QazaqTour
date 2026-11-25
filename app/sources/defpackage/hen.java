package defpackage;

import android.util.SparseIntArray;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hen extends gen {
    public static final c9j x;
    public static final SparseIntArray y;
    public long w;

    static {
        c9j c9jVar = new c9j(3);
        x = c9jVar;
        c9jVar.w(0, new int[]{1}, new int[]{R.layout.null_state}, new String[]{"null_state"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.alignmentGuideline, 2);
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        pen penVar = this.t;
        nen nenVar = this.u;
        long j2 = 10 & j;
        if ((j & 12) != 0) {
            this.s.v(nenVar);
        }
        if (j2 != 0) {
            this.s.w(penVar);
        }
        this.s.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.w != 0) {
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
            this.w = 8L;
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
            this.w |= 1;
        }
        return true;
    }

    @Override // defpackage.ek20
    public final void s(l8i l8iVar) {
        super.s(l8iVar);
        this.s.s(l8iVar);
    }

    @Override // defpackage.gen
    public final void u(nen nenVar) {
        this.u = nenVar;
        synchronized (this) {
            this.w |= 4;
        }
        m(16);
        p();
    }

    @Override // defpackage.gen
    public final void v(pen penVar) {
        this.t = penVar;
        synchronized (this) {
            this.w |= 2;
        }
        m(21);
        p();
    }
}
