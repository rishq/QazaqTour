package androidx.datastore.preferences.protobuf;

import defpackage.a6c;
import defpackage.bi4;
import defpackage.bwg;
import defpackage.d730;
import defpackage.fwg;
import defpackage.js4;
import defpackage.k530;
import defpackage.kwu;
import defpackage.snr;
import defpackage.yr3;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final bi4 a;
    public int b;
    public int c;
    public int d = 0;

    public d(bi4 bi4Var) {
        Charset charset = fwg.a;
        this.a = bi4Var;
        bi4Var.d = this;
    }

    public static void y(int i) throws InvalidProtocolBufferException {
        if ((i & 3) != 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
    }

    public static void z(int i) throws InvalidProtocolBufferException {
        if ((i & 7) != 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
    }

    public final int a() {
        int iB = this.d;
        if (iB != 0) {
            this.b = iB;
            this.d = 0;
        } else {
            iB = this.a.B();
            this.b = iB;
        }
        if (iB == 0 || iB == this.c) {
            return Integer.MAX_VALUE;
        }
        return iB >>> 3;
    }

    public final void b(Object obj, kwu kwuVar, a6c a6cVar) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            kwuVar.f(obj, this, a6cVar);
            if (this.b != this.c) {
                throw new InvalidProtocolBufferException("Failed to parse the message.");
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public final void c(Object obj, kwu kwuVar, a6c a6cVar) throws InvalidProtocolBufferException {
        bi4 bi4Var = this.a;
        int iC = bi4Var.C();
        if (bi4Var.c >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iK = bi4Var.k(iC);
        bi4Var.c++;
        kwuVar.f(obj, this, a6cVar);
        bi4Var.a(0);
        bi4Var.c--;
        bi4Var.j(iK);
    }

    public final void d(bwg bwgVar) throws InvalidProtocolBufferException {
        int iB;
        int i = this.b & 7;
        bi4 bi4Var = this.a;
        if (i == 0) {
            do {
                bwgVar.add(Boolean.valueOf(bi4Var.l()));
                if (bi4Var.e()) {
                    return;
                } else {
                    iB = bi4Var.B();
                }
            } while (iB == this.b);
            this.d = iB;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iD = bi4Var.d() + bi4Var.C();
        do {
            bwgVar.add(Boolean.valueOf(bi4Var.l()));
        } while (bi4Var.d() < iD);
        v(iD);
    }

    public final yr3 e() throws InvalidProtocolBufferException.InvalidWireTypeException {
        w(2);
        return this.a.n();
    }

    public final void f(bwg bwgVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iB;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            bwgVar.add(e());
            bi4 bi4Var = this.a;
            if (bi4Var.e()) {
                return;
            } else {
                iB = bi4Var.B();
            }
        } while (iB == this.b);
        this.d = iB;
    }

    public final void g(bwg bwgVar) throws InvalidProtocolBufferException {
        int iB;
        int i = this.b & 7;
        bi4 bi4Var = this.a;
        if (i == 1) {
            do {
                bwgVar.add(Double.valueOf(bi4Var.o()));
                if (bi4Var.e()) {
                    return;
                } else {
                    iB = bi4Var.B();
                }
            } while (iB == this.b);
            this.d = iB;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iC = bi4Var.C();
        z(iC);
        int iD = bi4Var.d() + iC;
        do {
            bwgVar.add(Double.valueOf(bi4Var.o()));
        } while (bi4Var.d() < iD);
    }

    public final void h(bwg bwgVar) throws InvalidProtocolBufferException {
        int iB;
        int i = this.b & 7;
        bi4 bi4Var = this.a;
        if (i == 0) {
            do {
                bwgVar.add(Integer.valueOf(bi4Var.p()));
                if (bi4Var.e()) {
                    return;
                } else {
                    iB = bi4Var.B();
                }
            } while (iB == this.b);
            this.d = iB;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iD = bi4Var.d() + bi4Var.C();
        do {
            bwgVar.add(Integer.valueOf(bi4Var.p()));
        } while (bi4Var.d() < iD);
        v(iD);
    }

    public final Object i(d730 d730Var, Class cls, a6c a6cVar) throws InvalidProtocolBufferException {
        int i = js4.a[d730Var.ordinal()];
        bi4 bi4Var = this.a;
        switch (i) {
            case 1:
                w(0);
                return Boolean.valueOf(bi4Var.l());
            case 2:
                return e();
            case 3:
                w(1);
                return Double.valueOf(bi4Var.o());
            case 4:
                w(0);
                return Integer.valueOf(bi4Var.p());
            case 5:
                w(5);
                return Integer.valueOf(bi4Var.q());
            case 6:
                w(1);
                return Long.valueOf(bi4Var.r());
            case 7:
                w(5);
                return Float.valueOf(bi4Var.s());
            case 8:
                w(0);
                return Integer.valueOf(bi4Var.t());
            case 9:
                w(0);
                return Long.valueOf(bi4Var.u());
            case 10:
                w(2);
                kwu kwuVarA = snr.c.a(cls);
                e eVarD = kwuVarA.d();
                c(eVarD, kwuVarA, a6cVar);
                kwuVarA.b(eVarD);
                return eVarD;
            case 11:
                w(5);
                return Integer.valueOf(bi4Var.v());
            case 12:
                w(1);
                return Long.valueOf(bi4Var.w());
            case 13:
                w(0);
                return Integer.valueOf(bi4Var.x());
            case 14:
                w(0);
                return Long.valueOf(bi4Var.y());
            case 15:
                w(2);
                return bi4Var.A();
            case 16:
                w(0);
                return Integer.valueOf(bi4Var.C());
            case 17:
                w(0);
                return Long.valueOf(bi4Var.D());
            default:
                k530.l("unsupported field type.");
                return null;
        }
    }

    public final void j(bwg bwgVar) throws InvalidProtocolBufferException {
        int iB;
        int i = this.b & 7;
        bi4 bi4Var = this.a;
        if (i == 2) {
            int iC = bi4Var.C();
            y(iC);
            int iD = bi4Var.d() + iC;
            do {
                bwgVar.add(Integer.valueOf(bi4Var.q()));
            } while (bi4Var.d() < iD);
            return;
        }
        if (i != 5) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            bwgVar.add(Integer.valueOf(bi4Var.q()));
            if (bi4Var.e()) {
                return;
            } else {
                iB = bi4Var.B();
            }
        } while (iB == this.b);
        this.d = iB;
    }

    public final void k(bwg bwgVar) throws InvalidProtocolBufferException {
        int iB;
        int i = this.b & 7;
        bi4 bi4Var = this.a;
        if (i == 1) {
            do {
                bwgVar.add(Long.valueOf(bi4Var.r()));
                if (bi4Var.e()) {
                    return;
                } else {
                    iB = bi4Var.B();
                }
            } while (iB == this.b);
            this.d = iB;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iC = bi4Var.C();
        z(iC);
        int iD = bi4Var.d() + iC;
        do {
            bwgVar.add(Long.valueOf(bi4Var.r()));
        } while (bi4Var.d() < iD);
    }

    public final void l(bwg bwgVar) throws InvalidProtocolBufferException {
        int iB;
        int i = this.b & 7;
        bi4 bi4Var = this.a;
        if (i == 2) {
            int iC = bi4Var.C();
            y(iC);
            int iD = bi4Var.d() + iC;
            do {
                bwgVar.add(Float.valueOf(bi4Var.s()));
            } while (bi4Var.d() < iD);
            return;
        }
        if (i != 5) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            bwgVar.add(Float.valueOf(bi4Var.s()));
            if (bi4Var.e()) {
                return;
            } else {
                iB = bi4Var.B();
            }
        } while (iB == this.b);
        this.d = iB;
    }

    public final void m(bwg bwgVar) throws InvalidProtocolBufferException {
        int iB;
        int i = this.b & 7;
        bi4 bi4Var = this.a;
        if (i == 0) {
            do {
                bwgVar.add(Integer.valueOf(bi4Var.t()));
                if (bi4Var.e()) {
                    return;
                } else {
                    iB = bi4Var.B();
                }
            } while (iB == this.b);
            this.d = iB;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iD = bi4Var.d() + bi4Var.C();
        do {
            bwgVar.add(Integer.valueOf(bi4Var.t()));
        } while (bi4Var.d() < iD);
        v(iD);
    }

    public final void n(bwg bwgVar) throws InvalidProtocolBufferException {
        int iB;
        int i = this.b & 7;
        bi4 bi4Var = this.a;
        if (i == 0) {
            do {
                bwgVar.add(Long.valueOf(bi4Var.u()));
                if (bi4Var.e()) {
                    return;
                } else {
                    iB = bi4Var.B();
                }
            } while (iB == this.b);
            this.d = iB;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iD = bi4Var.d() + bi4Var.C();
        do {
            bwgVar.add(Long.valueOf(bi4Var.u()));
        } while (bi4Var.d() < iD);
        v(iD);
    }

    public final void o(bwg bwgVar) throws InvalidProtocolBufferException {
        int iB;
        int i = this.b & 7;
        bi4 bi4Var = this.a;
        if (i == 2) {
            int iC = bi4Var.C();
            y(iC);
            int iD = bi4Var.d() + iC;
            do {
                bwgVar.add(Integer.valueOf(bi4Var.v()));
            } while (bi4Var.d() < iD);
            return;
        }
        if (i != 5) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            bwgVar.add(Integer.valueOf(bi4Var.v()));
            if (bi4Var.e()) {
                return;
            } else {
                iB = bi4Var.B();
            }
        } while (iB == this.b);
        this.d = iB;
    }

    public final void p(bwg bwgVar) throws InvalidProtocolBufferException {
        int iB;
        int i = this.b & 7;
        bi4 bi4Var = this.a;
        if (i == 1) {
            do {
                bwgVar.add(Long.valueOf(bi4Var.w()));
                if (bi4Var.e()) {
                    return;
                } else {
                    iB = bi4Var.B();
                }
            } while (iB == this.b);
            this.d = iB;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iC = bi4Var.C();
        z(iC);
        int iD = bi4Var.d() + iC;
        do {
            bwgVar.add(Long.valueOf(bi4Var.w()));
        } while (bi4Var.d() < iD);
    }

    public final void q(bwg bwgVar) throws InvalidProtocolBufferException {
        int iB;
        int i = this.b & 7;
        bi4 bi4Var = this.a;
        if (i == 0) {
            do {
                bwgVar.add(Integer.valueOf(bi4Var.x()));
                if (bi4Var.e()) {
                    return;
                } else {
                    iB = bi4Var.B();
                }
            } while (iB == this.b);
            this.d = iB;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iD = bi4Var.d() + bi4Var.C();
        do {
            bwgVar.add(Integer.valueOf(bi4Var.x()));
        } while (bi4Var.d() < iD);
        v(iD);
    }

    public final void r(bwg bwgVar) throws InvalidProtocolBufferException {
        int iB;
        int i = this.b & 7;
        bi4 bi4Var = this.a;
        if (i == 0) {
            do {
                bwgVar.add(Long.valueOf(bi4Var.y()));
                if (bi4Var.e()) {
                    return;
                } else {
                    iB = bi4Var.B();
                }
            } while (iB == this.b);
            this.d = iB;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iD = bi4Var.d() + bi4Var.C();
        do {
            bwgVar.add(Long.valueOf(bi4Var.y()));
        } while (bi4Var.d() < iD);
        v(iD);
    }

    public final void s(bwg bwgVar, boolean z) throws InvalidProtocolBufferException.InvalidWireTypeException {
        String strZ;
        int iB;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            bi4 bi4Var = this.a;
            if (z) {
                w(2);
                strZ = bi4Var.A();
            } else {
                w(2);
                strZ = bi4Var.z();
            }
            bwgVar.add(strZ);
            if (bi4Var.e()) {
                return;
            } else {
                iB = bi4Var.B();
            }
        } while (iB == this.b);
        this.d = iB;
    }

    public final void t(bwg bwgVar) throws InvalidProtocolBufferException {
        int iB;
        int i = this.b & 7;
        bi4 bi4Var = this.a;
        if (i == 0) {
            do {
                bwgVar.add(Integer.valueOf(bi4Var.C()));
                if (bi4Var.e()) {
                    return;
                } else {
                    iB = bi4Var.B();
                }
            } while (iB == this.b);
            this.d = iB;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iD = bi4Var.d() + bi4Var.C();
        do {
            bwgVar.add(Integer.valueOf(bi4Var.C()));
        } while (bi4Var.d() < iD);
        v(iD);
    }

    public final void u(bwg bwgVar) throws InvalidProtocolBufferException {
        int iB;
        int i = this.b & 7;
        bi4 bi4Var = this.a;
        if (i == 0) {
            do {
                bwgVar.add(Long.valueOf(bi4Var.D()));
                if (bi4Var.e()) {
                    return;
                } else {
                    iB = bi4Var.B();
                }
            } while (iB == this.b);
            this.d = iB;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.b();
        }
        int iD = bi4Var.d() + bi4Var.C();
        do {
            bwgVar.add(Long.valueOf(bi4Var.D()));
        } while (bi4Var.d() < iD);
        v(iD);
    }

    public final void v(int i) throws InvalidProtocolBufferException {
        if (this.a.d() != i) {
            throw InvalidProtocolBufferException.e();
        }
    }

    public final void w(int i) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((this.b & 7) != i) {
            throw InvalidProtocolBufferException.b();
        }
    }

    public final boolean x() {
        int i;
        bi4 bi4Var = this.a;
        if (bi4Var.e() || (i = this.b) == this.c) {
            return false;
        }
        return bi4Var.F(i);
    }
}
