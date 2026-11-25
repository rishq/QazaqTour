package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zkr extends yhe {
    public static final zkr q;
    public static final bdh r = new bdh((byte) 7);
    public final as3 b;
    public int c;
    public ykr d;
    public long e;
    public float f;
    public double g;
    public int h;
    public int i;
    public int j;
    public clr k;
    public List l;
    public int m;
    public int n;
    public byte o;
    public int p;

    static {
        zkr zkrVar = new zkr();
        q = zkrVar;
        zkrVar.i();
    }

    public zkr(hs4 hs4Var, z5c z5cVar) {
        blr blrVar;
        this.o = (byte) -1;
        this.p = -1;
        i();
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        boolean z = false;
        char c = 0;
        while (!z) {
            try {
                try {
                    int iN = hs4Var.n();
                    switch (iN) {
                        case 0:
                            break;
                        case 8:
                            int iK = hs4Var.k();
                            ykr ykrVarValueOf = ykr.valueOf(iK);
                            if (ykrVarValueOf == null) {
                                ps4VarK.x(iN);
                                ps4VarK.x(iK);
                            } else {
                                this.c |= 1;
                                this.d = ykrVarValueOf;
                                continue;
                            }
                            break;
                        case 16:
                            this.c |= 2;
                            long jL = hs4Var.l();
                            this.e = (-(jL & 1)) ^ (jL >>> 1);
                            continue;
                        case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                            this.c |= 4;
                            this.f = Float.intBitsToFloat(hs4Var.i());
                            continue;
                        case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                            this.c |= 8;
                            this.g = Double.longBitsToDouble(hs4Var.j());
                            continue;
                        case 40:
                            this.c |= 16;
                            this.h = hs4Var.k();
                            continue;
                        case 48:
                            this.c |= 32;
                            this.i = hs4Var.k();
                            continue;
                        case SyslogConstants.LOG_NEWS /* 56 */:
                            this.c |= 64;
                            this.j = hs4Var.k();
                            continue;
                        case 66:
                            if ((this.c & 128) == 128) {
                                clr clrVar = this.k;
                                clrVar.getClass();
                                blrVar = new blr();
                                blrVar.e = Collections.EMPTY_LIST;
                                blrVar.g(clrVar);
                            } else {
                                blrVar = null;
                            }
                            clr clrVar2 = (clr) hs4Var.g(clr.i, z5cVar);
                            this.k = clrVar2;
                            if (blrVar != null) {
                                blrVar.g(clrVar2);
                                this.k = blrVar.f();
                            }
                            this.c |= 128;
                            continue;
                        case 74:
                            if ((c & 256) != 256) {
                                this.l = new ArrayList();
                                c = 256;
                            }
                            this.l.add(hs4Var.g(r, z5cVar));
                            continue;
                        case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                            this.c |= 512;
                            this.n = hs4Var.k();
                            continue;
                        case SyslogConstants.LOG_FTP /* 88 */:
                            this.c |= 256;
                            this.m = hs4Var.k();
                            continue;
                        default:
                            if (!hs4Var.q(iN, ps4VarK)) {
                                break;
                            }
                            break;
                    }
                    z = true;
                } catch (Throwable th) {
                    if ((c & 256) == 256) {
                        this.l = Collections.unmodifiableList(this.l);
                    }
                    try {
                        ps4VarK.l();
                    } catch (IOException unused) {
                    } finally {
                        this.b = zr3Var.c();
                    }
                    throw th;
                }
            } catch (InvalidProtocolBufferException e) {
                e.b = this;
                throw e;
            } catch (IOException e2) {
                InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2.getMessage());
                invalidProtocolBufferException.b = this;
                throw invalidProtocolBufferException;
            }
        }
        if ((c & 256) == 256) {
            this.l = Collections.unmodifiableList(this.l);
        }
        try {
            ps4VarK.l();
        } catch (IOException unused2) {
        } finally {
            this.b = zr3Var.c();
        }
    }

    @Override // defpackage.r1l
    public final boolean a() {
        byte b = this.o;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.c & 128) == 128 && !this.k.a()) {
            this.o = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.l.size(); i++) {
            if (!((zkr) this.l.get(i)).a()) {
                this.o = (byte) 0;
                return false;
            }
        }
        this.o = (byte) 1;
        return true;
    }

    @Override // defpackage.s4
    public final int c() {
        int i = this.p;
        if (i != -1) {
            return i;
        }
        int iA = (this.c & 1) == 1 ? ps4.a(1, this.d.getNumber()) : 0;
        if ((this.c & 2) == 2) {
            long j = this.e;
            iA += ps4.g((j >> 63) ^ (j << 1)) + ps4.h(2);
        }
        if ((this.c & 4) == 4) {
            iA += ps4.h(3) + 4;
        }
        if ((this.c & 8) == 8) {
            iA += ps4.h(4) + 8;
        }
        if ((this.c & 16) == 16) {
            iA += ps4.b(5, this.h);
        }
        if ((this.c & 32) == 32) {
            iA += ps4.b(6, this.i);
        }
        if ((this.c & 64) == 64) {
            iA += ps4.b(7, this.j);
        }
        if ((this.c & 128) == 128) {
            iA += ps4.d(8, this.k);
        }
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            iA += ps4.d(9, (s4) this.l.get(i2));
        }
        if ((this.c & 512) == 512) {
            iA += ps4.b(10, this.n);
        }
        if ((this.c & 256) == 256) {
            iA += ps4.b(11, this.m);
        }
        int size = this.b.size() + iA;
        this.p = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return xkr.f();
    }

    @Override // defpackage.s4
    public final mhe e() {
        xkr xkrVarF = xkr.f();
        xkrVarF.h(this);
        return xkrVarF;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        if ((this.c & 1) == 1) {
            ps4Var.n(1, this.d.getNumber());
        }
        if ((this.c & 2) == 2) {
            long j = this.e;
            ps4Var.z(2, 0);
            ps4Var.y((j >> 63) ^ (j << 1));
        }
        if ((this.c & 4) == 4) {
            float f = this.f;
            ps4Var.z(3, 5);
            ps4Var.v(Float.floatToRawIntBits(f));
        }
        if ((this.c & 8) == 8) {
            double d = this.g;
            ps4Var.z(4, 1);
            ps4Var.w(Double.doubleToRawLongBits(d));
        }
        if ((this.c & 16) == 16) {
            ps4Var.o(5, this.h);
        }
        if ((this.c & 32) == 32) {
            ps4Var.o(6, this.i);
        }
        if ((this.c & 64) == 64) {
            ps4Var.o(7, this.j);
        }
        if ((this.c & 128) == 128) {
            ps4Var.q(8, this.k);
        }
        for (int i = 0; i < this.l.size(); i++) {
            ps4Var.q(9, (s4) this.l.get(i));
        }
        if ((this.c & 512) == 512) {
            ps4Var.o(10, this.n);
        }
        if ((this.c & 256) == 256) {
            ps4Var.o(11, this.m);
        }
        ps4Var.t(this.b);
    }

    public final void i() {
        this.d = ykr.BYTE;
        this.e = 0L;
        this.f = 0.0f;
        this.g = 0.0d;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = clr.h;
        this.l = Collections.EMPTY_LIST;
        this.m = 0;
        this.n = 0;
    }

    public zkr() {
        this.o = (byte) -1;
        this.p = -1;
        this.b = as3.b;
    }

    public zkr(xkr xkrVar) {
        this.o = (byte) -1;
        this.p = -1;
        this.b = xkrVar.b;
    }
}
