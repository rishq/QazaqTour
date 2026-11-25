package defpackage;

import android.util.SparseIntArray;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i25 extends h25 {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.shimmerAvatarImage, 4);
        sparseIntArray.put(R.id.twoLinesOne, 5);
        sparseIntArray.put(R.id.twoLinesTwo, 6);
        sparseIntArray.put(R.id.threeLinesOne, 7);
        sparseIntArray.put(R.id.threeLinesTwo, 8);
        sparseIntArray.put(R.id.threeLinesThree, 9);
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        int i;
        int i2;
        int i3;
        synchronized (this) {
            j = this.C;
            this.C = 0L;
        }
        j25 j25Var = this.A;
        long j2 = j & 3;
        if (j2 == 0 || j25Var == null) {
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            i = j25Var.b;
            i2 = j25Var.d;
            i3 = j25Var.c;
        }
        if (j2 != 0) {
            this.s.setVisibility(i);
            this.u.setVisibility(i2);
            this.y.setVisibility(i3);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.C = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
