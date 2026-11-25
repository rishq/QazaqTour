package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class co3 implements Function2 {
    public final /* synthetic */ byte b = 3;
    public final /* synthetic */ List c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ co3(float f, List list, qq8 qq8Var, float f2, lgl lglVar, o7l o7lVar, int i) {
        this.d = f;
        this.c = list;
        this.f = qq8Var;
        this.e = f2;
        this.g = lglVar;
        this.h = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        float f = this.e;
        float f2 = this.d;
        List list = this.c;
        Object obj3 = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                tfg tfgVar = (tfg) list;
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj5;
                cso csoVar = (cso) obj4;
                hqw hqwVar = (hqw) obj3;
                fhx fhxVar = (fhx) obj;
                b96 b96Var = (b96) obj2;
                fhxVar.getClass();
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                int i = 0;
                for (Object obj6 : tfgVar.b) {
                    int i2 = i + 1;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    jdq jdqVarS = ((znk) CollectionsKt.U(fhxVar.j(Integer.valueOf(i), new gh5(true, -709129210, new fo3(csoVar, (hv10) obj6, f2, f))))).S(b96Var.a);
                    if (i >= 0 && i < snapshotStateList.size()) {
                        snapshotStateList.set(i, Integer.valueOf(jdqVarS.c));
                    }
                    arrayList.add(jdqVarS);
                    i = i2;
                }
                Integer num = (Integer) CollectionsKt.g0(snapshotStateList);
                hqwVar.h(num != null ? num.intValue() : b96.i(b96Var.a));
                return ook.w0(fhxVar, b96.h(b96Var.a), hqwVar.g(), new xf1(arrayList, (byte) 1));
            case 1:
                ((Integer) obj2).getClass();
                ((nk6) obj5).d((tfg) list, (bk6) obj4, this.d, this.e, (Function1) obj3, (rk5) obj, p45.i0(196609));
                return Unit.a;
            case 2:
                tfg tfgVar2 = (tfg) list;
                Integer num2 = (Integer) obj4;
                uab uabVar = (uab) obj3;
                fhx fhxVar2 = (fhx) obj;
                b96 b96Var2 = (b96) obj2;
                fhxVar2.getClass();
                l6w l6wVar = new l6w(((j39) obj5).p0(((znk) CollectionsKt.x0(fhxVar2.j(l4l.Measure, new gh5(true, -1111179794, new x87(tfgVar2, num2, uabVar, (byte) 18))))).S(b96Var2.a).c) + f2 + f);
                jdq jdqVarS2 = ((znk) CollectionsKt.x0(fhxVar2.j(l4l.Sheet, new gh5(true, 2064148873, new kk7((Object) l6wVar, (Object) uabVar, (Object) tfgVar2, (Object) num2, (byte) 12))))).S(b96Var2.a);
                return ook.w0(fhxVar2, jdqVarS2.b, jdqVarS2.c, new c53(jdqVarS2, (byte) 9));
            default:
                ((Integer) obj2).getClass();
                rjw.f(this.d, this.c, (qq8) obj5, this.e, (lgl) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ co3(nk6 nk6Var, tfg tfgVar, bk6 bk6Var, float f, float f2, Function1 function1, int i) {
        this.f = nk6Var;
        this.c = tfgVar;
        this.g = bk6Var;
        this.d = f;
        this.e = f2;
        this.h = function1;
    }

    public /* synthetic */ co3(j39 j39Var, float f, float f2, tfg tfgVar, Integer num, uab uabVar) {
        this.f = j39Var;
        this.d = f;
        this.e = f2;
        this.c = tfgVar;
        this.g = num;
        this.h = uabVar;
    }

    public /* synthetic */ co3(tfg tfgVar, SnapshotStateList snapshotStateList, cso csoVar, float f, float f2, hqw hqwVar) {
        this.c = tfgVar;
        this.f = snapshotStateList;
        this.g = csoVar;
        this.d = f;
        this.e = f2;
        this.h = hqwVar;
    }
}
