package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ub3 implements t7f {
    public static final AtomicLong d = new AtomicLong(0);
    public y7f b;
    public final long c;

    public ub3(long j) {
        new HashMap();
        this.c = j;
    }

    @Override // defpackage.t7f
    public final int a() {
        return 1;
    }

    public void b(dj20 dj20Var, int i) {
        ((ig) dj20Var).getClass();
    }

    public void c(dj20 dj20Var, int i, List list) {
        b(dj20Var, i);
    }

    public /* bridge */ o8f d(View view) {
        return e(view);
    }

    public o8f e(View view) {
        return new o8f(l(view));
    }

    public Object f(ub3 ub3Var) {
        return null;
    }

    @Override // defpackage.t7f
    public final void g(y7f y7fVar) {
        this.b = y7fVar;
    }

    @Override // defpackage.t7f
    public final ub3 getItem(int i) {
        if (i == 0) {
            return this;
        }
        wg3.m(d6e.h(i, "Wanted item at position ", " but an Item is a Group of size 1"));
        return null;
    }

    public int h() {
        return 0;
    }

    @Override // defpackage.t7f
    public final void i(y7f y7fVar) {
        this.b = null;
    }

    public int j() {
        return R.layout.activity_card_composable_layout;
    }

    public boolean k(ub3 ub3Var) {
        return equals(ub3Var);
    }

    public dj20 l(View view) {
        view.getClass();
        int i = cf.u;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        cf cfVar = (cf) ek20.c(null, view, R.layout.activity_card_composable_layout);
        cfVar.getClass();
        of ofVar = (of) this;
        l8i l8iVar = ofVar.k;
        l8iVar.getClass();
        cfVar.s(l8iVar);
        z0v.v(view, ofVar.m);
        return cfVar;
    }

    public boolean m(ub3 ub3Var) {
        return j() == ub3Var.j() && this.c == ub3Var.c;
    }

    public void p(o8f o8fVar) {
        o8fVar.a = null;
    }

    public ub3() {
        this(d.decrementAndGet());
    }

    public void n(o8f o8fVar) {
    }

    public void o(o8f o8fVar) {
    }
}
