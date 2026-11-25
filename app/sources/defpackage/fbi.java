package defpackage;

import androidx.compose.runtime.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fbi {
    public final boolean a;
    public final uhl b;
    public final e6x c;
    public final e6x d;
    public final m4w e;
    public final uhl f;
    public final nfd g;

    public fbi(boolean z) {
        this.a = z;
        vlf vlfVar = vlf.t;
        this.b = b.d(null, vlfVar);
        Boolean bool = Boolean.FALSE;
        e6x e6xVarO = al6.O(bool);
        this.c = e6xVarO;
        e6x e6xVarO2 = al6.O(bool);
        this.d = e6xVarO2;
        this.e = cn1.b(10, 100, im3.DROP_OLDEST);
        this.f = b.d(null, vlfVar);
        this.g = new nfd(e6xVarO, e6xVarO2, new x00(3, null, (byte) 11));
    }

    public final ip9 a(rk5 rk5Var) {
        i4f i4fVar = (i4f) ((nqw) this.b).getValue();
        wce wceVar = (wce) rk5Var;
        if (i4fVar == null) {
            wceVar.F0(1665720368);
            wceVar.w(false);
            return null;
        }
        wceVar.F0(2131942897);
        long jI = isg.i(ln1.s0(wceVar, i4fVar.a), ln1.s0(wceVar, i4fVar.b));
        wceVar.w(false);
        return new ip9(jI);
    }

    public final ycd b() {
        return j740.v(oo3.r(this.e));
    }
}
