package defpackage;

import android.util.SparseIntArray;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kbn extends jbn {
    public static final SparseIntArray x;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.guidelineStart, 3);
        sparseIntArray.put(R.id.guidelineEnd, 4);
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        String str;
        int i;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        wan wanVar = this.u;
        long j2 = j & 3;
        if (j2 == 0 || wanVar == null) {
            str = null;
            i = 0;
        } else {
            str = wanVar.c;
            i = 8;
        }
        if (j2 != 0) {
            this.s.getClass();
            this.s.setVisibility(i);
            x9j.a0(this.t, str);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.w = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
