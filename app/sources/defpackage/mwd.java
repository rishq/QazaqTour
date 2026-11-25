package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mwd extends lwd implements o4o {
    public static final SparseIntArray D;
    public final q4o A;
    public final q4o B;
    public long C;
    public final q4o y;
    public final q4o z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.title, 5);
        sparseIntArray.put(R.id.networkTitle, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public mwd(View view) {
        Object[] objArrL = ek20.l(view, 7, null, D);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[1];
        RadioButton radioButton = (RadioButton) objArrL[2];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrL[3];
        RadioButton radioButton2 = (RadioButton) objArrL[4];
        super(null, view, constraintLayout, radioButton, constraintLayout2, radioButton2);
        this.C = -1L;
        ((ConstraintLayout) objArrL[0]).setTag(null);
        this.s.setTag(null);
        this.t.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.y = new q4o(this, 4, (byte) 0);
        this.z = new q4o(this, 1, (byte) 0);
        this.A = new q4o(this, 3, (byte) 0);
        this.B = new q4o(this, 2, (byte) 0);
        j();
    }

    @Override // defpackage.o4o
    public final void a(int i) {
        skd skdVar;
        if (i == 1) {
            skd skdVar2 = this.w;
            if (skdVar2 != null) {
                skdVar2.c(r4g.BASIC);
                return;
            }
            return;
        }
        if (i == 2) {
            skd skdVar3 = this.w;
            if (skdVar3 != null) {
                skdVar3.c(r4g.BASIC);
                return;
            }
            return;
        }
        if (i != 3) {
            if (i == 4 && (skdVar = this.w) != null) {
                skdVar.c(r4g.BODY);
                return;
            }
            return;
        }
        skd skdVar4 = this.w;
        if (skdVar4 != null) {
            skdVar4.c(r4g.BODY);
        }
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        boolean zR;
        boolean zR2;
        synchronized (this) {
            j = this.C;
            j2 = 0;
            this.C = 0L;
        }
        skd skdVar = this.w;
        boolean zR3 = false;
        if ((31 & j) != 0) {
            if ((j & 25) != 0) {
                g1s g1sVar = skdVar != null ? (g1s) skdVar.d : null;
                bb20.N0(this, 0, g1sVar);
                zR2 = ek20.r(g1sVar != null ? (Boolean) g1sVar.b.getValue() : null);
            } else {
                zR2 = false;
            }
            if ((j & 26) != 0) {
                g1s g1sVar2 = skdVar != null ? (g1s) skdVar.e : null;
                bb20.N0(this, 1, g1sVar2);
                zR = true ^ ek20.r(g1sVar2 != null ? (Boolean) g1sVar2.b.getValue() : null);
            } else {
                zR = false;
            }
            if ((j & 28) != j2) {
                g1s g1sVar3 = skdVar != null ? (g1s) skdVar.c : null;
                bb20.N0(this, 2, g1sVar3);
                zR3 = ek20.r(g1sVar3 != null ? (Boolean) g1sVar3.b.getValue() : null);
            }
        } else {
            j2 = 0;
            zR = false;
            zR2 = false;
        }
        if ((16 & j) != j2) {
            this.s.setOnClickListener(this.z);
            this.t.setOnClickListener(this.B);
            this.u.setOnClickListener(this.A);
            this.v.setOnClickListener(this.y);
        }
        if ((28 & j) != j2) {
            RadioButton radioButton = this.t;
            if (radioButton.isChecked() != zR3) {
                radioButton.setChecked(zR3);
            }
        }
        if ((j & 26) != j2) {
            this.t.setEnabled(zR);
            this.v.setEnabled(zR);
        }
        if ((j & 25) != j2) {
            RadioButton radioButton2 = this.v;
            if (radioButton2.isChecked() != zR2) {
                radioButton2.setChecked(zR2);
            }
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
            this.C = 16L;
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
                this.C |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
            }
            return true;
        }
        if (i != 2) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 4;
        }
        return true;
    }
}
