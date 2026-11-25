package defpackage;

import com.google.protobuf.InvalidProtocolBufferException;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bi4 {
    public final /* synthetic */ byte b;
    public int c;
    public Object d;

    public bi4() {
        this.b = (byte) 0;
        this.d = new x42();
    }

    public static int b(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long c(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public abstract String A();

    public abstract int B();

    public abstract int C();

    public abstract long D();

    public void E(char[] cArr) {
        cArr.getClass();
        synchronized (this) {
            try {
                int i = this.c;
                if (cArr.length + i < m52.a) {
                    this.c = i + cArr.length;
                    ((x42) this.d).addLast(cArr);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract boolean F(int i);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void G() throws InvalidProtocolBufferException, androidx.datastore.preferences.protobuf.InvalidProtocolBufferException {
        boolean zF;
        boolean zF2;
        switch (this.b) {
            case 1:
                do {
                    int iB = B();
                    if (iB == 0) {
                        return;
                    }
                    int i = this.c;
                    if (i >= 100) {
                        throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                    }
                    this.c = i + 1;
                    zF = F(iB);
                    this.c--;
                } while (zF);
                return;
            default:
                do {
                    int iB2 = B();
                    if (iB2 == 0) {
                        return;
                    }
                    int i2 = this.c;
                    if (i2 >= 100) {
                        throw new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                    }
                    this.c = i2 + 1;
                    zF2 = F(iB2);
                    this.c--;
                } while (zF2);
                return;
        }
    }

    public char[] H(int i) {
        char[] cArr;
        synchronized (this) {
            x42 x42Var = (x42) this.d;
            cArr = null;
            char[] cArr2 = (char[]) (x42Var.isEmpty() ? null : x42Var.removeLast());
            if (cArr2 != null) {
                this.c -= cArr2.length;
                cArr = cArr2;
            }
        }
        return cArr == null ? new char[i] : cArr;
    }

    public abstract void a(int i);

    public abstract int d();

    public abstract boolean e();

    public i530 h(i530 i530Var, List list) {
        i530Var.getClass();
        list.getClass();
        return i530Var;
    }

    public abstract void j(int i);

    public abstract int k(int i);

    public abstract boolean l();

    public abstract xr3 m();

    public abstract yr3 n();

    public abstract double o();

    public abstract int p();

    public abstract int q();

    public abstract long r();

    public abstract float s();

    public abstract int t();

    public abstract long u();

    public abstract int v();

    public abstract long w();

    public abstract int x();

    public abstract long y();

    public abstract String z();

    public bi4(int i) {
        this.b = (byte) 3;
        this.c = i;
    }

    public void f(o430 o430Var) {
    }

    public void g(o430 o430Var) {
    }

    public z930 i(o430 o430Var, z930 z930Var) {
        return z930Var;
    }
}
