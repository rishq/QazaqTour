package defpackage;

import ch.qos.logback.classic.Level;
import com.google.android.gms.internal.ads.zzaz;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xy30 implements cs30 {
    public final rd50 c;
    public final xb4 d;
    public es30 e;
    public long f;
    public boolean h;
    public boolean i;
    public final ev a = new ev(true, null, 0, "audio/mp4a-latm", (byte) 1);
    public final rd50 b = new rd50(2048);
    public long g = -1;

    public xy30() {
        rd50 rd50Var = new rd50(10);
        this.c = rd50Var;
        byte[] bArr = rd50Var.a;
        this.d = new xb4(bArr, bArr.length, (byte) 4);
    }

    @Override // defpackage.cs30
    public final List k() {
        m160 m160Var = o160.c;
        return g260.f;
    }

    @Override // defpackage.cs30
    public final int l(ds30 ds30Var, s5d s5dVar) throws zzaz, EOFException, InterruptedIOException {
        i150.c(this.e);
        rd50 rd50Var = this.b;
        int iS = ((tr30) ds30Var).s(rd50Var.a, 0, 2048);
        if (!this.i) {
            this.e.w(new gs30(-9223372036854775807L, 0L));
            this.i = true;
        }
        if (iS == -1) {
            return -1;
        }
        rd50Var.j(0);
        rd50Var.i(iS);
        boolean z = this.h;
        ev evVar = this.a;
        if (!z) {
            evVar.q = this.f;
            this.h = true;
        }
        evVar.d(rd50Var);
        return 0;
    }

    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        this.h = false;
        this.a.c();
        this.f = j2;
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) throws EOFException, InterruptedIOException {
        rd50 rd50Var;
        tr30 tr30Var;
        int i = 0;
        while (true) {
            rd50Var = this.c;
            tr30Var = (tr30) ds30Var;
            tr30Var.B(rd50Var.a, 0, 10, false);
            rd50Var.j(0);
            if (rd50Var.v() != 4801587) {
                break;
            }
            rd50Var.k(3);
            int iS = rd50Var.s();
            i += iS + 10;
            tr30Var.a(iS, false);
        }
        tr30Var.g = 0;
        tr30Var.a(i, false);
        if (this.g == -1) {
            this.g = i;
        }
        int i2 = 0;
        int i3 = 0;
        int i4 = i;
        do {
            tr30Var.B(rd50Var.a, 0, 2, false);
            rd50Var.j(0);
            if ((rd50Var.x() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                tr30Var.B(rd50Var.a, 0, 4, false);
                xb4 xb4Var = this.d;
                xb4Var.I(14);
                int iV = xb4Var.v(13);
                if (iV <= 6) {
                    i4++;
                    tr30Var.g = 0;
                    tr30Var.a(i4, false);
                } else {
                    tr30Var.a(iV - 6, false);
                    i3 += iV;
                }
            } else {
                i4++;
                tr30Var.g = 0;
                tr30Var.a(i4, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i4 - i < 8192);
        return false;
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        this.e = es30Var;
        this.a.i(es30Var, new a010(Level.ALL_INT, 0, (byte) 1, 1));
        es30Var.u();
    }
}
