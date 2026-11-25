package defpackage;

import com.alltrails.shared.premium.upsell.ui.embedded.EmbeddedUpsell;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c6a {
    public static final bx9 a = new bx9(new ga9((byte) 22), (byte) 1);

    public static final void a(t5a t5aVar, List list, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        int i3;
        t5aVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1086348943);
        int i4 = (wceVar.h(t5aVar) ? 4 : 2) | i;
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
        } else {
            i3 = i4 | (wceVar.h(list) ? 32 : 16);
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            if (i5 != 0) {
                list = y9a.b;
            }
            isg.b(u5a.a.a(t5aVar), szr.K(-618495537, wceVar, new lk7(list, gh5Var, (byte) 17)), wceVar, 56);
        } else {
            wceVar.w0();
        }
        List list2 = list;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xq((byte) 4, i, i2, (Object) t5aVar, (Object) list2, (Object) gh5Var);
        }
    }

    public static final void b(EmbeddedUpsell.FeatureManaged featureManaged, Function2 function2, gh5 gh5Var, rk5 rk5Var, int i) {
        featureManaged.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(554863559);
        if (wceVar.t0(i & 1, (i & 147) != 146)) {
            ol20 ol20VarA = r7j.a(wceVar);
            if (ol20VarA == null) {
                k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            t5a t5aVar = (t5a) wceVar.n(u5a.a);
            String strB = featureManaged.b();
            boolean zH = wceVar.h(t5aVar);
            Object objO0 = wceVar.o0();
            Object obj = qk5.a;
            if (zH || objO0 == obj) {
                objO0 = new yb8((Object) t5aVar, (Object) featureManaged, (byte) 29);
                wceVar.R0(objO0);
            }
            uos uosVar = tos.a;
            ceh cehVarB = uosVar.b(xgc.class);
            swf swfVar = new swf((byte) 1);
            swfVar.w(uosVar.b(xgc.class), (Function1) objO0);
            xgc xgcVar = (xgc) s9j.A(ol20VarA, cehVarB, strB, swfVar.x(), ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b);
            boolean zH2 = wceVar.h(xgcVar);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == obj) {
                objO1 = new a6a(xgcVar, new yb8((Object) function2, (Object) xgcVar, (byte) 28));
                wceVar.R0(objO1);
            }
            gh5Var.invoke((a6a) objO1, wceVar, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(featureManaged, function2, gh5Var, i, (byte) 14);
        }
    }

    public static final fhv c(ceh cehVar, rk5 rk5Var) {
        cehVar.getClass();
        return (fhv) ((Map) ((wce) rk5Var).n(a)).get(cehVar);
    }

    public static final fhv d(EmbeddedUpsell.SelfManaged selfManaged, rk5 rk5Var, int i) {
        selfManaged.getClass();
        ol20 ol20VarA = r7j.a(rk5Var);
        if (ol20VarA == null) {
            k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            return null;
        }
        wce wceVar = (wce) rk5Var;
        t5a t5aVar = (t5a) wceVar.n(u5a.a);
        String strB = selfManaged.b();
        byte b = 0;
        boolean zH = ((((i & 14) ^ 6) > 4 && wceVar.j(selfManaged)) || (i & 6) == 4) | wceVar.h(t5aVar);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (zH || objO0 == pk5Var) {
            objO0 = new b6a(t5aVar, selfManaged, b);
            wceVar.R0(objO0);
        }
        uos uosVar = tos.a;
        ceh cehVarB = uosVar.b(jhv.class);
        swf swfVar = new swf((byte) 1);
        swfVar.w(uosVar.b(jhv.class), (Function1) objO0);
        jhv jhvVar = (jhv) s9j.A(ol20VarA, cehVarB, strB, swfVar.x(), ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b);
        g1s g1sVar = jhvVar.m;
        g1sVar.getClass();
        uhl uhlVarU = hvo.u(g1sVar, wceVar, 0);
        boolean zH2 = wceVar.h(jhvVar) | wceVar.h(uhlVarU);
        Object objO1 = wceVar.o0();
        if (zH2 || objO1 == pk5Var) {
            objO1 = new fhv(jhvVar, uhlVarU);
            wceVar.R0(objO1);
        }
        return (fhv) objO1;
    }
}
