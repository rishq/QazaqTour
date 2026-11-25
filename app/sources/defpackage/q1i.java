package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class q1i implements iju, eju {
    public final jju b;
    public final eju c;
    public final ohl d;

    public q1i(iju ijuVar, Map map, eju ejuVar) {
        gzh gzhVar = new gzh(ijuVar, (byte) 3);
        bx9 bx9Var = kju.a;
        this.b = new jju(map, gzhVar);
        this.c = ejuVar;
        ohl ohlVar = kuu.a;
        this.d = new ohl();
    }

    @Override // defpackage.iju
    public final hju a(String str, Function0 function0) {
        return this.b.a(str, function0);
    }

    @Override // defpackage.eju
    public final void b(Object obj, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-858296452);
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
            this.c.b(obj, gh5Var, wceVar, i2 & 126);
            boolean zJ = wceVar.j(this) | wceVar.j(obj);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new um2(this, obj, (byte) 10);
                wceVar.R0(objO0);
            }
            isg.f(obj, (Function1) objO0, wceVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dh5((eju) this, obj, gh5Var, i, (byte) 3);
        }
    }

    @Override // defpackage.eju
    public final void c(Object obj) {
        this.c.c(obj);
    }

    @Override // defpackage.iju
    public final boolean d(Object obj) {
        return this.b.d(obj);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0044 A[LOOP:0: B:5:0x000d->B:15:0x0044, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0047 A[EDGE_INSN: B:19:0x0047->B:16:0x0047 BREAK  A[LOOP:0: B:5:0x000d->B:15:0x0044], SYNTHETIC] */
    @Override // defpackage.iju
    public final Map e() {
        ohl ohlVar = this.d;
        Object[] objArr = ohlVar.b;
        long[] jArr = ohlVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            this.c.c(objArr[(i << 3) + i3]);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return this.b.e();
    }

    @Override // defpackage.iju
    public final Object f(String str) {
        return this.b.f(str);
    }
}
