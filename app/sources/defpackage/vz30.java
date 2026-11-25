package defpackage;

import android.util.Pair;
import com.google.android.gms.internal.ads.zzaz;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vz30 implements cs30 {
    public es30 a;
    public xs30 b;
    public int c;
    public long d;
    public uz30 e;
    public int f;
    public long g;

    @Override // defpackage.cs30
    public final List k() {
        m160 m160Var = o160.c;
        return g260.f;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x016e  */
    @Override // defpackage.cs30
    public final int l(ds30 ds30Var, s5d s5dVar) throws zzaz, EOFException, InterruptedIOException {
        int i;
        byte[] bArr;
        int i2;
        i150.c(this.b);
        int i3 = vi50.a;
        int i4 = this.c;
        int iR = 4;
        if (i4 == 0) {
            i150.f(((tr30) ds30Var).e == 0);
            int i5 = this.f;
            if (i5 != -1) {
                ((tr30) ds30Var).e(i5);
                this.c = 4;
                return 0;
            }
            if (!baj.h0(ds30Var)) {
                throw zzaz.a(null, "Unsupported or unrecognized wav file type.");
            }
            tr30 tr30Var = (tr30) ds30Var;
            tr30Var.e((int) (tr30Var.c() - tr30Var.e));
            this.c = 1;
            return 0;
        }
        long jY = -1;
        if (i4 == 1) {
            rd50 rd50Var = new rd50(8);
            tsg tsgVarB = tsg.b(ds30Var, rd50Var);
            if (tsgVarB.a != 1685272116) {
                i = 0;
                ((tr30) ds30Var).g = 0;
            } else {
                i = 0;
                tr30 tr30Var2 = (tr30) ds30Var;
                tr30Var2.a(8, false);
                rd50Var.j(0);
                tr30Var2.B(rd50Var.a, 0, 8, false);
                jY = rd50Var.y();
                tr30Var2.e(((int) tsgVarB.b) + 8);
            }
            this.d = jY;
            this.c = 2;
            return i;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                i150.f(this.g != -1);
                long j = this.g - ((tr30) ds30Var).e;
                uz30 uz30Var = this.e;
                uz30Var.getClass();
                return uz30Var.f(ds30Var, j) ? -1 : 0;
            }
            ((tr30) ds30Var).g = 0;
            tsg tsgVarI0 = baj.i0(1684108385, ds30Var, new rd50(8));
            tr30 tr30Var3 = (tr30) ds30Var;
            tr30Var3.e(8);
            Pair pairCreate = Pair.create(Long.valueOf(tr30Var3.e), Long.valueOf(tsgVarI0.b));
            this.f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j2 = this.d;
            if (j2 != -1 && jLongValue == 4294967295L) {
                jLongValue = j2;
            }
            long j3 = ((long) this.f) + jLongValue;
            this.g = j3;
            long j4 = tr30Var3.d;
            if (j4 != -1 && j3 > j4) {
                StringBuilder sbP = fbu.p(j3, "Data exceeds input length: ", ", ");
                sbP.append(j4);
                uwm.T("WavExtractor", sbP.toString());
                this.g = j4;
                j3 = j4;
            }
            uz30 uz30Var2 = this.e;
            uz30Var2.getClass();
            uz30Var2.e(this.f, j3);
            this.c = 4;
            return 0;
        }
        rd50 rd50Var2 = new rd50(16);
        long j5 = baj.i0(1718449184, ds30Var, rd50Var2).b;
        i150.f(j5 >= 16);
        tr30 tr30Var4 = (tr30) ds30Var;
        tr30Var4.B(rd50Var2.a, 0, 16, false);
        rd50Var2.j(0);
        int iR2 = rd50Var2.r();
        int iR3 = rd50Var2.r();
        int iQ = rd50Var2.q();
        rd50Var2.q();
        int iR4 = rd50Var2.r();
        int iR5 = rd50Var2.r();
        int i6 = ((int) j5) - 16;
        if (i6 > 0) {
            bArr = new byte[i6];
            tr30Var4.B(bArr, 0, i6, false);
        } else {
            bArr = vi50.f;
        }
        tr30Var4.e((int) (tr30Var4.c() - tr30Var4.e));
        mop mopVar = new mop();
        mopVar.a = iR3;
        mopVar.b = iQ;
        mopVar.c = iR4;
        mopVar.d = iR5;
        mopVar.e = bArr;
        if (iR2 == 17) {
            this.e = new tq20(this.a, this.b, mopVar);
        } else if (iR2 == 6) {
            this.e = new vq20(this.a, this.b, mopVar, "audio/g711-alaw", -1);
        } else if (iR2 == 7) {
            this.e = new vq20(this.a, this.b, mopVar, "audio/g711-mlaw", -1);
        } else {
            if (iR2 == 1) {
                iR = vi50.r(iR5);
                i2 = iR;
            } else {
                if (iR2 != 3) {
                    if (iR2 == 65534) {
                        iR = vi50.r(iR5);
                        i2 = iR;
                    }
                } else if (iR5 == 32) {
                    i2 = iR;
                }
                i2 = 0;
            }
            if (i2 == 0) {
                throw zzaz.b("Unsupported WAV format type: " + iR2);
            }
            this.e = new vq20(this.a, this.b, mopVar, "audio/raw", i2);
        }
        this.c = 3;
        return 0;
    }

    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        this.c = j == 0 ? 0 : 4;
        uz30 uz30Var = this.e;
        if (uz30Var != null) {
            uz30Var.a(j2);
        }
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) {
        return baj.h0(ds30Var);
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        this.a = es30Var;
        this.b = es30Var.v(0, 1);
        es30Var.u();
    }
}
