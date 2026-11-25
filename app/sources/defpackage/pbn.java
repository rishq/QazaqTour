package defpackage;

import android.util.SparseIntArray;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pbn extends obn {
    public static final SparseIntArray y;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.guidelineStart, 3);
        sparseIntArray.put(R.id.guidelineEnd, 4);
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        boolean z;
        String str;
        synchronized (this) {
            j = this.x;
            this.x = 0L;
        }
        xan xanVar = this.v;
        long j2 = j & 3;
        if (j2 == 0 || xanVar == null) {
            z = false;
            str = null;
        } else {
            z = xanVar.d;
            str = xanVar.c;
        }
        if (j2 != 0) {
            x9j.a0(this.s, str);
            AppCompatCheckBox appCompatCheckBox = this.t;
            if (appCompatCheckBox.isChecked() != z) {
                appCompatCheckBox.setChecked(z);
            }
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
            this.x = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
