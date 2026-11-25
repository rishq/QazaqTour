package defpackage;

import android.app.Activity;
import com.alltrails.alltrails.ui.hiketogether.HikeTogetherEventActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gmu implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gmu(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                String str = ((psf) obj).a;
                str.getClass();
                Activity activity = (Activity) obj3;
                if (activity != null) {
                    int i = HikeTogetherEventActivity.t;
                    ((foj) obj2).a(us5.f(activity, str, ae0.SavedTabInvitesView, 20), null);
                }
                return Unit.a;
            case 1:
                return ((fmt) obj3).invoke(((tfg) obj2).b.get(((Number) obj).intValue()));
            case 2:
                int iIntValue = ((Number) obj).intValue();
                return ((lus) obj3).invoke(Integer.valueOf(iIntValue), ((List) obj2).get(iIntValue));
            case 3:
                return ((qhv) obj3).invoke(((List) obj2).get(((Number) obj).intValue()));
            case 4:
                ((hw6) obj).getClass();
                q28 q28Var = (q28) ((ftg) obj3).d;
                ffc ffcVar = ((mgx) obj2).a;
                k28 k28Var = q28Var.a;
                p28 p28Var = k28Var.b;
                i550 i550Var = new i550((hja) p28Var.jd.get(), (yza) p28Var.y4.get());
                pz7 pz7Var = (pz7) k28Var.d;
                return new mfc(ffcVar, i550Var, new yuf((j6b) pz7Var.c.r3.get()), p28Var.B(), new ca3((fpe) ((dor) pz7Var.w).get()), (ssr) pz7Var.s.get(), (hz0) p28Var.T2.get(), (ofy) p28Var.c3.get(), (b9t) pz7Var.y.get());
            case 5:
                int iIntValue2 = ((Number) obj).intValue();
                return ((xhw) obj3).invoke(Integer.valueOf(iIntValue2), ((List) obj2).get(iIntValue2));
            case 6:
                return ((byx) obj3).invoke(((ArrayList) obj2).get(((Number) obj).intValue()));
            case 7:
                String str2 = (String) obj;
                str2.getClass();
                int length = str2.length();
                ((uhl) obj2).setValue(new vly(4, uny.a(length, length), str2));
                ((Function1) obj3).invoke(str2);
                return Unit.a;
            case 8:
                int iIntValue3 = ((Number) obj).intValue();
                return ((xhw) obj3).invoke(Integer.valueOf(iIntValue3), ((List) obj2).get(iIntValue3));
            case 9:
                return ((gl00) obj3).invoke(((List) obj2).get(((Number) obj).intValue()));
            case 10:
                int iIntValue4 = ((Number) obj).intValue();
                return ((xhw) obj3).invoke(Integer.valueOf(iIntValue4), ((List) obj2).get(iIntValue4));
            case 11:
                int iIntValue5 = ((Number) obj).intValue();
                return ((ih10) obj3).invoke(Integer.valueOf(iIntValue5), ((List) obj2).get(iIntValue5));
            case 12:
                int iIntValue6 = ((Number) obj).intValue();
                return ((ih10) obj3).invoke(Integer.valueOf(iIntValue6), ((List) obj2).get(iIntValue6));
            case 13:
                String str3 = ((qd30) obj).a;
                str3.getClass();
                uwl uwlVar = (uwl) obj3;
                xc30 xc30Var = new xc30(str3);
                if (Intrinsics.f(uwlVar.a(), (yc30) obj2)) {
                    uwlVar.a.add(xc30Var);
                }
                return Unit.a;
            default:
                String str4 = ((qd30) obj).a;
                str4.getClass();
                egj.a0((uwl) obj3, (zc30) obj2, new xc30(str4));
                return Unit.a;
        }
    }
}
