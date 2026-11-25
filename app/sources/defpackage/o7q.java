package defpackage;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o7q extends vb3 {
    public final int e;
    public final int f;
    public final mf0 g;
    public final hpc h;
    public final mnc i;
    public final wyp j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7q(int i, int i2, mf0 mf0Var, hpc hpcVar, mnc mncVar, wyp wypVar) {
        super(hpcVar.a);
        mf0Var.getClass();
        hpcVar.getClass();
        mncVar.getClass();
        this.e = i;
        this.f = i2;
        this.g = mf0Var;
        this.h = hpcVar;
        this.i = mncVar;
        this.j = wypVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        qmc qmcVar = (qmc) dj20Var;
        qmcVar.getClass();
        ari ariVar = new ari(this.j, Integer.valueOf(i));
        smc smcVar = (smc) qmcVar;
        smcVar.t = ariVar;
        synchronized (smcVar) {
            smcVar.x |= 1;
        }
        smcVar.m(7);
        smcVar.p();
        ImageView imageView = qmcVar.s;
        imageView.getClass();
        oy2.R(imageView, new String[]{this.h.f}, null, null, null, null, null, null, null, null, null, 4094);
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_photo_gallery_item_v2;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = qmc.u;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        qmc qmcVar = (qmc) ek20.c(null, view, R.layout.feed_photo_gallery_item_v2);
        s7j.U(qmcVar, this.i.a());
        return qmcVar;
    }

    @Override // defpackage.ub3
    public final void n(o8f o8fVar) {
        int absoluteAdapterPosition = o8fVar.getAbsoluteAdapterPosition();
        hpc hpcVar = this.h;
        if (hpcVar.g.equals(jpc.b)) {
            wic wicVar = this.i.i;
            double d = hpcVar.e;
            String createdAt = hpcVar.getCreatedAt();
            long remoteId = hpcVar.d.getRemoteId();
            long j = hpcVar.b;
            mf0 mf0Var = this.g;
            mf0Var.getClass();
            wicVar.getClass();
            wicVar.a.b(new e95(this.f, String.valueOf(this.c), mf0Var, absoluteAdapterPosition, Double.valueOf(d), createdAt, String.valueOf(remoteId), String.valueOf(j), this.e));
        }
    }
}
