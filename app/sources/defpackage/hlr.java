package defpackage;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class hlr extends yhe {
    public static final hlr h;
    public static final glr i = new glr((byte) 0);
    public final as3 b;
    public int c;
    public int d;
    public pqi e;
    public byte f;
    public int g;

    static {
        hlr hlrVar = new hlr();
        h = hlrVar;
        hlrVar.d = 0;
        hlrVar.e = as3.b;
    }

    public hlr(hs4 hs4Var) {
        this.f = (byte) -1;
        this.g = -1;
        boolean z = false;
        this.d = 0;
        this.e = as3.b;
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        while (!z) {
            try {
                try {
                    try {
                        int iN = hs4Var.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                this.c |= 1;
                                this.d = hs4Var.k();
                            } else if (iN == 18) {
                                this.c |= 2;
                                this.e = hs4Var.f();
                            } else if (!hs4Var.q(iN, ps4VarK)) {
                            }
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        e.b = this;
                        throw e;
                    }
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
        byte b = this.f;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i2 = this.c;
        if ((i2 & 1) != 1) {
            this.f = (byte) 0;
            return false;
        }
        if ((i2 & 2) == 2) {
            this.f = (byte) 1;
            return true;
        }
        this.f = (byte) 0;
        return false;
    }

    @Override // defpackage.s4
    public final int c() {
        int i2 = this.g;
        if (i2 != -1) {
            return i2;
        }
        int iB = (this.c & 1) == 1 ? ps4.b(1, this.d) : 0;
        if ((this.c & 2) == 2) {
            pqi pqiVar = this.e;
            iB += pqiVar.size() + ps4.f(pqiVar.size()) + ps4.h(2);
        }
        int size = this.b.size() + iB;
        this.g = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        wkr wkrVar = new wkr((byte) 1);
        wkrVar.f = as3.b;
        return wkrVar;
    }

    @Override // defpackage.s4
    public final mhe e() {
        wkr wkrVar = new wkr((byte) 1);
        wkrVar.f = as3.b;
        wkrVar.l(this);
        return wkrVar;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        if ((this.c & 1) == 1) {
            ps4Var.o(1, this.d);
        }
        if ((this.c & 2) == 2) {
            pqi pqiVar = this.e;
            ps4Var.z(2, 2);
            ps4Var.x(pqiVar.size());
            ps4Var.t(pqiVar);
        }
        ps4Var.t(this.b);
    }

    public hlr() {
        this.f = (byte) -1;
        this.g = -1;
        this.b = as3.b;
    }

    public hlr(wkr wkrVar) {
        this.f = (byte) -1;
        this.g = -1;
        this.b = wkrVar.b;
    }
}
