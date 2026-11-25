package defpackage;

import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p3g extends dey {
    public final /* synthetic */ i6 e;
    public final /* synthetic */ suv f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3g(String str, i6 i6Var, suv suvVar) {
        super(str, true);
        this.e = i6Var;
        this.f = suvVar;
    }

    @Override // defpackage.dey
    public final long a() {
        int i;
        long jA;
        c4g[] c4gVarArr;
        i6 i6Var = this.e;
        suv suvVar = this.f;
        els elsVar = new els();
        v3g v3gVar = (v3g) i6Var.c;
        synchronized (v3gVar.y) {
            synchronized (v3gVar) {
                try {
                    suv suvVar2 = v3gVar.s;
                    suv suvVar3 = new suv();
                    suvVar2.getClass();
                    for (int i2 = 0; i2 < 10; i2++) {
                        if (((1 << i2) & suvVar2.a) != 0) {
                            suvVar3.b(i2, suvVar2.b[i2]);
                        }
                    }
                    for (int i3 = 0; i3 < 10; i3++) {
                        if (((1 << i3) & suvVar.a) != 0) {
                            suvVar3.b(i3, suvVar.b[i3]);
                        }
                    }
                    elsVar.b = suvVar3;
                    jA = ((long) suvVar3.a()) - ((long) suvVar2.a());
                    c4gVarArr = (jA == 0 || v3gVar.c.isEmpty()) ? null : (c4g[]) v3gVar.c.values().toArray(new c4g[0]);
                    suv suvVar4 = (suv) elsVar.b;
                    suvVar4.getClass();
                    v3gVar.s = suvVar4;
                    v3gVar.k.c(new n3g(v3gVar.d + " onSettings", v3gVar, elsVar, (byte) 0), 0L);
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                v3gVar.y.a((suv) elsVar.b);
            } catch (IOException e) {
                eta etaVar = eta.PROTOCOL_ERROR;
                v3gVar.a(etaVar, etaVar, e);
            }
            Unit unit2 = Unit.a;
        }
        if (c4gVarArr == null) {
            return -1L;
        }
        for (c4g c4gVar : c4gVarArr) {
            synchronized (c4gVar) {
                c4gVar.f += jA;
                if (jA > 0) {
                    c4gVar.notifyAll();
                }
                Unit unit3 = Unit.a;
            }
        }
        return -1L;
    }
}
