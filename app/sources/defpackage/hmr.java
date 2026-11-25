package defpackage;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hmr extends yhe {
    public static final hmr i;
    public static final bdh j = new bdh((byte) 17);
    public final as3 b;
    public int c;
    public int d;
    public int e;
    public gmr f;
    public byte g;
    public int h;

    static {
        hmr hmrVar = new hmr();
        i = hmrVar;
        hmrVar.d = -1;
        hmrVar.e = 0;
        hmrVar.f = gmr.PACKAGE;
    }

    public hmr(hs4 hs4Var) {
        this.g = (byte) -1;
        this.h = -1;
        this.d = -1;
        boolean z = false;
        this.e = 0;
        this.f = gmr.PACKAGE;
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        while (!z) {
            try {
                try {
                    int iN = hs4Var.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.c |= 1;
                            this.d = hs4Var.k();
                        } else if (iN == 16) {
                            this.c |= 2;
                            this.e = hs4Var.k();
                        } else if (iN == 24) {
                            int iK = hs4Var.k();
                            gmr gmrVarValueOf = gmr.valueOf(iK);
                            if (gmrVarValueOf == null) {
                                ps4VarK.x(iN);
                                ps4VarK.x(iK);
                            } else {
                                this.c |= 4;
                                this.f = gmrVarValueOf;
                            }
                        } else if (!hs4Var.q(iN, ps4VarK)) {
                        }
                    }
                    z = true;
                } catch (InvalidProtocolBufferException e) {
                    e.b = this;
                    throw e;
                } catch (IOException e2) {
                    InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2.getMessage());
                    invalidProtocolBufferException.b = this;
                    throw invalidProtocolBufferException;
                }
            } catch (Throwable th) {
                try {
                    ps4VarK.l();
                } catch (IOException unused) {
                } finally {
                    this.b = zr3Var.c();
                }
                throw th;
            }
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
        byte b = this.g;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.c & 2) == 2) {
            this.g = (byte) 1;
            return true;
        }
        this.g = (byte) 0;
        return false;
    }

    @Override // defpackage.s4
    public final int c() {
        int i2 = this.h;
        if (i2 != -1) {
            return i2;
        }
        int iB = (this.c & 1) == 1 ? ps4.b(1, this.d) : 0;
        if ((this.c & 2) == 2) {
            iB += ps4.b(2, this.e);
        }
        if ((this.c & 4) == 4) {
            iB += ps4.a(3, this.f.getNumber());
        }
        int size = this.b.size() + iB;
        this.h = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return fmr.f();
    }

    @Override // defpackage.s4
    public final mhe e() {
        fmr fmrVarF = fmr.f();
        fmrVarF.h(this);
        return fmrVarF;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        if ((this.c & 1) == 1) {
            ps4Var.o(1, this.d);
        }
        if ((this.c & 2) == 2) {
            ps4Var.o(2, this.e);
        }
        if ((this.c & 4) == 4) {
            ps4Var.n(3, this.f.getNumber());
        }
        ps4Var.t(this.b);
    }

    public hmr() {
        this.g = (byte) -1;
        this.h = -1;
        this.b = as3.b;
    }

    public hmr(fmr fmrVar) {
        this.g = (byte) -1;
        this.h = -1;
        this.b = fmrVar.b;
    }
}
