package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class io3 implements cj10 {
    @Override // defpackage.cj10
    public Object a(sp10 sp10Var, y20 y20Var, v9l v9lVar) {
        sp10Var.getClass();
        y20Var.getClass();
        sp10 sp10VarA0 = s2j.a0(sp10Var, new xrs(y20Var, (byte) 2));
        if (sp10VarA0 instanceof qp10) {
            qp10 qp10Var = (qp10) sp10VarA0;
            cm10 cm10Var = qp10Var.c;
            cm10Var.getClass();
            return qp10.c(qp10Var, null, cm10.d(cm10Var, false, sz6.a(y20Var), new bpy(R.string.mod_upsell_sticky_subtitle_default), 121), null, 5);
        }
        if (sp10VarA0 instanceof rp10) {
            return sp10VarA0;
        }
        k530.a();
        return null;
    }
}
