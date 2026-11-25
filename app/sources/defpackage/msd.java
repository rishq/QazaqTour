package defpackage;

import android.app.Activity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class msd implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ ztd c;
    public final /* synthetic */ p8v d;
    public final /* synthetic */ q5z e;
    public final /* synthetic */ Activity f;
    public final /* synthetic */ pl40 g;

    public /* synthetic */ msd(ztd ztdVar, p8v p8vVar, q5z q5zVar, Activity activity, pl40 pl40Var) {
        this.c = ztdVar;
        this.d = p8vVar;
        this.e = q5zVar;
        this.f = activity;
        this.g = pl40Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        final byte b = 1;
        boolean z = false;
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    float f = y29.C;
                    ztd ztdVar = this.c;
                    p8v p8vVar = this.d;
                    q5z q5zVar = this.e;
                    gh5 gh5VarK = szr.K(-1118681367, wceVar, new msd(ztdVar, p8vVar, q5zVar, this.f, this.g));
                    int i = q5z.q;
                    c4z.b(q5zVar, null, f, 0.0f, null, gh5VarK, wceVar, 196616, 26);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    final ztd ztdVar2 = this.c;
                    uhl uhlVarU = hvo.u((e6x) ztdVar2.c.b, wceVar2, 0);
                    boolean zH = wceVar2.h(ztdVar2);
                    Object objO0 = wceVar2.o0();
                    pk5 pk5Var = qk5.a;
                    Object obj3 = objO0;
                    if (zH || objO0 == pk5Var) {
                        osd osdVar = new osd(ztdVar2, (byte) 0);
                        wceVar2.R0(osdVar);
                        obj3 = osdVar;
                    }
                    osd osdVar2 = (osd) obj3;
                    xtd xtdVar = (xtd) uhlVarU.getValue();
                    boolean zJ = wceVar2.j(ztdVar2);
                    Object objO1 = wceVar2.o0();
                    if (zJ || objO1 == pk5Var) {
                        ijb ijbVar = new ijb(0, ztdVar2, ztd.class, "retry", "retry()V", 0, (byte) 29);
                        wceVar2.R0(ijbVar);
                        objO1 = ijbVar;
                    }
                    Function0 function0 = (Function0) ((dfh) objO1);
                    q5z q5zVar2 = this.e;
                    boolean zJ2 = wceVar2.j(q5zVar2);
                    Activity activity = this.f;
                    boolean zJ3 = zJ2 | wceVar2.j(activity);
                    pl40 pl40Var = this.g;
                    boolean zJ4 = zJ3 | wceVar2.j(pl40Var);
                    Object objO2 = wceVar2.o0();
                    Object obj4 = objO2;
                    if (zJ4 || objO2 == pk5Var) {
                        ijd ijdVar = new ijd(q5zVar2, activity, pl40Var, (byte) 1);
                        wceVar2.R0(ijdVar);
                        obj4 = ijdVar;
                    }
                    Function0 function1 = (Function0) obj4;
                    boolean zJ5 = wceVar2.j(ztdVar2);
                    Object objO3 = wceVar2.o0();
                    if (zJ5 || objO3 == pk5Var) {
                        adb adbVar = new adb(1, ztdVar2, ztd.class, "onVisibleSectionsChanged", "onVisibleSectionsChanged(Ljava/util/Set;)V", 0, (byte) 28);
                        wceVar2.R0(adbVar);
                        objO3 = adbVar;
                    }
                    Function1 function2 = (Function1) ((dfh) objO3);
                    boolean zJ6 = wceVar2.j(ztdVar2);
                    Object objO4 = wceVar2.o0();
                    Object obj5 = objO4;
                    if (zJ6 || objO4 == pk5Var) {
                        final boolean z2 = z ? 1 : 0;
                        Function0 function3 = new Function0() { // from class: nsd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b2 = z2;
                                ztd ztdVar3 = ztdVar2;
                                switch (b2) {
                                    case 0:
                                        ztdVar3.B6(ai6.a);
                                        break;
                                    default:
                                        ztdVar3.B6(dtd.a);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(function3);
                        obj5 = function3;
                    }
                    Function0 function4 = (Function0) obj5;
                    boolean zJ7 = wceVar2.j(ztdVar2);
                    Object objO5 = wceVar2.o0();
                    Object obj6 = objO5;
                    if (zJ7 || objO5 == pk5Var) {
                        Function0 function5 = new Function0() { // from class: nsd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b2 = b;
                                ztd ztdVar3 = ztdVar2;
                                switch (b2) {
                                    case 0:
                                        ztdVar3.B6(ai6.a);
                                        break;
                                    default:
                                        ztdVar3.B6(dtd.a);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(function5);
                        obj6 = function5;
                    }
                    xtd xtdVar2 = xtd.d;
                    e250.o(xtdVar, this.d, osdVar2, function0, function1, function2, function4, (Function0) obj6, null, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ msd(q5z q5zVar, ztd ztdVar, p8v p8vVar, Activity activity, pl40 pl40Var) {
        this.e = q5zVar;
        this.c = ztdVar;
        this.d = p8vVar;
        this.f = activity;
        this.g = pl40Var;
    }
}
