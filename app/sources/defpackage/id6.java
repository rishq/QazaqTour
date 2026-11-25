package defpackage;

import android.os.Looper;
import com.bumptech.glide.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class id6 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ re6 c;

    public /* synthetic */ id6(re6 re6Var, long j) {
        this.b = (byte) 0;
        this.c = re6Var;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        zf6 zf6Var;
        Object next;
        byte b = this.b;
        byte b2 = 3;
        byte b3 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Continuation continuation = null;
        re6 re6Var = this.c;
        switch (b) {
            case 0:
                fy10 fy10Var = (fy10) obj;
                hpr hprVar = re6Var.W;
                n640 n640Var = re6Var.j;
                s9 s9Var = re6Var.E;
                s9Var.getClass();
                s9Var.a.k.getClass();
                fy10Var.getLocalId();
                fy10Var.getRemoteId();
                n640Var.getClass();
                hprVar.g(new v4o(objArr == true ? 1 : 0));
                return Unit.a;
            case 1:
                re6Var.C1.set(true);
                return Unit.a;
            case 2:
                ((Unit) obj).getClass();
                a aVar = re6Var.k;
                aVar.getClass();
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    aVar.b.f.a().clear();
                    return re6Var.h.b ? new shn(new nhn(re6Var.g.touch(), (byte) 3), qgn.u(Unit.a), b3) : qgn.u(Unit.a);
                }
                k530.l("You must call this method on a background thread");
                return null;
            case 3:
                ((Unit) obj).getClass();
                return re6Var.h.b ? re6Var.l.t(p2y.ContentListRefreshed).l(Unit.a) : ddw.f(Unit.a);
            case 4:
                ln1.f0(a930.G(re6Var), null, null, new xd6(re6Var, continuation, objArr2 == true ? 1 : 0), 3);
                return Unit.a;
            case 5:
                hpr hprVar2 = re6Var.Y;
                Unit unit = Unit.a;
                hprVar2.g(unit);
                ln1.f0(a930.G(re6Var), null, null, new xd6(re6Var, continuation, b2), 3);
                return unit;
            case 6:
                ((Unit) obj).getClass();
                tnt tntVar = re6Var.z1;
                qgn qgnVarA = re6Var.g.a();
                tntVar.getClass();
                return ((Boolean) ((veu) tntVar.d).invoke()).booleanValue() ? new be5(new ie5(new ve(tntVar, (byte) 11), b3), qgnVarA, objArr3 == true ? 1 : 0) : qgnVarA;
            default:
                Pair pair = (Pair) obj;
                pair.getClass();
                Object arrayList = (List) pair.b;
                n2t n2tVar = (n2t) pair.c;
                pw5 pw5Var = re6Var.B1;
                qzi qziVar = re6Var.h;
                arrayList.getClass();
                pw5Var.getClass();
                qziVar.getClass();
                n2tVar.getClass();
                boolean z = qziVar instanceof nzi;
                ArrayList<og6> arrayListG = qz4.G((Iterable) arrayList, og6.class);
                Object[] objArr4 = !arrayListG.isEmpty() && arrayListG.size() == arrayList.size();
                boolean z2 = n2tVar instanceof m2t;
                m2t m2tVar = z2 ? (m2t) n2tVar : null;
                boolean z3 = m2tVar != null ? !m2tVar.a.isEmpty() : false;
                if (z && objArr4 != false && z3) {
                    arrayList = new ArrayList(jz4.q(10, arrayListG));
                    for (og6 og6Var : arrayListG) {
                        if ((z2 ? (m2t) n2tVar : null) != null) {
                            Iterator it = ((m2t) n2tVar).a.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    kg6 kg6Var = (kg6) next;
                                    zf6 zf6Var2 = kg6Var instanceof zf6 ? (zf6) kg6Var : null;
                                    goi goiVar = zf6Var2 != null ? zf6Var2.b : null;
                                    if (goiVar == null || goiVar.f().b != og6Var.a.f().b) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            if (next instanceof zf6) {
                                zf6Var = (zf6) next;
                            } else {
                                zf6Var = null;
                            }
                        } else {
                            zf6Var = null;
                        }
                        if (zf6Var != null) {
                            og6Var = new og6(og6Var.a.a(zf6Var.b.h()));
                        }
                        arrayList.add(og6Var);
                    }
                }
                return arrayList;
        }
    }

    public /* synthetic */ id6(re6 re6Var, byte b) {
        this.b = b;
        this.c = re6Var;
    }
}
