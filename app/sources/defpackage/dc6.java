package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dc6 extends cc6 {
    public static final SparseIntArray y;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.drag_handle, 1);
        sparseIntArray.put(R.id.radioGroup, 2);
        sparseIntArray.put(R.id.recentlyAddedButton, 3);
        sparseIntArray.put(R.id.nameButton, 4);
        sparseIntArray.put(R.id.downloadedButton, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public dc6(View view) {
        Object[] objArrL = ek20.l(view, 6, null, y);
        RadioButton radioButton = (RadioButton) objArrL[5];
        super(null, view, radioButton, (RadioButton) objArrL[4], (RadioGroup) objArrL[2], (RadioButton) objArrL[3]);
        this.x = -1L;
        ((LinearLayout) objArrL[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.x = 0L;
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
            this.x = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
