package defpackage;

import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.location.ActivityTransition;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yj30 implements Comparator {
    public static final /* synthetic */ yj30 c = new yj30(6);
    public final /* synthetic */ byte b;

    public /* synthetic */ yj30(byte b) {
        this.b = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                return ed5.b(((File) obj).getName(), ((File) obj2).getName());
            case 1:
                return ((hk30) obj2).a.compareTo(((hk30) obj).a);
            case 2:
                return ((hk30) obj2).a.compareTo(((hk30) obj).a);
            case 3:
                return ed5.b(((File) obj).getName(), ((File) obj2).getName());
            case 4:
                return ed5.b(((File) obj).getName(), ((File) obj2).getName());
            case 5:
                return Long.valueOf(Long.parseLong(byc.j((File) obj))).compareTo(Long.valueOf(Long.parseLong(byc.j((File) obj2))));
            case 6:
                Parcelable.Creator<GoogleSignInAccount> creator = GoogleSignInAccount.CREATOR;
                return ((Scope) obj).c.compareTo(((Scope) obj2).c);
            case 7:
                return ((Scope) obj).c.compareTo(((Scope) obj2).c);
            case 8:
                return Integer.compare(((ly30) obj).a.b, ((ly30) obj2).a.b);
            case 9:
                return Long.compare(((ky30) obj).b, ((ky30) obj2).b);
            case 10:
                return ((byte[]) obj).length - ((byte[]) obj2).length;
            case 11:
                g640 g640Var = (g640) obj;
                g640 g640Var2 = (g640) obj2;
                int i = g640Var.c - g640Var2.c;
                return i != 0 ? i : Long.compare(g640Var.a, g640Var2.a);
            case 12:
                e640 e640Var = (e640) obj;
                e640 e640Var2 = (e640) obj2;
                float f = e640Var.b;
                float f2 = e640Var2.b;
                if (f >= f2) {
                    if (f > f2) {
                        return 1;
                    }
                    float f3 = e640Var.a;
                    float f4 = e640Var2.a;
                    if (f3 >= f4) {
                        if (f3 > f4) {
                            return 1;
                        }
                        float f5 = (e640Var.d - f) * (e640Var.c - f3);
                        float f6 = (e640Var2.d - f2) * (e640Var2.c - f4);
                        if (f5 <= f6) {
                            return f5 < f6 ? 1 : 0;
                        }
                    }
                }
                return -1;
            case 13:
                ActivityTransition activityTransition = (ActivityTransition) obj;
                ActivityTransition activityTransition2 = (ActivityTransition) obj2;
                cn1.x(activityTransition);
                cn1.x(activityTransition2);
                int i2 = activityTransition.b;
                int i3 = activityTransition2.b;
                if (i2 == i3) {
                    int i4 = activityTransition.c;
                    int i5 = activityTransition2.c;
                    if (i4 == i5) {
                        return 0;
                    }
                    if (i4 >= i5) {
                        return 1;
                    }
                } else if (i2 >= i3) {
                    return 1;
                }
                return -1;
            case 14:
                return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
            case 15:
                List list = y6t.c;
                return list.indexOf((String) obj) - list.indexOf((String) obj2);
            case 16:
                return ((r670) obj2).i - ((r670) obj).i;
            case 17:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 18:
                return Integer.compare(((j570) ((List) obj).get(0)).g, ((j570) ((List) obj2).get(0)).g);
            case 19:
                List list2 = (List) obj;
                List list3 = (List) obj2;
                byte b = 22;
                byte b2 = 23;
                return f160.f(new yj30(b).compare((y570) Collections.max(list2, new yj30(b)), (y570) Collections.max(list3, new yj30(b)))).b(list2.size(), list3.size()).c((y570) Collections.max(list2, new yj30(b2)), (y570) Collections.max(list3, new yj30(b2)), new yj30(b2)).a();
            case 20:
                return ((i570) Collections.max((List) obj)).compareTo((i570) Collections.max((List) obj2));
            case 21:
                return ((v570) ((List) obj).get(0)).compareTo((v570) ((List) obj2).get(0));
            case 22:
                y570 y570Var = (y570) obj;
                y570 y570Var2 = (y570) obj2;
                h160 h160VarD = h160.a.d(y570Var.i, y570Var2.i);
                Integer numValueOf = Integer.valueOf(y570Var.n);
                Integer numValueOf2 = Integer.valueOf(y570Var2.n);
                e260 e260Var = e260.d;
                h160 h160VarC = h160VarD.c(numValueOf, numValueOf2, e260Var).b(y570Var.o, y570Var2.o).b(y570Var.p, y570Var2.p).d(y570Var.q, y570Var2.q).b(y570Var.r, y570Var2.r).d(y570Var.j, y570Var2.j).d(y570Var.f, y570Var2.f).d(y570Var.h, y570Var2.h).c(Integer.valueOf(y570Var.m), Integer.valueOf(y570Var2.m), e260Var);
                boolean z = y570Var.t;
                h160 h160VarD2 = h160VarC.d(z, y570Var2.t);
                boolean z2 = y570Var.u;
                h160 h160VarD3 = h160VarD2.d(z2, y570Var2.u);
                if (z && z2) {
                    h160VarD3 = h160VarD3.b(y570Var.v, y570Var2.v);
                }
                return h160VarD3.a();
            case 23:
                y570 y570Var3 = (y570) obj;
                y570 y570Var4 = (y570) obj2;
                Comparator n260Var = (y570Var3.f && y570Var3.i) ? z570.i : new n260();
                y570Var3.g.getClass();
                return f160.f(n260Var.compare(Integer.valueOf(y570Var3.l), Integer.valueOf(y570Var4.l))).c(Integer.valueOf(y570Var3.k), Integer.valueOf(y570Var4.k), n260Var).a();
            case 24:
                return ((q670) obj).a - ((q670) obj2).a;
            default:
                return Float.compare(((q670) obj).c, ((q670) obj2).c);
        }
    }
}
