package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateSet;
import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class sd4 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qh c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ Function1 e;

    public /* synthetic */ sd4(qh qhVar, Function1 function1, Function1 function2, int i) {
        this.b = (byte) 1;
        this.c = qhVar;
        this.d = function1;
        this.e = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        yp8 yp8Var;
        byte b = this.b;
        Function1 function1 = this.d;
        byte b2 = 2;
        Function1 function2 = this.e;
        qh qhVar = this.c;
        byte b3 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    c8j.y(szr.K(-112282641, wceVar, new sd4(qhVar, function1, function2, b2)), wceVar, 6);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                cb60.b(qhVar, function1, function2, (rk5) obj, p45.i0(1));
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    boolean zH = wceVar2.h(qhVar);
                    Object objO0 = wceVar2.o0();
                    pk5 pk5Var = qk5.a;
                    if (zH || objO0 == pk5Var) {
                        objO0 = new in3(qhVar, (byte) 4);
                        wceVar2.R0(objO0);
                    }
                    yp8 yp8VarB = k0p.b(0, 0, 3, wceVar2, (Function0) objO0);
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new SnapshotStateSet();
                        wceVar2.R0(objO1);
                    }
                    SnapshotStateSet snapshotStateSet = (SnapshotStateSet) objO1;
                    boolean zH2 = wceVar2.h(yp8VarB);
                    Function1 function3 = this.d;
                    boolean zH3 = wceVar2.h(function3) | zH2;
                    Object objO2 = wceVar2.o0();
                    if (zH3 || objO2 == pk5Var) {
                        yp8Var = yp8VarB;
                        p1 p1Var = new p1((Object) yp8Var, (Object) snapshotStateSet, (Object) function3, (Continuation) null, (byte) 19);
                        wceVar2.R0(p1Var);
                        objO2 = p1Var;
                    } else {
                        yp8Var = yp8VarB;
                    }
                    isg.k(wceVar2, yp8Var, (Function2) objO2);
                    ia3 ia3Var = jy9.p;
                    zfx.b.getClass();
                    float f = y29.C;
                    j42 j42Var = new j42(f, true, new b31((byte) 25));
                    float f2 = y29.G;
                    l7l l7lVar = l7l.b;
                    o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13);
                    x05 x05VarA = v05.a(j42Var, ia3Var, wceVar2, 48);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarJ0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, x05VarA, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    if (yp8Var.m() <= 1) {
                        f2 = y29.E;
                    }
                    ln1.c(yp8Var, null, ut3.M(2, f2, 0.0f), null, 1, f, null, null, false, null, null, null, null, szr.K(540063192, wceVar2, new fr(qhVar, function2, b3)), wceVar2, 24576, 24576, 16330);
                    ofj.v.k(yp8Var, phw.w(l7lVar, 3), yp8Var.m(), null, null, 0.0f, 0.0f, wceVar2, 48, SyslogConstants.LOG_CLOCK);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ sd4(qh qhVar, Function1 function1, Function1 function2, byte b) {
        this.b = b;
        this.c = qhVar;
        this.d = function1;
        this.e = function2;
    }
}
