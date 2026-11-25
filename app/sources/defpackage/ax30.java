package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ax30 extends fcx {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean i(rd50 rd50Var, byte[] bArr) {
        if (rd50Var.n() < 8) {
            return false;
        }
        int i = rd50Var.b;
        byte[] bArr2 = new byte[8];
        rd50Var.f(bArr2, 0, 8);
        rd50Var.j(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // defpackage.fcx
    public final long e(rd50 rd50Var) {
        byte[] bArr = rd50Var.a;
        return (((long) this.e) * a3j.N(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // defpackage.fcx
    public final void f(boolean z) {
        super.f(z);
        if (z) {
            this.n = false;
        }
    }

    @Override // defpackage.fcx
    public final boolean g(rd50 rd50Var, long j, m330 m330Var) {
        if (i(rd50Var, o)) {
            byte[] bArrCopyOf = Arrays.copyOf(rd50Var.a, rd50Var.c);
            int i = bArrCopyOf[9] & 255;
            ArrayList arrayListM = a3j.M(bArrCopyOf);
            if (((r670) m330Var.c) == null) {
                r570 r570Var = new r570();
                r570Var.a("audio/ogg");
                r570Var.c("audio/opus");
                r570Var.B = i;
                r570Var.C = 48000;
                r570Var.o = arrayListM;
                m330Var.c = new r670(r570Var);
                return true;
            }
        } else {
            boolean zI = i(rd50Var, p);
            r670 r670Var = (r670) m330Var.c;
            if (!zI) {
                i150.c(r670Var);
                return false;
            }
            i150.c(r670Var);
            if (!this.n) {
                this.n = true;
                rd50Var.k(8);
                f440 f440VarU = b3j.U(o160.u((String[]) b3j.V(rd50Var, false, false).c));
                if (f440VarU != null) {
                    r670 r670Var2 = (r670) m330Var.c;
                    r670Var2.getClass();
                    r570 r570Var2 = new r570(r670Var2);
                    r570Var2.j = f440VarU.b(((r670) m330Var.c).k);
                    m330Var.c = new r670(r570Var2);
                }
            }
        }
        return true;
    }
}
