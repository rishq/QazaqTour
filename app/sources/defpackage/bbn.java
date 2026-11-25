package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bbn extends abn {
    public static final SparseIntArray x;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.guidelineStart, 2);
        sparseIntArray.put(R.id.guidelineEnd, 3);
        sparseIntArray.put(R.id.image_alert, 4);
        sparseIntArray.put(R.id.text_description, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bbn(View view) {
        Object[] objArrL = ek20.l(view, 6, null, x);
        super(null, view, (TextView) objArrL[5], (TextView) objArrL[1]);
        this.w = -1L;
        ((ConstraintLayout) objArrL[0]).setTag(null);
        this.t.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        uan uanVar = this.u;
        long j2 = j & 3;
        String str = (j2 == 0 || uanVar == null) ? null : uanVar.c;
        if (j2 != 0) {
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
