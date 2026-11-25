package defpackage;

import androidx.compose.runtime.b;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l3h implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Function2 f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l3h(int i, Object obj, Function1 function1, boolean z, Function2 function2) {
        this.b = i;
        this.c = obj;
        this.d = function1;
        this.e = z;
        this.f = function2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        vlf vlfVar = vlf.t;
        o7l o7lVar = (o7l) obj;
        ((Integer) obj3).getClass();
        o7lVar.getClass();
        wce wceVar = (wce) ((rk5) obj2);
        wceVar.F0(-1012671946);
        int iD = ixr.d(this.b, 1, 100);
        Object obj4 = this.c;
        boolean zH = wceVar.h(obj4);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (zH || objO0 == pk5Var) {
            objO0 = b.d(Boolean.FALSE, vlfVar);
            wceVar.R0(objO0);
        }
        uhl uhlVar = (uhl) objO0;
        if (((Boolean) uhlVar.getValue()).booleanValue()) {
            wceVar.F0(-659520152);
            wceVar.w(false);
            wceVar.w(false);
            return o7lVar;
        }
        wceVar.F0(-659463391);
        boolean zH2 = wceVar.h(obj4);
        Object objO1 = wceVar.o0();
        if (zH2 || objO1 == pk5Var) {
            objO1 = b.d(Boolean.FALSE, vlfVar);
            wceVar.R0(objO1);
        }
        uhl uhlVar2 = (uhl) objO1;
        if (((Boolean) uhlVar2.getValue()).booleanValue()) {
            wceVar.F0(1779845471);
            boolean z2 = !((Boolean) wceVar.n(t7j.a)).booleanValue();
            wceVar.w(false);
            z = z2;
        } else {
            wceVar.F0(-659364010);
            wceVar.w(false);
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        Function1 function1 = this.d;
        boolean zH3 = wceVar.h(function1) | wceVar.i(z);
        boolean z3 = this.e;
        boolean zI = zH3 | wceVar.i(z3) | wceVar.h(uhlVar);
        Object objO2 = wceVar.o0();
        if (zI || objO2 == pk5Var) {
            q93 q93Var = new q93(function1, z, z3, uhlVar, (Continuation) null);
            wceVar.R0(q93Var);
            objO2 = q93Var;
        }
        isg.k(wceVar, boolValueOf, (Function2) objO2);
        boolean zH4 = wceVar.h(uhlVar2);
        Function2 function2 = this.f;
        boolean zH5 = zH4 | wceVar.h(function2) | wceVar.f(iD);
        Object objO3 = wceVar.o0();
        if (zH5 || objO3 == pk5Var) {
            objO3 = new mbf(function2, iD, uhlVar2, (byte) 3);
            wceVar.R0(objO3);
        }
        o7l o7lVarF = eo1.F(o7lVar, (Function1) objO3);
        wceVar.w(false);
        wceVar.w(false);
        return o7lVarF;
    }
}
