package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iyd extends ek20 {
    public static final SparseIntArray x;
    public final ComposeView s;
    public final TextView t;
    public final TextView u;
    public aot v;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.saveFlowRatingMessage, 2);
        sparseIntArray.put(R.id.saveFlowRatingBar, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iyd(View view) {
        super(null, view, 1);
        Object[] objArrL = ek20.l(view, 4, null, x);
        ComposeView composeView = (ComposeView) objArrL[3];
        TextView textView = (TextView) objArrL[1];
        TextView textView2 = (TextView) objArrL[2];
        this.s = composeView;
        this.t = textView;
        this.u = textView2;
        this.w = -1L;
        ((LinearLayout) objArrL[0]).setTag(null);
        textView.setTag(null);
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
        aot aotVar = this.v;
        long j2 = j & 7;
        int iQ = 0;
        if (j2 != 0) {
            mtk mtkVar = aotVar != null ? aotVar.f : null;
            t(0, mtkVar);
            iQ = ek20.q(mtkVar != null ? (Integer) mtkVar.d() : null);
        }
        if (j2 != 0) {
            this.t.setText(iQ);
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
            this.w = 4L;
        }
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
}
