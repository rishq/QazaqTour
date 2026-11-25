package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b5t implements hhm {
    public final ozq b;
    public final e6x c;
    public final g1s d;

    public b5t(ozq ozqVar) {
        ozqVar.getClass();
        this.b = ozqVar;
        e6x e6xVarO = al6.O(new c5t(null, c39.SHORT, false));
        this.c = e6xVarO;
        this.d = oo3.s(e6xVarO);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        Object value;
        bpy bpyVar;
        c39 c39Var;
        Object value2;
        c39 c39Var2;
        Object value3;
        cpy cpyVarE;
        c39 c39Var3;
        fhmVar.getClass();
        if (fhmVar instanceof y3t) {
            y3t y3tVar = (y3t) fhmVar;
            boolean z = y3tVar instanceof v3t;
            ozq ozqVar = this.b;
            a5t a5tVar = a5t.b;
            e6x e6xVar = this.c;
            if (z) {
                boolean zBooleanValue = ((Boolean) ozqVar.a(a5tVar, Boolean.TRUE, kzq.Apply)).booleanValue();
                do {
                    value3 = e6xVar.getValue();
                    c5t c5tVar = (c5t) value3;
                    cpyVarE = zBooleanValue ? dpy.e(R.string.report_conditions_toast_first_time_message, new bpy(R.string.navigator_bottom_sheet_activation_report)) : new bpy(R.string.report_conditions_toast_message);
                    c39Var3 = zBooleanValue ? c39.LONG : c39.SHORT;
                    c5tVar.getClass();
                    c39Var3.getClass();
                } while (!e6xVar.k(value3, new c5t(cpyVarE, c39Var3, false)));
                return;
            }
            if (y3tVar instanceof w3t) {
                if (!((c5t) e6xVar.getValue()).c) {
                    ozqVar.f(a5tVar, Boolean.FALSE, kzq.Apply);
                }
                do {
                    value2 = e6xVar.getValue();
                    c39Var2 = ((c5t) value2).b;
                    c39Var2.getClass();
                } while (!e6xVar.k(value2, new c5t(null, c39Var2, false)));
                return;
            }
            if (!(y3tVar instanceof x3t)) {
                k530.a();
                return;
            }
            do {
                value = e6xVar.getValue();
                bpyVar = new bpy(R.string.report_conditions_toast_unavailable);
                c39Var = c39.LONG;
                ((c5t) value).getClass();
                c39Var.getClass();
            } while (!e6xVar.k(value, new c5t(bpyVar, c39Var, true)));
        }
    }
}
