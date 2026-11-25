package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pmc extends ek20 {
    public static final /* synthetic */ int u = 0;
    public final RecyclerView s;
    public long t;

    public pmc(y68 y68Var, View view, RecyclerView recyclerView) {
        super(y68Var, view, 0);
        this.s = recyclerView;
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.t;
            this.t = 0L;
        }
        if ((j & 1) != 0) {
            RecyclerView recyclerView = this.s;
            vbh.f(recyclerView, recyclerView.getResources().getDimension(R.dimen.space_16));
            RecyclerView recyclerView2 = this.s;
            vbh.h(recyclerView2, recyclerView2.getResources().getDimension(R.dimen.space_16));
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.t != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.t = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
