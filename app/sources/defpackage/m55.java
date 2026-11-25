package defpackage;

import android.util.SparseIntArray;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m55 extends l55 {
    public static final SparseIntArray F;
    public di3 D;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.connectionThumbnailShimmer, 4);
        sparseIntArray.put(R.id.connectionNameShimmer, 5);
        sparseIntArray.put(R.id.connectionButtonShimmer, 6);
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        di3 di3Var;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        String str = this.y;
        String str2 = this.B;
        zqi zqiVar = this.A;
        Integer num = this.z;
        long j2 = 17 & j;
        long j3 = 18 & j;
        long j4 = 20 & j;
        if (j4 == 0 || zqiVar == null) {
            di3Var = null;
        } else {
            di3Var = this.D;
            if (di3Var == null) {
                di3Var = new di3((byte) 3);
                this.D = di3Var;
            }
            di3Var.c = zqiVar;
        }
        long j5 = j & 24;
        int iQ = j5 != 0 ? ek20.q(num) : 0;
        if (j3 != 0) {
            x9j.a0(this.s, str2);
        }
        if (j4 != 0) {
            this.s.setOnClickListener(di3Var);
        }
        if (j5 != 0) {
            this.v.setImageResource(iQ);
        }
        if (j2 != 0) {
            x9j.a0(this.x, str);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.E = 16L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
