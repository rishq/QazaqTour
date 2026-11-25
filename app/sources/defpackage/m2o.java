package defpackage;

import androidx.media3.common.ParserException;
import com.google.android.gms.internal.ads.zzaz;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m2o {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f;
    public final Object g;

    public m2o(byte b) {
        switch (b) {
            case 1:
                this.f = new int[255];
                this.g = new rd50(255);
                break;
            default:
                this.f = new int[255];
                this.g = new lop(255);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public boolean a(d7c d7cVar, boolean z) throws ParserException, EOFException {
        boolean zG;
        boolean zG2;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        lop lopVar = (lop) this.g;
        lopVar.J(27);
        try {
            zG = d7cVar.g(lopVar.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            zG = false;
        }
        if (zG && lopVar.B() == 1332176723) {
            if (lopVar.z() == 0) {
                this.a = lopVar.z();
                this.b = lopVar.p();
                lopVar.q();
                lopVar.q();
                lopVar.q();
                ?? Z = lopVar.z();
                this.c = Z;
                this.d = Z + 27;
                lopVar.J(Z);
                try {
                    zG2 = d7cVar.g(lopVar.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    zG2 = false;
                }
                if (zG2) {
                    for (int i = 0; i < this.c; i++) {
                        int iZ = lopVar.z();
                        this.f[i] = iZ;
                        this.e += iZ;
                    }
                    return true;
                }
            } else if (!z) {
                throw ParserException.d("unsupported bit stream revision");
            }
        }
        return false;
    }

    public boolean b(d7c d7cVar, long j) {
        boolean zG;
        lop lopVar = (lop) this.g;
        ln1.w(d7cVar.getPosition() == d7cVar.q());
        lopVar.J(4);
        while (true) {
            if (j != -1 && d7cVar.getPosition() + 4 >= j) {
                break;
            }
            try {
                zG = d7cVar.g(lopVar.a, 0, 4, true);
            } catch (EOFException unused) {
                zG = false;
            }
            if (!zG) {
                break;
            }
            lopVar.M(0);
            if (lopVar.B() == 1332176723) {
                d7cVar.l();
                return true;
            }
            d7cVar.H(1);
        }
        do {
            if (j != -1 && d7cVar.getPosition() >= j) {
                break;
            }
        } while (d7cVar.x(1) != -1);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public boolean c(ds30 ds30Var, boolean z) throws zzaz, EOFException {
        boolean zB;
        boolean zB2;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        rd50 rd50Var = (rd50) this.g;
        rd50Var.g(27);
        try {
            zB = ds30Var.B(rd50Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            zB = false;
        }
        if (zB && rd50Var.B() == 1332176723) {
            if (rd50Var.t() == 0) {
                this.a = rd50Var.t();
                this.b = rd50Var.y();
                rd50Var.z();
                rd50Var.z();
                rd50Var.z();
                ?? T = rd50Var.t();
                this.c = T;
                this.d = T + 27;
                rd50Var.g(T);
                try {
                    zB2 = ds30Var.B(rd50Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    zB2 = false;
                }
                if (zB2) {
                    for (int i = 0; i < this.c; i++) {
                        int iT = rd50Var.t();
                        this.f[i] = iT;
                        this.e += iT;
                    }
                    return true;
                }
            } else if (!z) {
                throw zzaz.b("unsupported bit stream revision");
            }
        }
        return false;
    }

    public boolean d(ds30 ds30Var, long j) {
        boolean zB;
        rd50 rd50Var = (rd50) this.g;
        i150.d(ds30Var.d() == ds30Var.c());
        rd50Var.g(4);
        while (true) {
            if (j != -1 && ds30Var.d() + 4 >= j) {
                break;
            }
            try {
                zB = ds30Var.B(rd50Var.a, 0, 4, true);
            } catch (EOFException unused) {
                zB = false;
            }
            if (!zB) {
                break;
            }
            rd50Var.j(0);
            if (rd50Var.B() == 1332176723) {
                ds30Var.j();
                return true;
            }
            ds30Var.z(1);
        }
        do {
            if (j != -1 && ds30Var.d() >= j) {
                break;
            }
        } while (ds30Var.i() != -1);
        return false;
    }
}
