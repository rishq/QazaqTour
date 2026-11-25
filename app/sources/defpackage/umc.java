package defpackage;

import android.util.SparseIntArray;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class umc extends tmc {
    public static final SparseIntArray y;
    public zb w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.singlePhotoCardView, 2);
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        zb zbVar;
        synchronized (this) {
            j = this.x;
            this.x = 0L;
        }
        u16 u16Var = this.u;
        long j2 = j & 3;
        if (j2 == 0 || u16Var == null) {
            zbVar = null;
        } else {
            zbVar = this.w;
            if (zbVar == null) {
                zbVar = new zb((byte) 6);
                this.w = zbVar;
            }
            zbVar.c = u16Var;
        }
        if (j2 != 0) {
            this.s.setOnClickListener(zbVar);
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
