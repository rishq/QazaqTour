package defpackage;

import android.content.Context;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mp3 implements Function2 {
    public final /* synthetic */ byte b = 2;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ int j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ mp3(fb20 fb20Var, String str, x8g x8gVar, a8g a8gVar, e9g e9gVar, zy4 zy4Var, String str2, boolean z, viy viyVar, int i) {
        l29 l29Var = l29.d;
        this.c = fb20Var;
        this.d = str;
        this.k = x8gVar;
        this.e = a8gVar;
        this.f = e9gVar;
        this.g = zy4Var;
        this.l = str2;
        this.h = z;
        this.i = viyVar;
        this.j = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.j;
        Object obj3 = this.d;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        Object obj7 = this.i;
        Object obj8 = this.l;
        Object obj9 = this.k;
        Object obj10 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((fb20) obj10).t((o7l) obj9, (Function0) obj8, (viy) obj7, (a8g) obj6, (e9g) obj5, (zy4) obj4, this.h, (String) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 1:
                l29 l29Var = l29.d;
                ((Integer) obj2).getClass();
                ((fb20) obj10).s((String) obj3, (x8g) obj9, (a8g) obj6, (e9g) obj5, (zy4) obj4, (String) obj8, this.h, (viy) obj7, (rk5) obj, p45.i0(i | 1));
                break;
            case 2:
                scf scfVar = (scf) obj10;
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj9;
                mbf mbfVar = (mbf) obj8;
                nbf nbfVar = (nbf) obj7;
                mbf mbfVar2 = (mbf) obj6;
                nbf nbfVar2 = (nbf) obj5;
                mbf mbfVar3 = (mbf) obj4;
                uxd uxdVar = (uxd) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    l7l l7lVar = l7l.b;
                    o7l o7lVarN = yg8.n(phw.e(l7lVar, 1.0f), ry8.d.d(wceVar), bb20.k);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarN);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    e250.s(scfVar, snapshotStateList, mbfVar, nbfVar, null, wceVar, 0);
                    e78.d(wceVar, phw.g(l7lVar, 16.0f));
                    e250.r(scfVar.a, scfVar.f, scfVar.e, this.j, mbfVar2, nbfVar2, mbfVar3, this.h, scfVar.g, uxdVar, null, wceVar, 0);
                    jwo.t(l7lVar, 40.0f, wceVar, true);
                } else {
                    wceVar.w0();
                }
                break;
            case 3:
                ((Integer) obj2).intValue();
                ghj.C((gv00) obj10, this.h, (Set) obj9, (Map) obj8, (Set) obj7, (qt00) obj6, (Function1) obj5, (Function1) obj4, (Function1) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                fz10.h((c220) obj10, (Context) obj9, (Function1) obj8, (Function1) obj7, (Function1) obj6, (Function1) obj5, this.h, (b120) obj4, (Function1) obj3, (rk5) obj, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ mp3(gv00 gv00Var, boolean z, Set set, Map map, Set set2, qt00 qt00Var, Function1 function1, Function1 function2, Function1 function3, int i) {
        this.c = gv00Var;
        this.h = z;
        this.k = set;
        this.l = map;
        this.i = set2;
        this.e = qt00Var;
        this.f = function1;
        this.g = function2;
        this.d = function3;
        this.j = i;
    }

    public /* synthetic */ mp3(c220 c220Var, Context context, Function1 function1, Function1 function2, Function1 function3, Function1 function4, boolean z, b120 b120Var, Function1 function5, int i) {
        this.c = c220Var;
        this.k = context;
        this.l = function1;
        this.i = function2;
        this.e = function3;
        this.f = function4;
        this.h = z;
        this.g = b120Var;
        this.d = function5;
        this.j = i;
    }

    public /* synthetic */ mp3(fb20 fb20Var, o7l o7lVar, Function0 function0, viy viyVar, a8g a8gVar, e9g e9gVar, zy4 zy4Var, boolean z, String str, int i) {
        this.c = fb20Var;
        this.k = o7lVar;
        this.l = function0;
        this.i = viyVar;
        this.e = a8gVar;
        this.f = e9gVar;
        this.g = zy4Var;
        this.h = z;
        this.d = str;
        this.j = i;
    }

    public /* synthetic */ mp3(int i, uxd uxdVar, mbf mbfVar, mbf mbfVar2, mbf mbfVar3, nbf nbfVar, nbf nbfVar2, scf scfVar, SnapshotStateList snapshotStateList, boolean z) {
        this.c = scfVar;
        this.k = snapshotStateList;
        this.l = mbfVar;
        this.i = nbfVar;
        this.j = i;
        this.e = mbfVar2;
        this.f = nbfVar2;
        this.g = mbfVar3;
        this.h = z;
        this.d = uxdVar;
    }
}
