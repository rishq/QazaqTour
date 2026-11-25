package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hwd extends gwd {
    public static final SparseIntArray z;
    public di3 w;
    public di3 x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.toolbarLayout, 3);
        sparseIntArray.put(R.id.space6, 4);
        sparseIntArray.put(R.id.image, 5);
        sparseIntArray.put(R.id.textTitle, 6);
        sparseIntArray.put(R.id.textSubtitle, 7);
        sparseIntArray.put(R.id.space7, 8);
    }

    public hwd(View view) {
        ei eiVar;
        Object[] objArrL = ek20.l(view, 9, null, z);
        TextView textView = (TextView) objArrL[1];
        TextView textView2 = (TextView) objArrL[2];
        Object obj = objArrL[3];
        if (obj != null) {
            Toolbar toolbar = (Toolbar) ((View) obj);
            eiVar = new ei(toolbar, toolbar, (byte) 7);
        } else {
            eiVar = null;
        }
        super(null, view, textView, textView2, eiVar);
        this.y = -1L;
        ((ConstraintLayout) objArrL[0]).setTag(null);
        this.s.setTag(null);
        this.t.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        di3 di3Var;
        zqi zqiVar;
        zqi zqiVar2;
        di3 di3Var2;
        synchronized (this) {
            j = this.y;
            this.y = 0L;
        }
        vge vgeVar = this.v;
        long j2 = j & 3;
        di3 di3Var3 = null;
        if (j2 != 0) {
            if (vgeVar != null) {
                zqiVar = (zqi) vgeVar.d;
                zqiVar2 = (zqi) vgeVar.e;
            } else {
                zqiVar = null;
                zqiVar2 = null;
            }
            if (zqiVar != null) {
                di3Var2 = this.w;
                if (di3Var2 == null) {
                    di3Var2 = new di3((byte) 14);
                    this.w = di3Var2;
                }
                di3Var2.c = zqiVar;
            } else {
                di3Var2 = null;
            }
            if (zqiVar2 != null) {
                di3Var3 = this.x;
                if (di3Var3 == null) {
                    di3Var3 = new di3(HttpConstants.CR);
                    this.x = di3Var3;
                }
                di3Var3.c = zqiVar2;
            }
            di3Var = di3Var3;
            di3Var3 = di3Var2;
        } else {
            di3Var = null;
        }
        if (j2 != 0) {
            this.s.setOnClickListener(di3Var3);
            this.t.setOnClickListener(di3Var);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.y = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }

    @Override // defpackage.gwd
    public final void v(vge vgeVar) {
        this.v = vgeVar;
        synchronized (this) {
            this.y |= 1;
        }
        m(3);
        p();
    }
}
