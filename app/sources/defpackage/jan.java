package defpackage;

import android.view.View;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jan implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ jan(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        List list;
        ir10 ir10Var;
        ir10 ir10Var2;
        ir10 ir10Var3;
        byte b = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ian ianVar = (ian) obj4;
                y7n y7nVar = (y7n) obj3;
                qig qigVar = (qig) obj2;
                r7n r7nVar = (r7n) obj;
                if (ianVar == null || (list = ianVar.a) == null || list.size() != 1) {
                    y7nVar.b(r7nVar);
                    qigVar.getClass();
                    y7nVar.b.c.a(qigVar);
                } else {
                    long jLongValue = ((Number) CollectionsKt.U(list)).longValue();
                    y7nVar.getClass();
                    qigVar.getClass();
                    tcn tcnVar = y7nVar.b;
                    ((b55) ((lnc) tcnVar.b.c)).a.D(jLongValue, null);
                    t7n t7nVar = qigVar.b;
                    p7n p7nVar = t7nVar instanceof p7n ? (p7n) t7nVar : null;
                    mr10 mr10VarF = p7nVar != null ? p7nVar.f() : null;
                    lr10 lr10Var = mr10VarF instanceof lr10 ? (lr10) mr10VarF : null;
                    int i = qigVar.a;
                    kr10 kr10Var = lr10Var != null ? lr10Var.e : null;
                    rcn rcnVar = tcnVar.c;
                    sf0 sf0Var = sf0.NotificationPage;
                    sf0Var.getClass();
                    rcnVar.a.b(new na5(-1L, kr10Var != null ? rcn.d(kr10Var, rcnVar.d) : null, Long.valueOf(i), (kr10Var == null || (ir10Var3 = kr10Var.a) == null) ? null : ir10Var3.a, (kr10Var == null || (ir10Var2 = kr10Var.a) == null) ? null : Double.valueOf(ir10Var2.d), (kr10Var == null || (ir10Var = kr10Var.a) == null) ? null : ir10Var.c, sf0Var, jLongValue));
                }
                break;
            default:
                efl eflVar = (efl) obj4;
                gbz gbzVar = (gbz) obj2;
                iiq iiqVar = (iiq) obj;
                m2b m2bVar = (m2b) ((zhq) obj3);
                if (m2bVar.u(29)) {
                    yr8 yr8Var = (yr8) m2bVar.t();
                    yr8Var.getClass();
                    xr8 xr8Var = new xr8(yr8Var);
                    xr8Var.e(new vez(gbzVar, sfg.z(Integer.valueOf(iiqVar.b))));
                    xr8Var.i(iiqVar.a.b.c, false);
                    m2bVar.O(xr8Var.a());
                    eflVar.l(iiqVar.c);
                    ((kiq) eflVar.c).s.dismiss();
                    break;
                }
                break;
        }
    }
}
