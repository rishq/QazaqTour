package defpackage;

import android.view.View;
import android.widget.ScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bjc extends ek20 {
    public final /* synthetic */ byte s;
    public final RecyclerView t;
    public long u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bjc(View view, byte b) {
        super(null, view, 0);
        this.s = b;
        switch (b) {
            case 1:
                RecyclerView recyclerView = (RecyclerView) ek20.l(view, 1, null, null)[0];
                this.s = (byte) 1;
                super(null, view, 0);
                this.t = recyclerView;
                this.u = -1L;
                this.t.setTag(null);
                view.setTag(R.id.dataBinding, this);
                j();
                break;
            default:
                Object[] objArrL = ek20.l(view, 2, null, null);
                RecyclerView recyclerView2 = (RecyclerView) objArrL[1];
                ScrollView scrollView = (ScrollView) objArrL[0];
                this.t = recyclerView2;
                this.u = -1L;
                recyclerView2.setTag(null);
                scrollView.setTag(null);
                view.setTag(R.id.dataBinding, this);
                j();
                break;
        }
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        switch (this.s) {
            case 0:
                synchronized (this) {
                    j = this.u;
                    this.u = 0L;
                    break;
                }
                if ((j & 1) != 0) {
                    RecyclerView recyclerView = this.t;
                    vbh.g(recyclerView, recyclerView.getResources().getDimension(R.dimen.space_16));
                    return;
                }
                return;
            default:
                synchronized (this) {
                    this.u = 0L;
                    break;
                }
                return;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        switch (this.s) {
            case 0:
                synchronized (this) {
                    try {
                        return this.u != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.u != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        switch (this.s) {
            case 0:
                synchronized (this) {
                    this.u = 1L;
                    break;
                }
                p();
                return;
            default:
                synchronized (this) {
                    this.u = 2L;
                    break;
                }
                p();
                return;
        }
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        switch (this.s) {
        }
        return false;
    }
}
