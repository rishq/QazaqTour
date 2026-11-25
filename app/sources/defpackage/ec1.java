package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ec1 extends unh implements Function2 {
    public final /* synthetic */ pp00 h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Function1 j;
    public final /* synthetic */ qc1 k;
    public final /* synthetic */ SnapshotStateList l;
    public final /* synthetic */ gh5 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec1(pp00 pp00Var, Object obj, Function1 function1, qc1 qc1Var, SnapshotStateList snapshotStateList, gh5 gh5Var) {
        super(2);
        this.h = pp00Var;
        this.i = obj;
        this.j = function1;
        this.k = qc1Var;
        this.l = snapshotStateList;
        this.m = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Number) obj2).intValue();
        byte b = 0;
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
            Object objO0 = wceVar.o0();
            Function1 function1 = this.j;
            qc1 qc1Var = this.k;
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = (ei6) function1.invoke(qc1Var);
                wceVar.R0(objO0);
            }
            ei6 ei6Var = (ei6) objO0;
            pp00 pp00Var = this.h;
            gp00 gp00VarF = pp00Var.f();
            uhl uhlVar = pp00Var.d;
            Object objA = gp00VarF.a();
            Object obj3 = this.i;
            boolean zI = wceVar.i(Intrinsics.f(objA, obj3));
            Object objO1 = wceVar.o0();
            if (zI || objO1 == pk5Var) {
                objO1 = Intrinsics.f(pp00Var.f().a(), obj3) ? w1b.b : ((ei6) function1.invoke(qc1Var)).b;
                wceVar.R0(objO1);
            }
            w1b w1bVar = (w1b) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new jc1(Intrinsics.f(obj3, ((nqw) uhlVar).getValue()));
                wceVar.R0(objO2);
            }
            jc1 jc1Var = (jc1) objO2;
            ipa ipaVar = ei6Var.a;
            boolean zJ = wceVar.j(ei6Var);
            Object objO3 = wceVar.o0();
            if (zJ || objO3 == pk5Var) {
                objO3 = new ac1(ei6Var, b);
                wceVar.R0(objO3);
            }
            o7l o7lVarS = vbh.S(l7l.b, (y3e) objO3);
            ((nqw) jc1Var.b).setValue(Boolean.valueOf(Intrinsics.f(obj3, ((nqw) uhlVar).getValue())));
            o7l o7lVarD = o7lVarS.d(jc1Var);
            boolean zJ2 = wceVar.j(obj3);
            Object objO4 = wceVar.o0();
            if (zJ2 || objO4 == pk5Var) {
                objO4 = new gp(obj3, (byte) 8);
                wceVar.R0(objO4);
            }
            Function1 function2 = (Function1) objO4;
            boolean zH = wceVar.h(w1bVar);
            Object objO5 = wceVar.o0();
            if (zH || objO5 == pk5Var) {
                objO5 = new bc1(w1bVar);
                wceVar.R0(objO5);
            }
            j740.a(this.h, function2, o7lVarD, ipaVar, w1bVar, (Function2) objO5, szr.K(-143346359, wceVar, new dc1(this.l, obj3, qc1Var, this.m)), wceVar, 12582912);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }
}
