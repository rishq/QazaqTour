package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import com.facebook.shimmer.ShimmerFrameLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c16 extends vb3 {
    public final d16 e;
    public final l8i f;
    public final Function1 g;

    public c16(d16 d16Var, l8i l8iVar, Function1 function1) {
        super(d16Var.c);
        this.e = d16Var;
        this.f = l8iVar;
        this.g = function1;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        l55 l55Var = (l55) dj20Var;
        l55Var.getClass();
        m55 m55Var = (m55) l55Var;
        m55Var.y = this.e.b;
        synchronized (m55Var) {
            m55Var.E |= 1;
        }
        m55Var.m(23);
        m55Var.p();
        m55Var.z = Integer.valueOf(this.e.a);
        synchronized (m55Var) {
            m55Var.E |= 8;
        }
        m55Var.m(48);
        m55Var.p();
        m55Var.B = this.e.d;
        synchronized (m55Var) {
            m55Var.E |= 2;
        }
        m55Var.m(5);
        m55Var.p();
        m55Var.A = new zqi(new in3(this, (byte) 19));
        synchronized (m55Var) {
            m55Var.E |= 4;
        }
        m55Var.m(7);
        m55Var.p();
        boolean z = this.e.e;
        ShimmerFrameLayout shimmerFrameLayout = l55Var.t;
        if (z) {
            shimmerFrameLayout.d();
            l55Var.u.d();
            l55Var.w.d();
        } else {
            shimmerFrameLayout.a();
            l55Var.u.a();
            l55Var.w.a();
        }
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.community_connection_integration_item;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        c16 c16Var = ub3Var instanceof c16 ? (c16) ub3Var : null;
        return Intrinsics.f(c16Var != null ? c16Var.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = l55.C;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        l55 l55Var = (l55) ek20.c(null, view, R.layout.community_connection_integration_item);
        s7j.U(l55Var, this.f);
        return l55Var;
    }
}
