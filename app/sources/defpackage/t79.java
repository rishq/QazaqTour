package defpackage;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class t79 implements Function1 {
    public final /* synthetic */ byte b;
    public final v79 c;

    public /* synthetic */ t79(v79 v79Var, byte b) {
        this.b = b;
        this.c = v79Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List listR;
        List listR2;
        z69 z69Var;
        byte b = this.b;
        v79 v79Var = this.c;
        switch (b) {
            case 0:
                ckl cklVar = (ckl) obj;
                cklVar.getClass();
                LinkedHashMap linkedHashMap = v79Var.a;
                bdh bdhVar = xlr.A;
                bdhVar.getClass();
                w79 w79Var = v79Var.i;
                byte[] bArr = (byte[]) linkedHashMap.get(cklVar);
                Collection<xlr> collection = (bArr == null || (listR = zlv.r(vlv.d(new e64(bdhVar, new ByteArrayInputStream(bArr), w79Var, (byte) 2)))) == null) ? y9a.b : listR;
                ArrayList arrayList = new ArrayList(collection.size());
                for (xlr xlrVar : collection) {
                    cuk cukVar = (cuk) w79Var.b.i;
                    xlrVar.getClass();
                    a89 a89VarF = cukVar.f(xlrVar);
                    if (!w79Var.r(a89VarF)) {
                        a89VarF = null;
                    }
                    if (a89VarF != null) {
                        arrayList.add(a89VarF);
                    }
                }
                w79Var.j(cklVar, arrayList);
                return a930.w(arrayList);
            case 1:
                ckl cklVar2 = (ckl) obj;
                cklVar2.getClass();
                LinkedHashMap linkedHashMap2 = v79Var.b;
                bdh bdhVar2 = emr.G;
                bdhVar2.getClass();
                w79 w79Var2 = v79Var.i;
                byte[] bArr2 = (byte[]) linkedHashMap2.get(cklVar2);
                Collection<emr> collection2 = (bArr2 == null || (listR2 = zlv.r(vlv.d(new e64(bdhVar2, new ByteArrayInputStream(bArr2), w79Var2, (byte) 2)))) == null) ? y9a.b : listR2;
                ArrayList arrayList2 = new ArrayList(collection2.size());
                for (emr emrVar : collection2) {
                    cuk cukVar2 = (cuk) w79Var2.b.i;
                    emrVar.getClass();
                    arrayList2.add(cukVar2.g(emrVar, false));
                }
                w79Var2.k(cklVar2, arrayList2);
                return a930.w(arrayList2);
            default:
                ckl cklVar3 = (ckl) obj;
                cklVar3.getClass();
                iu iuVar = v79Var.i.b;
                byte[] bArr3 = (byte[]) v79Var.c.get(cklVar3);
                if (bArr3 == null) {
                    return null;
                }
                rmr rmrVar = (rmr) rmr.r.a(new ByteArrayInputStream(bArr3), ((b79) iuVar.a).p);
                if (rmrVar == null) {
                    return null;
                }
                cuk cukVar3 = (cuk) iuVar.i;
                iu iuVar2 = cukVar3.a;
                dkl dklVar = (dkl) iuVar2.b;
                p410 p410Var = (p410) iuVar2.d;
                List list = rmrVar.l;
                list.getClass();
                List<clr> list2 = list;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
                for (clr clrVar : list2) {
                    fzq fzqVar = cukVar3.b;
                    clrVar.getClass();
                    arrayList3.add(fzqVar.g(clrVar, dklVar));
                }
                zg1 bh1Var = arrayList3.isEmpty() ? ofj.d : new bh1(arrayList3, (byte) 0);
                dnr dnrVar = (dnr) m6d.d.d(rmrVar.e);
                switch (dnrVar == null ? -1 : knr.b[dnrVar.ordinal()]) {
                    case 1:
                        z69Var = a79.d;
                        z69Var.getClass();
                        break;
                    case 2:
                        z69Var = a79.a;
                        z69Var.getClass();
                        break;
                    case 3:
                        z69Var = a79.b;
                        z69Var.getClass();
                        break;
                    case 4:
                        z69Var = a79.c;
                        z69Var.getClass();
                        break;
                    case 5:
                        z69Var = a79.e;
                        z69Var.getClass();
                        break;
                    case 6:
                        z69Var = a79.f;
                        z69Var.getClass();
                        break;
                    default:
                        z69Var = a79.a;
                        z69Var.getClass();
                        break;
                }
                b89 b89Var = new b89(((b79) iuVar2.a).a, (eh8) iuVar2.c, bh1Var, szr.y(dklVar, rmrVar.p()), z69Var, rmrVar, (dkl) iuVar2.b, p410Var, (of20) iuVar2.e, (p79) iuVar2.g);
                List list3 = rmrVar.g;
                list3.getClass();
                d310 d310Var = (d310) iuVar2.b(b89Var, list3, (dkl) iuVar2.b, (p410) iuVar2.d, (of20) iuVar2.e, (mb3) iuVar2.f).h;
                b89Var.t0(d310Var.b(), d310Var.d(c8j.o0(rmrVar, p410Var), false), d310Var.d(c8j.I(rmrVar, p410Var), false));
                return b89Var;
        }
    }
}
