package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fju implements eju {
    public static final fzq f = new fzq(new oh5(18), new ebu(4), 19);
    public final Map b;
    public final nhl c;
    public iju d;
    public final vz e;

    public fju(Map map) {
        this.b = map;
        long[] jArr = juu.a;
        this.c = new nhl();
        this.e = new vz(this, (byte) 26);
    }

    @Override // defpackage.eju
    public final void b(Object obj, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(533563200);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (wceVar.j(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(this) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.I0(obj);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                vz vzVar = this.e;
                if (!((Boolean) vzVar.invoke(obj)).booleanValue()) {
                    wg3.l(d6e.n("Type of the key ", " is not supported. On Android you can only use types which can be stored inside the Bundle.", obj));
                    return;
                }
                Map map = (Map) this.b.get(obj);
                bx9 bx9Var = kju.a;
                mju mjuVar = new mju(new jju(map, vzVar));
                wceVar.R0(mjuVar);
                objO0 = mjuVar;
            }
            mju mjuVar2 = (mju) objO0;
            isg.c(new cor[]{kju.a.a(mjuVar2), n7j.a().a(mjuVar2)}, gh5Var, wceVar, (i2 & SyslogConstants.LOG_ALERT) | 8);
            Unit unit = Unit.a;
            boolean zJ = wceVar.j(this) | wceVar.j(obj) | wceVar.j(mjuVar2);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new geb(this, obj, mjuVar2, b);
                wceVar.R0(objO1);
            }
            isg.f(unit, (Function1) objO1, wceVar);
            wceVar.F();
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dh5((eju) this, obj, gh5Var, i, (byte) 4);
        }
    }

    @Override // defpackage.eju
    public final void c(Object obj) {
        if (this.c.j(obj) == null) {
            this.b.remove(obj);
        }
    }
}
