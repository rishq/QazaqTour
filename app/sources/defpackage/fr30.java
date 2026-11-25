package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fr30 {
    public final br30 a;
    public final vj3 b = new vj3((byte) 4);
    public final quy c = new quy((byte) 1);
    public final quy d = new quy((byte) 1);
    public final m13 e;
    public long f;
    public gs40 g;
    public long h;
    public final m370 i;

    public fr30(m370 m370Var, br30 br30Var) {
        this.i = m370Var;
        this.a = br30Var;
        m13 m13Var = new m13();
        int i = 16;
        if (Integer.bitCount(16) != 1) {
            int iHighestOneBit = Integer.highestOneBit(15);
            i = iHighestOneBit + iHighestOneBit;
        }
        m13Var.a = 0;
        m13Var.b = 0;
        m13Var.d = new long[i];
        m13Var.c = i - 1;
        this.e = m13Var;
        this.f = -9223372036854775807L;
        this.g = gs40.d;
    }

    public final void a(long j, long j2) {
        int iA;
        m370 m370Var = this.i;
        w670 w670Var = (w670) m370Var.b;
        do {
            m13 m13Var = this.e;
            int i = m13Var.b;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                ea20.f();
                return;
            }
            long j3 = ((long[]) m13Var.d)[m13Var.a];
            Long l = (Long) this.d.k(j3);
            br30 br30Var = this.a;
            if (l != null && l.longValue() != this.h) {
                this.h = l.longValue();
                br30Var.e(2);
            }
            iA = this.a.a(j3, j, j2, this.h, false, this.b);
            if (iA != 0) {
                byte b = 1;
                if (iA != 1) {
                    if (iA == 2 || iA == 3) {
                        m13Var.B();
                        w670Var.h.execute(new v670(m370Var, b));
                        fbu.u(w670Var.d.remove());
                        throw null;
                    }
                }
            }
            gs40 gs40Var = (gs40) this.c.k(m13Var.B());
            if (gs40Var != null && !gs40Var.equals(gs40.d) && !gs40Var.equals(this.g)) {
                this.g = gs40Var;
                r570 r570Var = new r570();
                r570Var.s = gs40Var.a;
                r570Var.t = gs40Var.b;
                r570Var.c("video/raw");
                m370Var.a = new r670(r570Var);
                w670Var.h.execute(new v670(m370Var, gs40Var));
            }
            int i2 = br30Var.d;
            br30Var.d = 3;
            br30Var.i.getClass();
            br30Var.f = vi50.t(SystemClock.elapsedRealtime());
            if (((r670) m370Var.a) == null) {
                new r670(new r570());
            }
            wp60 wp60Var = w670Var.i;
            w670Var.b.getClass();
            System.nanoTime();
            wp60Var.getClass();
            fbu.u(w670Var.d.remove());
            throw null;
        } while (iA == 4);
    }
}
