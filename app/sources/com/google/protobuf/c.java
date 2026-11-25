package com.google.protobuf;

import defpackage.aug;
import defpackage.b2i;
import defpackage.b730;
import defpackage.bi4;
import defpackage.dwg;
import defpackage.eg3;
import defpackage.fl9;
import defpackage.is4;
import defpackage.jwu;
import defpackage.k530;
import defpackage.rij;
import defpackage.rnr;
import defpackage.xr3;
import defpackage.y5c;
import defpackage.zbd;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final bi4 a;
    public int b;
    public int c;
    public int d = 0;

    public c(bi4 bi4Var) {
        Charset charset = dwg.a;
        this.a = bi4Var;
        bi4Var.d = this;
    }

    public static void y(int i) throws InvalidProtocolBufferException {
        if ((i & 3) != 0) {
            throw InvalidProtocolBufferException.f();
        }
    }

    public static void z(int i) throws InvalidProtocolBufferException {
        if ((i & 7) != 0) {
            throw InvalidProtocolBufferException.f();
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

    public final void b(Object obj, jwu jwuVar, y5c y5cVar) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            jwuVar.f(obj, this, y5cVar);
            if (this.b != this.c) {
                throw InvalidProtocolBufferException.f();
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public final void c(Object obj, jwu jwuVar, y5c y5cVar) throws InvalidProtocolBufferException {
        bi4 bi4Var = this.a;
        int iC = bi4Var.C();
        if (bi4Var.c >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iK = bi4Var.k(iC);
        bi4Var.c++;
        jwuVar.f(obj, this, y5cVar);
        bi4Var.a(0);
        bi4Var.c--;
        bi4Var.j(iK);
    }

    public final void d(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        boolean z = list instanceof eg3;
        int i = this.b;
        bi4 bi4Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Boolean.valueOf(bi4Var.l()));
                    if (bi4Var.e()) {
                        return;
                    } else {
                        iB = bi4Var.B();
                    }
                } while (iB == this.b);
                this.d = iB;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iD = bi4Var.d() + bi4Var.C();
            do {
                list.add(Boolean.valueOf(bi4Var.l()));
            } while (bi4Var.d() < iD);
            v(iD);
            return;
        }
        eg3 eg3Var = (eg3) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                eg3Var.f(bi4Var.l());
                if (bi4Var.e()) {
                    return;
                } else {
                    iB2 = bi4Var.B();
                }
            } while (iB2 == this.b);
            this.d = iB2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iD2 = bi4Var.d() + bi4Var.C();
        do {
            eg3Var.f(bi4Var.l());
        } while (bi4Var.d() < iD2);
        v(iD2);
    }

    public final xr3 e() throws InvalidProtocolBufferException.InvalidWireTypeException {
        w(2);
        return this.a.m();
    }

    public final void f(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iB;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            list.add(e());
            bi4 bi4Var = this.a;
            if (bi4Var.e()) {
                return;
            } else {
                iB = bi4Var.B();
            }
        } while (iB == this.b);
        this.d = iB;
    }

    public final void g(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        boolean z = list instanceof fl9;
        int i = this.b;
        bi4 bi4Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Double.valueOf(bi4Var.o()));
                    if (bi4Var.e()) {
                        return;
                    } else {
                        iB = bi4Var.B();
                    }
                } while (iB == this.b);
                this.d = iB;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iC = bi4Var.C();
            z(iC);
            int iD = bi4Var.d() + iC;
            do {
                list.add(Double.valueOf(bi4Var.o()));
            } while (bi4Var.d() < iD);
            return;
        }
        fl9 fl9Var = (fl9) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                fl9Var.f(bi4Var.o());
                if (bi4Var.e()) {
                    return;
                } else {
                    iB2 = bi4Var.B();
                }
            } while (iB2 == this.b);
            this.d = iB2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iC2 = bi4Var.C();
        z(iC2);
        int iD2 = bi4Var.d() + iC2;
        do {
            fl9Var.f(bi4Var.o());
        } while (bi4Var.d() < iD2);
    }

    public final void h(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        boolean z = list instanceof aug;
        int i = this.b;
        bi4 bi4Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(bi4Var.p()));
                    if (bi4Var.e()) {
                        return;
                    } else {
                        iB = bi4Var.B();
                    }
                } while (iB == this.b);
                this.d = iB;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iD = bi4Var.d() + bi4Var.C();
            do {
                list.add(Integer.valueOf(bi4Var.p()));
            } while (bi4Var.d() < iD);
            v(iD);
            return;
        }
        aug augVar = (aug) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                augVar.f(bi4Var.p());
                if (bi4Var.e()) {
                    return;
                } else {
                    iB2 = bi4Var.B();
                }
            } while (iB2 == this.b);
            this.d = iB2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iD2 = bi4Var.d() + bi4Var.C();
        do {
            augVar.f(bi4Var.p());
        } while (bi4Var.d() < iD2);
        v(iD2);
    }

    public final Object i(b730 b730Var, Class cls, y5c y5cVar) throws InvalidProtocolBufferException {
        int i = is4.a[b730Var.ordinal()];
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
                jwu jwuVarA = rnr.c.a(cls);
                d dVarD = jwuVarA.d();
                c(dVarD, jwuVarA, y5cVar);
                jwuVarA.b(dVarD);
                return dVarD;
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

    public final void j(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        boolean z = list instanceof aug;
        int i = this.b;
        bi4 bi4Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iC = bi4Var.C();
                y(iC);
                int iD = bi4Var.d() + iC;
                do {
                    list.add(Integer.valueOf(bi4Var.q()));
                } while (bi4Var.d() < iD);
                return;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.c();
            }
            do {
                list.add(Integer.valueOf(bi4Var.q()));
                if (bi4Var.e()) {
                    return;
                } else {
                    iB = bi4Var.B();
                }
            } while (iB == this.b);
            this.d = iB;
            return;
        }
        aug augVar = (aug) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int iC2 = bi4Var.C();
            y(iC2);
            int iD2 = bi4Var.d() + iC2;
            do {
                augVar.f(bi4Var.q());
            } while (bi4Var.d() < iD2);
            return;
        }
        if (i3 != 5) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            augVar.f(bi4Var.q());
            if (bi4Var.e()) {
                return;
            } else {
                iB2 = bi4Var.B();
            }
        } while (iB2 == this.b);
        this.d = iB2;
    }

    public final void k(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        boolean z = list instanceof rij;
        int i = this.b;
        bi4 bi4Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(bi4Var.r()));
                    if (bi4Var.e()) {
                        return;
                    } else {
                        iB = bi4Var.B();
                    }
                } while (iB == this.b);
                this.d = iB;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iC = bi4Var.C();
            z(iC);
            int iD = bi4Var.d() + iC;
            do {
                list.add(Long.valueOf(bi4Var.r()));
            } while (bi4Var.d() < iD);
            return;
        }
        rij rijVar = (rij) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                rijVar.f(bi4Var.r());
                if (bi4Var.e()) {
                    return;
                } else {
                    iB2 = bi4Var.B();
                }
            } while (iB2 == this.b);
            this.d = iB2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iC2 = bi4Var.C();
        z(iC2);
        int iD2 = bi4Var.d() + iC2;
        do {
            rijVar.f(bi4Var.r());
        } while (bi4Var.d() < iD2);
    }

    public final void l(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        boolean z = list instanceof zbd;
        int i = this.b;
        bi4 bi4Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iC = bi4Var.C();
                y(iC);
                int iD = bi4Var.d() + iC;
                do {
                    list.add(Float.valueOf(bi4Var.s()));
                } while (bi4Var.d() < iD);
                return;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.c();
            }
            do {
                list.add(Float.valueOf(bi4Var.s()));
                if (bi4Var.e()) {
                    return;
                } else {
                    iB = bi4Var.B();
                }
            } while (iB == this.b);
            this.d = iB;
            return;
        }
        zbd zbdVar = (zbd) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int iC2 = bi4Var.C();
            y(iC2);
            int iD2 = bi4Var.d() + iC2;
            do {
                zbdVar.f(bi4Var.s());
            } while (bi4Var.d() < iD2);
            return;
        }
        if (i3 != 5) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            zbdVar.f(bi4Var.s());
            if (bi4Var.e()) {
                return;
            } else {
                iB2 = bi4Var.B();
            }
        } while (iB2 == this.b);
        this.d = iB2;
    }

    public final void m(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        boolean z = list instanceof aug;
        int i = this.b;
        bi4 bi4Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(bi4Var.t()));
                    if (bi4Var.e()) {
                        return;
                    } else {
                        iB = bi4Var.B();
                    }
                } while (iB == this.b);
                this.d = iB;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iD = bi4Var.d() + bi4Var.C();
            do {
                list.add(Integer.valueOf(bi4Var.t()));
            } while (bi4Var.d() < iD);
            v(iD);
            return;
        }
        aug augVar = (aug) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                augVar.f(bi4Var.t());
                if (bi4Var.e()) {
                    return;
                } else {
                    iB2 = bi4Var.B();
                }
            } while (iB2 == this.b);
            this.d = iB2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iD2 = bi4Var.d() + bi4Var.C();
        do {
            augVar.f(bi4Var.t());
        } while (bi4Var.d() < iD2);
        v(iD2);
    }

    public final void n(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        boolean z = list instanceof rij;
        int i = this.b;
        bi4 bi4Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(bi4Var.u()));
                    if (bi4Var.e()) {
                        return;
                    } else {
                        iB = bi4Var.B();
                    }
                } while (iB == this.b);
                this.d = iB;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iD = bi4Var.d() + bi4Var.C();
            do {
                list.add(Long.valueOf(bi4Var.u()));
            } while (bi4Var.d() < iD);
            v(iD);
            return;
        }
        rij rijVar = (rij) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                rijVar.f(bi4Var.u());
                if (bi4Var.e()) {
                    return;
                } else {
                    iB2 = bi4Var.B();
                }
            } while (iB2 == this.b);
            this.d = iB2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iD2 = bi4Var.d() + bi4Var.C();
        do {
            rijVar.f(bi4Var.u());
        } while (bi4Var.d() < iD2);
        v(iD2);
    }

    public final void o(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        boolean z = list instanceof aug;
        int i = this.b;
        bi4 bi4Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iC = bi4Var.C();
                y(iC);
                int iD = bi4Var.d() + iC;
                do {
                    list.add(Integer.valueOf(bi4Var.v()));
                } while (bi4Var.d() < iD);
                return;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.c();
            }
            do {
                list.add(Integer.valueOf(bi4Var.v()));
                if (bi4Var.e()) {
                    return;
                } else {
                    iB = bi4Var.B();
                }
            } while (iB == this.b);
            this.d = iB;
            return;
        }
        aug augVar = (aug) list;
        int i3 = i & 7;
        if (i3 == 2) {
            int iC2 = bi4Var.C();
            y(iC2);
            int iD2 = bi4Var.d() + iC2;
            do {
                augVar.f(bi4Var.v());
            } while (bi4Var.d() < iD2);
            return;
        }
        if (i3 != 5) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            augVar.f(bi4Var.v());
            if (bi4Var.e()) {
                return;
            } else {
                iB2 = bi4Var.B();
            }
        } while (iB2 == this.b);
        this.d = iB2;
    }

    public final void p(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        boolean z = list instanceof rij;
        int i = this.b;
        bi4 bi4Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    list.add(Long.valueOf(bi4Var.w()));
                    if (bi4Var.e()) {
                        return;
                    } else {
                        iB = bi4Var.B();
                    }
                } while (iB == this.b);
                this.d = iB;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iC = bi4Var.C();
            z(iC);
            int iD = bi4Var.d() + iC;
            do {
                list.add(Long.valueOf(bi4Var.w()));
            } while (bi4Var.d() < iD);
            return;
        }
        rij rijVar = (rij) list;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                rijVar.f(bi4Var.w());
                if (bi4Var.e()) {
                    return;
                } else {
                    iB2 = bi4Var.B();
                }
            } while (iB2 == this.b);
            this.d = iB2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iC2 = bi4Var.C();
        z(iC2);
        int iD2 = bi4Var.d() + iC2;
        do {
            rijVar.f(bi4Var.w());
        } while (bi4Var.d() < iD2);
    }

    public final void q(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        boolean z = list instanceof aug;
        int i = this.b;
        bi4 bi4Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(bi4Var.x()));
                    if (bi4Var.e()) {
                        return;
                    } else {
                        iB = bi4Var.B();
                    }
                } while (iB == this.b);
                this.d = iB;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iD = bi4Var.d() + bi4Var.C();
            do {
                list.add(Integer.valueOf(bi4Var.x()));
            } while (bi4Var.d() < iD);
            v(iD);
            return;
        }
        aug augVar = (aug) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                augVar.f(bi4Var.x());
                if (bi4Var.e()) {
                    return;
                } else {
                    iB2 = bi4Var.B();
                }
            } while (iB2 == this.b);
            this.d = iB2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iD2 = bi4Var.d() + bi4Var.C();
        do {
            augVar.f(bi4Var.x());
        } while (bi4Var.d() < iD2);
        v(iD2);
    }

    public final void r(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        boolean z = list instanceof rij;
        int i = this.b;
        bi4 bi4Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(bi4Var.y()));
                    if (bi4Var.e()) {
                        return;
                    } else {
                        iB = bi4Var.B();
                    }
                } while (iB == this.b);
                this.d = iB;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iD = bi4Var.d() + bi4Var.C();
            do {
                list.add(Long.valueOf(bi4Var.y()));
            } while (bi4Var.d() < iD);
            v(iD);
            return;
        }
        rij rijVar = (rij) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                rijVar.f(bi4Var.y());
                if (bi4Var.e()) {
                    return;
                } else {
                    iB2 = bi4Var.B();
                }
            } while (iB2 == this.b);
            this.d = iB2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iD2 = bi4Var.d() + bi4Var.C();
        do {
            rijVar.f(bi4Var.y());
        } while (bi4Var.d() < iD2);
        v(iD2);
    }

    public final void s(List list, boolean z) throws InvalidProtocolBufferException.InvalidWireTypeException {
        String strZ;
        int iB;
        int iB2;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.c();
        }
        boolean z2 = list instanceof b2i;
        bi4 bi4Var = this.a;
        if (z2 && !z) {
            b2i b2iVar = (b2i) list;
            do {
                b2iVar.l0(e());
                if (bi4Var.e()) {
                    return;
                } else {
                    iB2 = bi4Var.B();
                }
            } while (iB2 == this.b);
            this.d = iB2;
            return;
        }
        do {
            if (z) {
                w(2);
                strZ = bi4Var.A();
            } else {
                w(2);
                strZ = bi4Var.z();
            }
            list.add(strZ);
            if (bi4Var.e()) {
                return;
            } else {
                iB = bi4Var.B();
            }
        } while (iB == this.b);
        this.d = iB;
    }

    public final void t(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        boolean z = list instanceof aug;
        int i = this.b;
        bi4 bi4Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Integer.valueOf(bi4Var.C()));
                    if (bi4Var.e()) {
                        return;
                    } else {
                        iB = bi4Var.B();
                    }
                } while (iB == this.b);
                this.d = iB;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iD = bi4Var.d() + bi4Var.C();
            do {
                list.add(Integer.valueOf(bi4Var.C()));
            } while (bi4Var.d() < iD);
            v(iD);
            return;
        }
        aug augVar = (aug) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                augVar.f(bi4Var.C());
                if (bi4Var.e()) {
                    return;
                } else {
                    iB2 = bi4Var.B();
                }
            } while (iB2 == this.b);
            this.d = iB2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iD2 = bi4Var.d() + bi4Var.C();
        do {
            augVar.f(bi4Var.C());
        } while (bi4Var.d() < iD2);
        v(iD2);
    }

    public final void u(List list) throws InvalidProtocolBufferException {
        int iB;
        int iB2;
        boolean z = list instanceof rij;
        int i = this.b;
        bi4 bi4Var = this.a;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    list.add(Long.valueOf(bi4Var.D()));
                    if (bi4Var.e()) {
                        return;
                    } else {
                        iB = bi4Var.B();
                    }
                } while (iB == this.b);
                this.d = iB;
                return;
            }
            if (i2 != 2) {
                throw InvalidProtocolBufferException.c();
            }
            int iD = bi4Var.d() + bi4Var.C();
            do {
                list.add(Long.valueOf(bi4Var.D()));
            } while (bi4Var.d() < iD);
            v(iD);
            return;
        }
        rij rijVar = (rij) list;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                rijVar.f(bi4Var.D());
                if (bi4Var.e()) {
                    return;
                } else {
                    iB2 = bi4Var.B();
                }
            } while (iB2 == this.b);
            this.d = iB2;
            return;
        }
        if (i3 != 2) {
            throw InvalidProtocolBufferException.c();
        }
        int iD2 = bi4Var.d() + bi4Var.C();
        do {
            rijVar.f(bi4Var.D());
        } while (bi4Var.d() < iD2);
        v(iD2);
    }

    public final void v(int i) throws InvalidProtocolBufferException {
        if (this.a.d() != i) {
            throw InvalidProtocolBufferException.g();
        }
    }

    public final void w(int i) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((this.b & 7) != i) {
            throw InvalidProtocolBufferException.c();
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
