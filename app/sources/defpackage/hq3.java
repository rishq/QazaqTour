package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hq3 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ hq3(aq3 aq3Var, aq3 aq3Var2, aq3 aq3Var3, float f, lq3 lq3Var, nq3 nq3Var) {
        this.b = (byte) 0;
        this.d = aq3Var;
        this.e = aq3Var2;
        this.f = aq3Var3;
        this.c = f;
        this.g = lq3Var;
        this.h = nq3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        Object obj7 = this.d;
        switch (b) {
            case 0:
                lq3 lq3Var = (lq3) obj4;
                nq3 nq3Var = (nq3) obj3;
                fhx fhxVar = (fhx) obj;
                b96 b96Var = (b96) obj2;
                fhxVar.getClass();
                ArrayList arrayListV = w52.v(new aq3[]{(aq3) obj7, (aq3) obj6, (aq3) obj5});
                gh5 gh5Var = new gh5(true, 337325299, new r0(arrayListV, (byte) 10));
                List listJ = fhxVar.j(iok.Initial, gh5Var);
                ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
                Iterator it = listJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(((znk) it.next()).S(b96Var.a));
                }
                Iterator it2 = arrayList.iterator();
                int i = 0;
                Object[] objArr = 0;
                int i2 = 0;
                while (it2.hasNext()) {
                    i2 += ((jdq) it2.next()).b;
                }
                Iterator it3 = arrayList.iterator();
                if (!it3.hasNext()) {
                    ea20.f();
                    return null;
                }
                int i3 = ((jdq) it3.next()).b;
                while (it3.hasNext()) {
                    int i4 = ((jdq) it3.next()).b;
                    if (i3 < i4) {
                        i3 = i4;
                    }
                }
                float f = i3 / this.c;
                tvh tvhVar = (lq3Var == lq3.Vertical || i2 > b96.h(b96Var.a)) ? tvh.MultiRow : tvh.SingleRow;
                int i5 = mq3.b[tvhVar.ordinal()];
                if (i5 != 1) {
                    if (i5 != 2) {
                        k530.a();
                        return null;
                    }
                    gh5Var = new gh5(true, -143787688, new jq3(f, arrayListV, nq3Var, objArr == true ? 1 : 0));
                }
                List listJ2 = fhxVar.j(iok.Final, gh5Var);
                ArrayList arrayList2 = new ArrayList(jz4.q(10, listJ2));
                Iterator it4 = listJ2.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(((znk) it4.next()).S(b96Var.a));
                }
                int i6 = mq3.b[tvhVar.ordinal()];
                if (i6 == 1) {
                    Iterator it5 = arrayList2.iterator();
                    if (!it5.hasNext()) {
                        ea20.f();
                        return null;
                    }
                    int i7 = ((jdq) it5.next()).c;
                    while (true) {
                        i = i7;
                        while (true) {
                            if (it5.hasNext()) {
                                i7 = ((jdq) it5.next()).c;
                                if (i < i7) {
                                }
                            }
                        }
                    }
                } else {
                    if (i6 != 2) {
                        k530.a();
                        return null;
                    }
                    Iterator it6 = arrayList2.iterator();
                    while (it6.hasNext()) {
                        i += ((jdq) it6.next()).c;
                    }
                }
                int i8 = i;
                long j = b96Var.a;
                return ook.w0(fhxVar, b96.h(j), i8, new rg3(tvhVar, j, arrayList2, arrayListV));
            case 1:
                ((Integer) obj2).getClass();
                sm30.c((cnj) obj7, (String) obj6, (String) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                sao.w((b2p) obj7, (Function0) obj6, (o7l) obj5, (String) obj4, (String) obj3, this.c, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                ((vlf) obj7).B((String) obj6, (cpy) obj5, this.c, (Integer) obj4, (Integer) obj3, (rk5) obj, p45.i0(196609));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                s7j.v((ce30) obj7, (cpy) obj6, this.c, (Function0) obj5, (o7l) obj4, (gh5) obj3, (rk5) obj, p45.i0(196609));
                return Unit.a;
        }
    }

    public /* synthetic */ hq3(b2p b2pVar, Function0 function0, o7l o7lVar, String str, String str2, float f, int i) {
        this.b = (byte) 2;
        this.d = b2pVar;
        this.e = function0;
        this.f = o7lVar;
        this.g = str;
        this.h = str2;
        this.c = f;
    }

    public /* synthetic */ hq3(ce30 ce30Var, cpy cpyVar, float f, Function0 function0, o7l o7lVar, gh5 gh5Var, int i) {
        this.b = (byte) 4;
        this.d = ce30Var;
        this.e = cpyVar;
        this.c = f;
        this.f = function0;
        this.g = o7lVar;
        this.h = gh5Var;
    }

    public /* synthetic */ hq3(Object obj, String str, Object obj2, float f, Object obj3, Object obj4, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = str;
        this.f = obj2;
        this.c = f;
        this.g = obj3;
        this.h = obj4;
    }
}
