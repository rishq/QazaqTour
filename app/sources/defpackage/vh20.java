package defpackage;

import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vh20 {
    public final zk60 a;
    public final oh20 b;
    public final vj3 c = new vj3((byte) 3);
    public final quy d = new quy((byte) 0);
    public final quy e = new quy((byte) 0);
    public final jw2 f;
    public final ph20 g;
    public final i5d h;
    public long i;
    public long j;
    public long k;
    public pi20 l;
    public long m;

    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.Serializable, long[]] */
    public vh20(zk60 zk60Var, oh20 oh20Var, ph20 ph20Var, i5d i5dVar) {
        this.a = zk60Var;
        this.b = oh20Var;
        this.g = ph20Var;
        this.h = i5dVar;
        jw2 jw2Var = new jw2();
        int iHighestOneBit = Integer.bitCount(16) != 1 ? Integer.highestOneBit(15) << 1 : 16;
        jw2Var.a = 0;
        jw2Var.b = -1;
        jw2Var.c = 0;
        jw2Var.e = new long[iHighestOneBit];
        jw2Var.d = iHighestOneBit - 1;
        this.f = jw2Var;
        this.i = -9223372036854775807L;
        this.l = pi20.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        final zk60 zk60Var = this.a;
        ns8 ns8Var = (ns8) zk60Var.d;
        while (true) {
            jw2 jw2Var = this.f;
            int i = jw2Var.c;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                ea20.f();
                return;
            }
            long j3 = ((long[]) jw2Var.e)[jw2Var.a];
            Long l = (Long) this.e.f(j3);
            oh20 oh20Var = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                oh20Var.e(2);
            }
            i5d i5dVar = this.h;
            i5dVar.b(1000 * j3);
            long j4 = this.m;
            long jA = i5dVar.a();
            long j5 = i5dVar.h;
            oh20 oh20Var2 = this.b;
            vj3 vj3Var = this.c;
            int iA = oh20Var2.a(j3, j, j2, j4, false, false, jA, j5, vj3Var);
            if (iA != 5 && iA != 4) {
                this.g.a(j3, vj3Var.b);
            }
            final byte b = 0;
            final byte b2 = 1;
            if (iA == 0 || iA == 1) {
                this.j = j3;
                boolean z = iA == 0;
                long jC = jw2Var.c();
                pi20 pi20Var = (pi20) this.d.f(jC);
                if (pi20Var != null && !pi20Var.equals(pi20.d) && !pi20Var.equals(this.l)) {
                    this.l = pi20Var;
                    nud nudVar = new nud();
                    nudVar.v = pi20Var.a;
                    nudVar.w = pi20Var.b;
                    nudVar.o = b4l.n("video/raw");
                    zk60Var.c = new a(nudVar);
                    ns8Var.j.execute(new om8(zk60Var, pi20Var, (byte) 9));
                }
                long jNanoTime = z ? System.nanoTime() : vj3Var.c;
                b2 = oh20Var.e == 3 ? (byte) 0 : (byte) 1;
                oh20Var.e = 3;
                oh20Var.k.getClass();
                oh20Var.g = va20.Q(SystemClock.elapsedRealtime());
                if (b2 != 0 && ns8Var.f != null) {
                    ns8Var.j.execute(new Runnable() { // from class: ms8
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            zk60 zk60Var2 = zk60Var;
                            switch (b3) {
                                case 0:
                                    ((ns8) zk60Var2.d).i.a();
                                    break;
                                default:
                                    ((ns8) zk60Var2.d).i.c();
                                    break;
                            }
                        }
                    });
                }
                a aVar = (a) zk60Var.c;
                ns8Var.k.d(jC, jNanoTime, aVar == null ? new a(new nud()) : aVar, null);
                tpk tpkVar = (tpk) ns8Var.d.remove();
                tpkVar.c.P0(tpkVar.a, tpkVar.b, jNanoTime);
            } else if (iA == 2 || iA == 3) {
                this.j = j3;
                jw2Var.c();
                ns8Var.j.execute(new Runnable() { // from class: ms8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        zk60 zk60Var2 = zk60Var;
                        switch (b3) {
                            case 0:
                                ((ns8) zk60Var2.d).i.a();
                                break;
                            default:
                                ((ns8) zk60Var2.d).i.c();
                                break;
                        }
                    }
                });
                tpk tpkVar2 = (tpk) ns8Var.d.remove();
                wpk wpkVar = tpkVar2.c;
                gpk gpkVar = tpkVar2.a;
                int i2 = tpkVar2.b;
                Trace.beginSection("dropVideoBuffer");
                gpkVar.s(i2);
                Trace.endSection();
                wpkVar.U0(0, 1);
            } else {
                if (iA != 4) {
                    if (iA == 5) {
                        return;
                    }
                    k530.f(String.valueOf(iA));
                    return;
                }
                this.j = j3;
            }
        }
    }
}
