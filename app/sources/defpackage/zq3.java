package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zq3 {
    public int a;
    public Object b = new x42();

    public static int e(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static long f(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    public static ch60 g(byte[] bArr, int i, int i2) {
        ch60 ch60Var = new ch60(bArr, i, i2);
        try {
            ch60Var.k(i2);
            return ch60Var;
        } catch (zzgwz e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract void A();

    public abstract void B(int i);

    public void a(byte[] bArr) {
        synchronized (this) {
            try {
                int i = this.a;
                if (bArr.length + i < m52.a) {
                    this.a = i + (bArr.length / 2);
                    ((x42) this.b).addLast(bArr);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public byte[] b(int i) {
        byte[] bArr;
        synchronized (this) {
            x42 x42Var = (x42) this.b;
            bArr = null;
            byte[] bArr2 = (byte[]) (x42Var.isEmpty() ? null : x42Var.removeLast());
            if (bArr2 != null) {
                this.a -= bArr2.length / 2;
                bArr = bArr2;
            }
        }
        return bArr == null ? new byte[i] : bArr;
    }

    public abstract boolean c();

    public abstract boolean d();

    public abstract double h();

    public abstract float i();

    public abstract int j();

    public abstract int k(int i);

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public abstract int o();

    public abstract int p();

    public abstract int q();

    public abstract int r();

    public abstract long s();

    public abstract long t();

    public abstract long u();

    public abstract long v();

    public abstract long w();

    public abstract xg60 x();

    public abstract String y();

    public abstract String z();
}
