package defpackage;

import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p5d implements jb3 {
    public final u5d b;
    public final int c;
    public final s5d d = new s5d();

    public p5d(u5d u5dVar, int i) {
        this.b = u5dVar;
        this.c = i;
    }

    public final long a(d7c d7cVar) {
        s5d s5dVar;
        u5d u5dVar;
        int iG;
        while (true) {
            long jQ = d7cVar.q();
            long length = d7cVar.getLength() - 6;
            s5dVar = this.d;
            u5dVar = this.b;
            if (jQ >= length) {
                break;
            }
            long jQ2 = d7cVar.q();
            lop lopVar = new lop(17);
            int i = 0;
            boolean zQ = false;
            d7cVar.J(lopVar.a, 0, 2);
            char cG = lopVar.g(0, ByteOrder.BIG_ENDIAN);
            int i2 = this.c;
            if (cG != i2) {
                d7cVar.l();
                d7cVar.r((int) (jQ2 - d7cVar.getPosition()));
            } else {
                byte[] bArr = lopVar.a;
                while (i < 15 && (iG = d7cVar.G(bArr, 2 + i, 15 - i)) != -1) {
                    i += iG;
                }
                lopVar.L(i + 2);
                d7cVar.l();
                d7cVar.r((int) (jQ2 - d7cVar.getPosition()));
                zQ = yqk.q(lopVar, u5dVar, i2, s5dVar);
            }
            if (zQ) {
                break;
            }
            d7cVar.r(1);
        }
        if (d7cVar.q() < d7cVar.getLength() - 6) {
            return s5dVar.b;
        }
        d7cVar.r((int) (d7cVar.getLength() - d7cVar.q()));
        return u5dVar.j;
    }

    @Override // defpackage.jb3
    public final ib3 b(d7c d7cVar, long j) {
        long position = d7cVar.getPosition();
        long jA = a(d7cVar);
        long jQ = d7cVar.q();
        d7cVar.r(Math.max(6, this.b.c));
        long jA2 = a(d7cVar);
        long jQ2 = d7cVar.q();
        if (jA > j || jA2 <= j) {
            return jA2 <= j ? new ib3(jA2, -2, jQ2) : new ib3(jA, -1, position);
        }
        return new ib3(-9223372036854775807L, 0, jQ);
    }
}
