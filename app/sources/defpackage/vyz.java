package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vyz implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vyz(e020 e020Var, int i, ArrayList arrayList, Function0 function0) {
        this.b = (byte) 9;
        this.e = e020Var;
        this.d = i;
        this.f = arrayList;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
        Object obj3 = this.c;
        Object obj4 = this.f;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                iyi.j((p900) obj5, (doz) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                syi.g((Function0) obj5, (z7g) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                x2j.a((x200) obj5, (z340) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                x2j.b((x200) obj5, (z340) obj4, (Function1) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                qej.G((euy) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                aij.p((fuy) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                lwi.a((z110) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                swi.p((a210) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 8:
                ((Integer) obj2).intValue();
                szi.l((List) obj5, (e1i) obj4, (Function1) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 9:
                e020 e020Var = (e020) obj5;
                ArrayList arrayList = (ArrayList) obj4;
                Function0 function0 = (Function0) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    fz10.l(!e020Var.h, this.d, arrayList.size(), function0, null, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 10:
                ((Integer) obj2).getClass();
                iaj.F(p45.i0(i | 1), (rk5) obj, (o7l) obj3, (cpy) obj5, (cpy) obj4);
                break;
            case 11:
                ((Integer) obj2).getClass();
                ((evg) obj5).i((wf20) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                qri.E((wr20) obj5, (nr20) obj4, (Function1) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                tsi.y((du20) obj5, (qt20) obj4, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                ((e0t) obj5).c((bpy) obj4, (Function0) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                ((e0t) obj5).D((gu20) obj4, (Function1) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                mu20.e((pu20) obj5, (hu20) obj4, (Function1) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                mu20.c((ou20) obj5, (hu20) obj4, (Function1) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                swi.r((tfg) obj5, (n9g) obj4, (fu20) obj3, (rk5) obj, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ vyz(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.d = i;
    }
}
