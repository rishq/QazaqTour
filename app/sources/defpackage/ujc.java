package defpackage;

import android.util.SparseIntArray;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ujc extends sjc {
    public static final SparseIntArray L;
    public tjc H;
    public tjc I;
    public o55 J;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.connectButtonContainer, 8);
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        boolean z;
        int i;
        boolean z2;
        o55 o55Var;
        int i2;
        int i3;
        String str;
        int iQ;
        tjc tjcVar;
        tjc tjcVar2;
        x73 x73Var;
        synchronized (this) {
            j = this.K;
            j2 = 0;
            this.K = 0L;
        }
        String str2 = this.B;
        String str3 = this.C;
        xu5 xu5Var = this.F;
        xjc xjcVar = this.D;
        Integer num = this.E;
        long j3 = 65 & j;
        long j4 = 66 & j;
        long j5 = 68 & j;
        if (j5 != 0) {
            if (xu5Var != null) {
                i = xu5Var.e;
                z2 = xu5Var.c;
                i3 = xu5Var.g;
                str = xu5Var.k;
                i2 = xu5Var.h;
                z = xu5Var.b;
                x73Var = xu5Var.d;
            } else {
                z = false;
                x73Var = null;
                i = 0;
                z2 = false;
                i2 = 0;
                i3 = 0;
                str = null;
            }
            if (x73Var != null) {
                o55Var = this.J;
                if (o55Var == null) {
                    o55Var = new o55((byte) 1);
                    this.J = o55Var;
                }
                o55Var.c = x73Var;
                z = z;
            } else {
                o55Var = null;
            }
        } else {
            j = j;
            j2 = 0;
            z = false;
            i = 0;
            z2 = false;
            o55Var = null;
            i2 = 0;
            i3 = 0;
            str = null;
        }
        long j6 = j & 72;
        if (j6 == j2 || xjcVar == null) {
            num = num;
            iQ = 0;
            tjcVar = null;
            tjcVar2 = null;
        } else {
            tjc tjcVar3 = this.H;
            if (tjcVar3 == null) {
                tjcVar3 = new tjc((byte) 1);
                this.H = tjcVar3;
            }
            tjcVar3.c = xjcVar;
            tjcVar2 = this.I;
            if (tjcVar2 == null) {
                iQ = 0;
                tjcVar2 = new tjc((byte) 0);
                this.I = tjcVar2;
            } else {
                iQ = 0;
            }
            tjcVar2.c = xjcVar;
            tjcVar = tjcVar3;
        }
        long j7 = j & 80;
        if (j7 != j2) {
            iQ = ek20.q(num);
        }
        if (j6 != j2) {
            this.t.setOnClickListener(tjcVar);
            this.y.setOnClickListener(tjcVar);
            this.A.setOnClickListener(tjcVar2);
        }
        if (j5 != 0) {
            al6.Y(this.u, i);
            z7j.V(this.u, z);
            x9j.a0(this.x, str);
            this.x.setVisibility(i3);
            f6j.Z(this.x, o55Var, z2);
            x9j.a0(this.z, str);
            this.z.setVisibility(i2);
            f6j.Z(this.z, o55Var, z2);
        }
        if (j4 != 0) {
            x9j.a0(this.v, str3);
        }
        if (j3 != 0) {
            x9j.a0(this.w, str2);
        }
        if (j7 != j2) {
            this.A.setVisibility(iQ);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.K = 64L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }

    @Override // defpackage.sjc
    public final void u(xu5 xu5Var) {
        this.F = xu5Var;
        synchronized (this) {
            this.K |= 4;
        }
        m(11);
        p();
    }

    @Override // defpackage.sjc
    public final void v(Integer num) {
        this.E = num;
        synchronized (this) {
            this.K |= 16;
        }
        m(14);
        p();
    }

    @Override // defpackage.sjc
    public final void w(xjc xjcVar) {
        this.D = xjcVar;
        synchronized (this) {
            this.K |= 8;
        }
        m(16);
        p();
    }

    @Override // defpackage.sjc
    public final void x(String str) {
        this.B = str;
        synchronized (this) {
            this.K |= 1;
        }
        m(22);
        p();
    }

    @Override // defpackage.sjc
    public final void y(String str) {
        this.C = str;
        synchronized (this) {
            this.K |= 2;
        }
        m(45);
        p();
    }
}
