package defpackage;

import android.util.SparseIntArray;
import com.qazaqtour.qazaqtour.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class han extends gan {
    public static final SparseIntArray F;
    public o55 D;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.message, 7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        List list;
        byte b;
        o55 o55Var;
        boolean z;
        int i;
        boolean z2;
        int i2;
        int i3;
        x73 x73Var;
        String str;
        int i4;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        ian ianVar = this.A;
        xu5 xu5Var = this.B;
        long j2 = 5 & j;
        String str2 = null;
        o55 o55Var2 = null;
        int i5 = 0;
        boolean z3 = 0;
        if (j2 == 0 || ianVar == null) {
            list = null;
            b = 0;
        } else {
            b = ianVar.c;
            list = ianVar.a;
        }
        long j3 = j & 6;
        if (j3 != 0) {
            if (xu5Var != null) {
                int i6 = xu5Var.e;
                boolean z4 = xu5Var.c;
                int i7 = xu5Var.g;
                int i8 = xu5Var.j;
                String str3 = xu5Var.k;
                i3 = xu5Var.h;
                boolean z5 = xu5Var.b;
                x73Var = xu5Var.d;
                z = z4;
                i4 = i6;
                z3 = z5;
                str = str3;
                i2 = i8;
                i = i7;
            } else {
                x73Var = null;
                str = null;
                i4 = 0;
                z = false;
                i = 0;
                i2 = 0;
                i3 = 0;
            }
            boolean z6 = !z3;
            if (x73Var != null) {
                o55Var2 = this.D;
                if (o55Var2 == null) {
                    o55Var2 = new o55((byte) 4);
                    this.D = o55Var2;
                }
                o55Var2.c = x73Var;
            }
            z2 = z6 ? 1 : 0;
            i5 = i4;
            o55Var = o55Var2;
            str2 = str;
        } else {
            o55Var = null;
            z = false;
            i = 0;
            z2 = false;
            i2 = 0;
            i3 = 0;
        }
        if (j2 != 0) {
            this.s.setVisibility(b);
            s9j.u(this.y, list);
        }
        if (j3 != 0) {
            al6.Y(this.t, i5);
            this.t.setVisibility(i2);
            x9j.a0(this.w, str2);
            this.w.setVisibility(i);
            f6j.Z(this.w, o55Var, z);
            x9j.a0(this.x, str2);
            this.x.setVisibility(i3);
            f6j.Z(this.x, o55Var, z);
            this.z.setClickable(z2);
            this.z.setFocusable(z2);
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
            this.E = 4L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
