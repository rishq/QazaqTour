package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vms extends vb3 {
    public final wms e;
    public final o36 f;
    public final l8i g;
    public final hz0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vms(wms wmsVar, o36 o36Var, l8i l8iVar, hz0 hz0Var) {
        super(wmsVar.a);
        hz0Var.getClass();
        this.e = wmsVar;
        this.f = o36Var;
        this.g = l8iVar;
        this.h = hz0Var;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ils ilsVar = (ils) dj20Var;
        ilsVar.getClass();
        Context context = ilsVar.d.getContext();
        this.h.b(new r0h(wj0.Connect));
        ilsVar.t = new zqi(new w8r(this, (byte) 11));
        synchronized (ilsVar) {
            ilsVar.v |= 1;
        }
        ilsVar.m(33);
        ilsVar.p();
        View viewInflate = LayoutInflater.from(context).inflate(this.e.b, (ViewGroup) null);
        ilsVar.s.removeAllViews();
        ilsVar.s.addView(viewInflate);
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.referral_banner_container;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        vms vmsVar = ub3Var instanceof vms ? (vms) ub3Var : null;
        return Intrinsics.f(vmsVar != null ? vmsVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = ils.w;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        ils ilsVar = (ils) ek20.c(null, view, R.layout.referral_banner_container);
        s7j.U(ilsVar, this.g);
        FrameLayout frameLayout = ilsVar.s;
        frameLayout.getClass();
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            k530.j("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            return null;
        }
        vjs vjsVar = (vjs) layoutParams;
        int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.standard_spacing);
        vjsVar.setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        frameLayout.setLayoutParams(vjsVar);
        return ilsVar;
    }
}
