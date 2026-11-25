package defpackage;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class alr extends yhe {
    public static final alr h;
    public static final bdh i = new bdh((byte) 6);
    public final as3 b;
    public int c;
    public int d;
    public zkr e;
    public byte f;
    public int g;

    static {
        alr alrVar = new alr();
        h = alrVar;
        alrVar.d = 0;
        alrVar.e = zkr.q;
    }

    public alr(hs4 hs4Var, z5c z5cVar) {
        xkr xkrVarF;
        this.f = (byte) -1;
        this.g = -1;
        boolean z = false;
        this.d = 0;
        this.e = zkr.q;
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
                                if ((this.c & 2) == 2) {
                                    zkr zkrVar = this.e;
                                    zkrVar.getClass();
                                    xkrVarF = xkr.f();
                                    xkrVarF.h(zkrVar);
                                } else {
                                    xkrVarF = null;
                                }
                                zkr zkrVar2 = (zkr) hs4Var.g(zkr.r, z5cVar);
                                this.e = zkrVar2;
                                if (xkrVarF != null) {
                                    xkrVarF.h(zkrVar2);
                                    this.e = xkrVarF.g();
                                }
                                this.c |= 2;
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
        if ((i2 & 2) != 2) {
            this.f = (byte) 0;
            return false;
        }
        if (this.e.a()) {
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
            iB += ps4.d(2, this.e);
        }
        int size = this.b.size() + iB;
        this.g = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return wkr.g();
    }

    @Override // defpackage.s4
    public final mhe e() {
        wkr wkrVarG = wkr.g();
        wkrVarG.k(this);
        return wkrVarG;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        if ((this.c & 1) == 1) {
            ps4Var.o(1, this.d);
        }
        if ((this.c & 2) == 2) {
            ps4Var.q(2, this.e);
        }
        ps4Var.t(this.b);
    }

    public alr() {
        this.f = (byte) -1;
        this.g = -1;
        this.b = as3.b;
    }

    public alr(wkr wkrVar) {
        this.f = (byte) -1;
        this.g = -1;
        this.b = wkrVar.b;
    }
}
