package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class knv implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qie c;
    public final /* synthetic */ y20 d;

    public /* synthetic */ knv(qie qieVar, y20 y20Var, byte b) {
        this.b = b;
        this.c = qieVar;
        this.d = y20Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        mnv mnvVar;
        cpy cpyVarA;
        cpy cpyVarA2;
        String str;
        String str2;
        cpy cpyVarA3;
        cpy cpyVarA4;
        String str3;
        String str4;
        byte b = this.b;
        y20 y20Var = this.d;
        qie qieVar = this.c;
        switch (b) {
            case 0:
                cm10 cm10Var = (cm10) obj;
                cm10Var.getClass();
                nnv nnvVar = ((rnv) qieVar.c).b;
                y20Var.getClass();
                mnvVar = nnvVar != null ? (mnv) nnvVar.b(y20Var) : null;
                if (mnvVar == null || (str2 = mnvVar.a) == null || (cpyVarA = jnv.a(str2, y20Var)) == null) {
                    cpyVarA = cm10Var.b;
                }
                if (mnvVar == null || (str = mnvVar.b) == null || (cpyVarA2 = jnv.a(str, y20Var)) == null) {
                    cpyVarA2 = cm10Var.c;
                }
                return cm10.d(cm10Var, false, cpyVarA, cpyVarA2, 121);
            case 1:
                List list = (List) obj;
                list.getClass();
                return lwi.l0(list, ((rnv) qieVar.c).a, y20Var);
            case 2:
                cm10 cm10Var2 = (cm10) obj;
                cm10Var2.getClass();
                nnv nnvVar2 = ((rnv) qieVar.c).b;
                y20Var.getClass();
                mnvVar = nnvVar2 != null ? (mnv) nnvVar2.b(y20Var) : null;
                if (mnvVar == null || (str4 = mnvVar.a) == null || (cpyVarA3 = jnv.a(str4, y20Var)) == null) {
                    cpyVarA3 = cm10Var2.b;
                }
                if (mnvVar == null || (str3 = mnvVar.b) == null || (cpyVarA4 = jnv.a(str3, y20Var)) == null) {
                    cpyVarA4 = cm10Var2.c;
                }
                return cm10.d(cm10Var2, false, cpyVarA3, cpyVarA4, 121);
            default:
                List list2 = (List) obj;
                list2.getClass();
                return lwi.l0(list2, ((rnv) qieVar.c).a, y20Var);
        }
    }
}
