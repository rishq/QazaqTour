package defpackage;

import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ooi implements uin {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fy10 c;
    public final /* synthetic */ jpi d;

    public /* synthetic */ ooi(fy10 fy10Var, jpi jpiVar, byte b) {
        this.b = b;
        this.c = fy10Var;
        this.d = jpiVar;
    }

    @Override // defpackage.uin
    public final void f(ihn ihnVar) {
        fy10 fy10VarA;
        byte b = this.b;
        jpi jpiVar = this.d;
        fy10 fy10Var = this.c;
        switch (b) {
            case 0:
                String strI = d6e.i(fy10Var.getLocalId(), "getUserListWithItemsForList - ");
                new s5d((byte) 2);
                gvp gvpVar = new gvp("ListWorker", strI);
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
                lgjVar.f(gvpVar);
                List list = (List) new vf3(new n63((Object) jpiVar, fy10Var.getLocalId(), (byte) 1), (byte) 2).d();
                ((ykg) lgjVar.o()).g(gvpVar, new ruw("items retrieved", gvpVar.asSpanRoot()), hvw.a("items retrieved"));
                Object objA0 = jpiVar.a0(fy10Var, list, false, false);
                String str = StringsKt.T("") ? null : "";
                if (str != null) {
                    ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
                }
                lgjVar.c(gvpVar);
                ihnVar.c(objA0);
                ihnVar.a();
                break;
            default:
                long localId = fy10Var.getLocalId();
                v78 v78Var = jpiVar.s;
                if (localId > 0) {
                    v78Var.m.e(fy10Var);
                    fy10VarA = fy10Var;
                } else {
                    fy10VarA = v78Var.m.a(v78Var.m.d(fy10Var));
                }
                if (fy10VarA != null) {
                    ihnVar.c(fy10VarA);
                }
                ihnVar.a();
                fy10VarA.getClass();
                jpiVar.Y(new dpi(fy10VarA.getLocalId(), fy10VarA.getRemoteId(), null, 0L, 0L, fy10Var.getUserId()));
                break;
        }
    }
}
