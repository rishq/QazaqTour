package defpackage;

import androidx.compose.runtime.b;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gkg {
    public final cil a = new cil(new ekg[16]);
    public final uhl b;
    public long c;
    public final uhl d;

    public gkg() {
        Boolean bool = Boolean.FALSE;
        vlf vlfVar = vlf.t;
        this.b = b.d(bool, vlfVar);
        this.c = Long.MIN_VALUE;
        this.d = b.d(Boolean.TRUE, vlfVar);
    }

    public final void a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-318043801);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(null, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            if (((Boolean) ((nqw) this.d).getValue()).booleanValue() || ((Boolean) ((nqw) this.b).getValue()).booleanValue()) {
                wceVar.F0(-144841960);
                boolean zJ = wceVar.j(this);
                Object objO1 = wceVar.o0();
                if (zJ || objO1 == pk5Var) {
                    objO1 = new ffd(uhlVar, this, (Continuation) null);
                    wceVar.R0(objO1);
                }
                isg.k(wceVar, this, (Function2) objO1);
                wceVar.C();
            } else {
                wceVar.F0(-143455237);
                wceVar.C();
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(this, i, (byte) 6);
        }
    }
}
