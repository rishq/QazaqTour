package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lmc implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ b350 c;

    public /* synthetic */ lmc(b350 b350Var, byte b) {
        this.b = b;
        this.c = b350Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        byte b2 = 2;
        b350 b350Var = this.c;
        byte b3 = 5;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                qgn qgnVar = (qgn) ((v2y) b350Var.q).getValue();
                qin qinVarA = ((xyb) ((mmc) b350Var.g)).a().a();
                x93 x93Var = (x93) ((v2y) b350Var.r).getValue();
                x93Var.getClass();
                nhn nhnVar = new nhn(new nhn(x93Var, (byte) 1), (byte) 0);
                qin qinVarQ = mwr.Q(((cdo) b350Var.j).h());
                ehn ehnVarC = ((o16) b350Var.i).c();
                b0s b0sVar = (b0s) b350Var.k;
                b0sVar.getClass();
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                List listJ = iz4.j(qgnVar, qinVarA, nhnVar, qinVarQ, ehnVarC, new qin(b0sVar.b.z(new LinkedHashMap(aaaVar), new wco(new wwp((byte) 24), (byte) 15)), new wco(new jtr(b3), (byte) 16), (byte) 0), cn1.j(((pnc) b350Var.m).b, h.b));
                k8c k8cVar = new k8c(new lmc(b350Var, b2), b3);
                int i = egd.b;
                cn1.d0(listJ, "sources is null");
                cn1.u0(i, "bufferSize");
                return new zgn(null, listJ, k8cVar, i << 1);
            case 1:
                ((x93) b350Var.p).g((jmc) obj);
                return Unit.a;
            default:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                mk1 mk1Var = (mk1) b350Var.c;
                boolean zE = ((g0r) b350Var.e).e();
                long jP = ((hm2) b350Var.l).k.p();
                Object obj2 = objArr[0];
                obj2.getClass();
                ene eneVar = (ene) b350Var.n;
                dhb dhbVar = (dhb) objArr[1];
                Object obj3 = objArr[2];
                obj3.getClass();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                Object obj4 = objArr[3];
                obj4.getClass();
                q56 q56Var = (q56) obj4;
                Object obj5 = objArr[4];
                obj5.getClass();
                lvp lvpVar = (lvp) obj5;
                Object obj6 = objArr[5];
                obj6.getClass();
                Map map = (Map) obj6;
                Object obj7 = objArr[6];
                obj7.getClass();
                return new jmc(mk1Var, zE, (d4y) obj2, eneVar, zBooleanValue, dhbVar, q56Var, lvpVar, map, jP, (Map) obj7);
        }
    }
}
