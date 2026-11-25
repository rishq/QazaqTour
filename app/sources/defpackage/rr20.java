package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rr20 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ or20 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ Function0 g;

    public /* synthetic */ rr20(or20 or20Var, boolean z, Function0 function0, Function0 function1, Function0 function2, byte b) {
        this.b = b;
        this.c = or20Var;
        this.d = z;
        this.e = function0;
        this.f = function1;
        this.g = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Integer numValueOf;
        switch (this.b) {
            case 0:
                fhx fhxVar = (fhx) obj;
                b96 b96Var = (b96) obj2;
                fhxVar.getClass();
                or20 or20Var = this.c;
                boolean z = this.d;
                Function0 function0 = this.e;
                Function0 function1 = this.f;
                Function0 function2 = this.g;
                List listJ = fhxVar.j("fullActions", new gh5(true, 707542917, new rr20(or20Var, z, function0, function1, function2, (byte) 1)));
                ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
                Iterator it = listJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(((znk) it.next()).S(e96.b(0, 0, 0, 0, 15)));
                }
                Iterator it2 = arrayList.iterator();
                Integer num = null;
                if (it2.hasNext()) {
                    numValueOf = Integer.valueOf(((jdq) it2.next()).b);
                    while (it2.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((jdq) it2.next()).b);
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                } else {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                long j = b96Var.a;
                List listJ2 = fhxVar.j("actions", new gh5(true, -1995493930, new ebb(or20Var, z, function0, function1, function2, iIntValue > b96.h(j))));
                ArrayList arrayList2 = new ArrayList(jz4.q(10, listJ2));
                Iterator it3 = listJ2.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((znk) it3.next()).S(j));
                }
                Iterator it4 = arrayList2.iterator();
                if (it4.hasNext()) {
                    Integer numValueOf3 = Integer.valueOf(((jdq) it4.next()).c);
                    while (true) {
                        num = numValueOf3;
                        while (true) {
                            if (it4.hasNext()) {
                                numValueOf3 = Integer.valueOf(((jdq) it4.next()).c);
                                if (num.compareTo(numValueOf3) < 0) {
                                }
                            }
                        }
                    }
                }
                return ook.w0(fhxVar, b96.h(j), num != null ? num.intValue() : 0, new xf1(arrayList2, (byte) 9));
            default:
                rk5 rk5Var = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    qri.A(this.c, this.d, this.e, this.f, this.g, false, wceVar, 196608);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
        }
    }
}
