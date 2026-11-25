package defpackage;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class tfx implements cbt, bbt {
    public final m05 b;
    public final Function1 c;

    public tfx(m05 m05Var, Function1 function1) {
        this.b = m05Var;
        this.c = function1;
    }

    @Override // defpackage.bbt
    public final /* synthetic */ vz4 a(rk5 rk5Var, int i) {
        return new vz4(d(rk5Var));
    }

    @Override // defpackage.cbt
    public final /* synthetic */ g05 b(Context context) {
        return new g05(c(context));
    }

    public final int c(Context context) {
        context.getClass();
        return this.b.a(context);
    }

    public final long d(rk5 rk5Var) {
        vz4 vz4Var;
        wce wceVar = (wce) rk5Var;
        wceVar.F0(1116168041);
        Function1 function1 = this.c;
        if (function1 == null) {
            wceVar.F0(125369303);
            wceVar.C();
            vz4Var = null;
        } else {
            wceVar.F0(-1104334486);
            vz4Var = (vz4) function1.invoke(wceVar.n(b39.a));
            long j = vz4Var.a;
            wceVar.C();
        }
        long j2 = vz4Var != null ? vz4Var.a : vz4.h;
        wceVar.C();
        return j2;
    }

    public final long e(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(581302866);
        long jC = this.b.c(wceVar);
        wceVar.C();
        return jC;
    }
}
