package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ld9 implements Function2 {
    public final /* synthetic */ nml b;
    public final /* synthetic */ pd9 c;
    public final /* synthetic */ eju d;
    public final /* synthetic */ SnapshotStateList e;
    public final /* synthetic */ od9 f;

    public ld9(nml nmlVar, pd9 pd9Var, fju fjuVar, SnapshotStateList snapshotStateList, od9 od9Var) {
        this.b = nmlVar;
        this.c = pd9Var;
        this.d = fjuVar;
        this.e = snapshotStateList;
        this.f = od9Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        wce wceVar;
        nml nmlVar;
        pd9 pd9Var;
        boolean zJ;
        Object objO0;
        rk5 rk5Var = (rk5) obj;
        byte b = 3;
        if ((((Number) obj2).intValue() & 3) == 2) {
            wce wceVar2 = (wce) rk5Var;
            if (wceVar2.W()) {
                wceVar2.w0();
            } else {
                wceVar = (wce) rk5Var;
                nmlVar = this.b;
                boolean zJ2 = wceVar.j(nmlVar);
                pd9Var = this.c;
                zJ = zJ2 | wceVar.j(pd9Var);
                objO0 = wceVar.o0();
                if (zJ || objO0 == qk5.a) {
                    objO0 = new gd8(this.e, nmlVar, pd9Var, b);
                    wceVar.R0(objO0);
                }
                isg.f(nmlVar, (Function1) objO0, wceVar);
                a930.f(nmlVar, this.d, szr.K(-497631156, wceVar, new p49(this.f, nmlVar, (byte) 1)), wceVar, 384);
            }
        } else {
            wceVar = (wce) rk5Var;
            nmlVar = this.b;
            boolean zJ3 = wceVar.j(nmlVar);
            pd9Var = this.c;
            zJ = zJ3 | wceVar.j(pd9Var);
            objO0 = wceVar.o0();
            if (zJ) {
                objO0 = new gd8(this.e, nmlVar, pd9Var, b);
                wceVar.R0(objO0);
            } else {
                objO0 = new gd8(this.e, nmlVar, pd9Var, b);
                wceVar.R0(objO0);
            }
            isg.f(nmlVar, (Function1) objO0, wceVar);
            a930.f(nmlVar, this.d, szr.K(-497631156, wceVar, new p49(this.f, nmlVar, (byte) 1)), wceVar, 384);
        }
        return Unit.a;
    }
}
