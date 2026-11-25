package defpackage;

import com.google.android.gms.internal.ads.zzaz;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ys30 implements cs30 {
    public static final int[] l = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] m = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] n;
    public static final byte[] o;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public es30 g;
    public xs30 h;
    public gs30 j;
    public boolean k;
    public final byte[] a = new byte[1];
    public int f = -1;
    public xs30 i = new bs30();

    static {
        int i = vi50.a;
        Charset charset = StandardCharsets.UTF_8;
        n = "#!AMR\n".getBytes(charset);
        o = "#!AMR-WB\n".getBytes(charset);
    }

    public final boolean a(ds30 ds30Var) {
        ds30Var.j();
        byte[] bArr = n;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        ds30Var.F(bArr2, 0, length);
        if (Arrays.equals(bArr2, bArr)) {
            this.b = false;
            ds30Var.z(bArr.length);
            return true;
        }
        ds30Var.j();
        byte[] bArr3 = o;
        int length2 = bArr3.length;
        byte[] bArr4 = new byte[length2];
        ds30Var.F(bArr4, 0, length2);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.b = true;
        ds30Var.z(bArr3.length);
        return true;
    }

    @Override // defpackage.cs30
    public final List k() {
        m160 m160Var = o160.c;
        return g260.f;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fc  */
    @Override // defpackage.cs30
    public final int l(ds30 ds30Var, s5d s5dVar) throws zzaz {
        byte b;
        int iD;
        int i;
        i150.c(this.h);
        int i2 = vi50.a;
        if (((tr30) ds30Var).e == 0 && !a(ds30Var)) {
            throw zzaz.a(null, "Could not find AMR header.");
        }
        boolean z = this.k;
        int[] iArr = l;
        int[] iArr2 = m;
        if (!z) {
            this.k = true;
            boolean z2 = this.b;
            String str = true != z2 ? "audio/amr" : "audio/amr-wb";
            String str2 = true != z2 ? "audio/3gpp" : "audio/amr-wb";
            int i3 = true != z2 ? 8000 : 16000;
            int i4 = z2 ? iArr2[8] : iArr[7];
            xs30 xs30Var = this.h;
            r570 r570Var = new r570();
            r570Var.a(str);
            r570Var.c(str2);
            r570Var.m = i4;
            r570Var.B = 1;
            r570Var.C = i3;
            xs30Var.f(new r670(r570Var));
        }
        byte[] bArr = this.a;
        int i5 = this.e;
        if (i5 == 0) {
            try {
                ((tr30) ds30Var).g = 0;
                ((tr30) ds30Var).B(bArr, 0, 1, false);
                byte b2 = bArr[0];
                if ((b2 & 131) > 0) {
                    throw zzaz.a(null, "Invalid padding bits for frame header " + ((int) b2));
                }
                boolean z3 = this.b;
                int i6 = (b2 >> 3) & 15;
                if (!z3) {
                    if (!z3) {
                        if (i6 >= 12 && i6 <= 14) {
                        }
                    }
                    throw zzaz.a(null, "Illegal AMR " + (true != z3 ? "NB" : "WB") + " frame type " + i6);
                }
                if (i6 >= 10 && i6 <= 13) {
                    if (!z3) {
                        if (i6 >= 12) {
                        }
                    }
                    if (true != z3) {
                    }
                    throw zzaz.a(null, "Illegal AMR " + (true != z3 ? "NB" : "WB") + " frame type " + i6);
                }
                i5 = z3 ? iArr2[i6] : iArr[i6];
                this.d = i5;
                this.e = i5;
                if (this.f == -1) {
                    this.f = i5;
                }
                iD = this.i.d(ds30Var, i5, true);
                if (iD == -1) {
                    b = -1;
                } else {
                    i = this.e - iD;
                    this.e = i;
                    if (i <= 0) {
                        this.i.c(this.c, 1, this.d, 0, null);
                        this.c += 20000;
                    }
                    b = 0;
                }
            } catch (EOFException unused) {
            }
        } else {
            iD = this.i.d(ds30Var, i5, true);
            if (iD == -1) {
                b = -1;
            } else {
                i = this.e - iD;
                this.e = i;
                if (i <= 0) {
                    this.i.c(this.c, 1, this.d, 0, null);
                    this.c += 20000;
                }
                b = 0;
            }
        }
        if (this.j == null) {
            gs30 gs30Var = new gs30(-9223372036854775807L, 0L);
            this.j = gs30Var;
            this.g.w(gs30Var);
        }
        return b == -1 ? -1 : 0;
    }

    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        this.c = 0L;
        this.d = 0;
        this.e = 0;
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) {
        return a(ds30Var);
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        this.g = es30Var;
        xs30 xs30VarV = es30Var.v(0, 1);
        this.h = xs30VarV;
        this.i = xs30VarV;
        es30Var.u();
    }
}
