package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t8n extends vb3 {
    public final d7n e;
    public final tcn f;

    public t8n(int i, d7n d7nVar, tcn tcnVar) {
        super(i);
        this.e = d7nVar;
        this.f = tcnVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        r8n r8nVar = (r8n) dj20Var;
        r8nVar.getClass();
        s8n s8nVar = (s8n) r8nVar;
        s8nVar.w = new ssg(this.e);
        synchronized (s8nVar) {
            s8nVar.y |= 1;
        }
        s8nVar.m(21);
        s8nVar.p();
        r8nVar.s.setOnClickListener(new go(this, (byte) 28));
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.notification_connect;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        t8n t8nVar = ub3Var instanceof t8n ? (t8n) ub3Var : null;
        return Intrinsics.f(t8nVar != null ? t8nVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = r8n.x;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        r8n r8nVar = (r8n) ek20.c(null, view, R.layout.notification_connect);
        s7j.U(r8nVar, this.f.a());
        return r8nVar;
    }
}
