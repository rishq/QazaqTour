package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wl implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tfg c;

    public /* synthetic */ wl(tfg tfgVar, byte b) {
        this.b = b;
        this.c = tfgVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        tfg<wor> tfgVar = this.c;
        switch (b) {
            case 0:
                return ((d3i) tfgVar.b.get(((Integer) obj).intValue())).b();
            case 1:
                return Long.valueOf(((rd4) tfgVar.b.get(((Integer) obj).intValue())).a.a);
            case 2:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.o(mivVar);
                jiv.e(mivVar, new dz4(1, tfgVar.b.size()));
                return Unit.a;
            case 3:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.o(mivVar2);
                jiv.e(mivVar2, new dz4(1, tfgVar.b.size()));
                return Unit.a;
            case 4:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                m57 m57Var = (m57) CollectionsKt.W(iIntValue, tfgVar);
                if (m57Var == null) {
                    return num;
                }
                return iIntValue + "." + m57Var.a.getUid();
            case 5:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0i.g(m0iVar, tfgVar.b.size(), null, coj.d, 6);
                return Unit.a;
            case 6:
                return String.valueOf(((yoh) tfgVar.b.get(((Integer) obj).intValue())).a);
            case 7:
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                List listQ = CollectionsKt.Q(1, tfgVar);
                m0iVar2.f(listQ.size(), null, new sk(listQ, (byte) 20), new gh5(true, 802480018, new l6c(listQ, (byte) 2)));
                return Unit.a;
            case 8:
                y4c y4cVar = (y4c) obj;
                y4cVar.getClass();
                y4cVar.e("mang_name");
                for (wor worVar : tfgVar) {
                    long jB = uq50.b(worVar.b);
                    y4cVar.h(worVar.a);
                    y4cVar.l(vz4.h(jB) * 255.0f, vz4.g(jB) * 255.0f, vz4.e(jB) * 255.0f, vz4.d(jB));
                }
                y4cVar.l(0.0d, 0.0d, 0.0d, 0.0d);
                return Unit.a;
            case 9:
                return String.valueOf(((qz1) tfgVar.b.get(((Integer) obj).intValue())).a);
            case 10:
                return q6p.d(((v6p) tfgVar.b.get(((Integer) obj).intValue())).a);
            case 11:
                ool oolVar = (ool) obj;
                oolVar.b = true;
                oolVar.c = true;
                nqu nquVar = (nqu) CollectionsKt.U(tfgVar);
                nquVar.getClass();
                int i = vnu.a[nquVar.ordinal()];
                bou bouVar = ynu.a;
                switch (i) {
                    case 1:
                    case 7:
                    case 8:
                        break;
                    case 2:
                        bouVar = wnu.a;
                        break;
                    case 3:
                        bouVar = znu.a;
                        break;
                    case 4:
                        bouVar = unu.a;
                        break;
                    case 5:
                        bouVar = aou.a;
                        break;
                    case 6:
                        bouVar = xnu.a;
                        break;
                    default:
                        k530.a();
                        return null;
                }
                oolVar.b(bouVar.a());
                oolVar.a(-1);
                Unit unit = Unit.a;
                oolVar.f = false;
                oolVar.g = true;
                return Unit.a;
            default:
                Integer num2 = (Integer) obj;
                int iIntValue2 = num2.intValue();
                v100 v100Var = (v100) CollectionsKt.W(iIntValue2, tfgVar);
                if (v100Var == null) {
                    return num2;
                }
                return iIntValue2 + "." + tos.a.b(v100Var.getClass()).A();
        }
    }
}
