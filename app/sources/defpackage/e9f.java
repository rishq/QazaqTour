package defpackage;

import androidx.compose.runtime.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e9f implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ e9f(g9f g9fVar, b9f b9fVar, int i, int i2, o7l o7lVar, int i3) {
        this.f = g9fVar;
        this.g = b9fVar;
        this.c = i;
        this.d = i2;
        this.h = o7lVar;
        this.e = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                cvt.i((g9f) obj5, (b9f) obj4, this.c, this.d, (o7l) obj3, (rk5) obj, p45.i0(this.e | 1));
                break;
            default:
                ham hamVar = (ham) obj5;
                uhl uhlVar = (uhl) obj4;
                uhl uhlVar2 = (uhl) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = b.d(new z1o(0L), vlf.t);
                        wceVar.R0(objO0);
                    }
                    uhl uhlVar3 = (uhl) objO0;
                    boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                    Object objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new b000(uhlVar, (byte) 5);
                        wceVar.R0(objO1);
                    }
                    Function0 function0 = (Function0) objO1;
                    o7l o7lVarH0 = ut3.H0(o41.Y(l7l.b), 24.0f, 0.0f, 2);
                    Object objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new kbx(uhlVar2, (byte) 11);
                        wceVar.R0(objO2);
                    }
                    o7l o7lVarN0 = cn3.n0(o7lVarH0, (Function1) objO2);
                    Object objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new kbx(uhlVar3, (byte) 12);
                        wceVar.R0(objO3);
                    }
                    o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO3);
                    Unit unit = Unit.a;
                    int i = this.c;
                    boolean zF = wceVar.f(i);
                    int i2 = this.d;
                    boolean zF2 = zF | wceVar.f(i2);
                    int i3 = this.e;
                    boolean zF3 = wceVar.f(i3) | zF2;
                    Object objO4 = wceVar.o0();
                    if (zF3 || objO4 == pk5Var) {
                        uj00 uj00Var = new uj00(i, i2, i3, uhlVar3, uhlVar2);
                        wceVar.R0(uj00Var);
                        objO4 = uj00Var;
                    }
                    qri.n(hamVar, zBooleanValue, function0, owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO4), wceVar, 384);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ e9f(ham hamVar, int i, int i2, int i3, uhl uhlVar, uhl uhlVar2) {
        this.f = hamVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = uhlVar;
        this.h = uhlVar2;
    }
}
