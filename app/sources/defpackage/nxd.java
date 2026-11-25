package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nxd extends lxd {
    public static final c9j B;
    public static final SparseIntArray C;
    public long A;
    public final TextView x;
    public mxd y;
    public mxd z;

    static {
        c9j c9jVar = new c9j(8);
        B = c9jVar;
        c9jVar.w(0, new int[]{4}, new int[]{R.layout.toolbar}, new String[]{"toolbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.start_guideline, 5);
        sparseIntArray.put(R.id.end_guideline, 6);
        sparseIntArray.put(R.id.preferences_label, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public nxd(View view) {
        Object[] objArrL = ek20.l(view, 8, B, C);
        LinearLayout linearLayout = (LinearLayout) objArrL[3];
        super(null, view, linearLayout, (a1z) objArrL[4], (LinearLayout) objArrL[1]);
        this.A = -1L;
        this.s.setTag(null);
        ((ConstraintLayout) objArrL[0]).setTag(null);
        TextView textView = (TextView) objArrL[2];
        this.x = textView;
        textView.setTag(null);
        a1z a1zVar = this.t;
        if (a1zVar != null) {
            a1zVar.i = this;
        }
        this.u.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        String str;
        mxd mxdVar;
        synchronized (this) {
            j = this.A;
            this.A = 0L;
        }
        tb60 tb60Var = this.v;
        long j2 = 14 & j;
        mxd mxdVar2 = null;
        if (j2 != 0) {
            mtk mtkVar = tb60Var != null ? (mtk) tb60Var.d : null;
            t(1, mtkVar);
            str = mtkVar != null ? (String) mtkVar.d() : null;
            if ((j & 12) == 0 || tb60Var == null) {
                mxdVar = null;
            } else {
                mxdVar2 = this.y;
                if (mxdVar2 == null) {
                    mxdVar2 = new mxd((byte) 1);
                    this.y = mxdVar2;
                }
                mxdVar2.c = tb60Var;
                mxdVar = this.z;
                if (mxdVar == null) {
                    mxdVar = new mxd((byte) 0);
                    this.z = mxdVar;
                }
                mxdVar.c = tb60Var;
            }
        } else {
            str = null;
            mxdVar = null;
        }
        if ((j & 12) != 0) {
            this.s.setOnClickListener(mxdVar2);
            this.u.setOnClickListener(mxdVar);
        }
        if (j2 != 0) {
            x9j.a0(this.x, str);
        }
        this.t.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.A != 0) {
                    return true;
                }
                return this.t.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.A = 8L;
        }
        this.t.j();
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

    @Override // defpackage.ek20
    public final void s(l8i l8iVar) {
        super.s(l8iVar);
        this.t.s(l8iVar);
    }
}
