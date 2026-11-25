package defpackage;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nmr extends yhe {
    public static final nmr i;
    public static final bdh j = new bdh((byte) 20);
    public final as3 b;
    public int c;
    public mmr d;
    public pmr e;
    public int f;
    public byte g;
    public int h;

    static {
        nmr nmrVar = new nmr();
        i = nmrVar;
        nmrVar.d = mmr.INV;
        nmrVar.e = pmr.v;
        nmrVar.f = 0;
    }

    public nmr(hs4 hs4Var, z5c z5cVar) {
        omr omrVarR;
        this.g = (byte) -1;
        this.h = -1;
        this.d = mmr.INV;
        this.e = pmr.v;
        boolean z = false;
        this.f = 0;
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        while (!z) {
            try {
                try {
                    try {
                        int iN = hs4Var.n();
                        if (iN != 0) {
                            if (iN == 8) {
                                int iK = hs4Var.k();
                                mmr mmrVarValueOf = mmr.valueOf(iK);
                                if (mmrVarValueOf == null) {
                                    ps4VarK.x(iN);
                                    ps4VarK.x(iK);
                                } else {
                                    this.c |= 1;
                                    this.d = mmrVarValueOf;
                                }
                            } else if (iN == 18) {
                                if ((this.c & 2) == 2) {
                                    pmr pmrVar = this.e;
                                    pmrVar.getClass();
                                    omrVarR = pmr.r(pmrVar);
                                } else {
                                    omrVarR = null;
                                }
                                pmr pmrVar2 = (pmr) hs4Var.g(pmr.w, z5cVar);
                                this.e = pmrVar2;
                                if (omrVarR != null) {
                                    omrVarR.k(pmrVar2);
                                    this.e = omrVarR.j();
                                }
                                this.c |= 2;
                            } else if (iN == 24) {
                                this.c |= 4;
                                this.f = hs4Var.k();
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
        byte b = this.g;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.c & 2) != 2 || this.e.a()) {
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
        int iA = (this.c & 1) == 1 ? ps4.a(1, this.d.getNumber()) : 0;
        if ((this.c & 2) == 2) {
            iA += ps4.d(2, this.e);
        }
        if ((this.c & 4) == 4) {
            iA += ps4.b(3, this.f);
        }
        int size = this.b.size() + iA;
        this.h = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return lmr.f();
    }

    @Override // defpackage.s4
    public final mhe e() {
        lmr lmrVarF = lmr.f();
        lmrVarF.h(this);
        return lmrVarF;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        if ((this.c & 1) == 1) {
            ps4Var.n(1, this.d.getNumber());
        }
        if ((this.c & 2) == 2) {
            ps4Var.q(2, this.e);
        }
        if ((this.c & 4) == 4) {
            ps4Var.o(3, this.f);
        }
        ps4Var.t(this.b);
    }

    public nmr() {
        this.g = (byte) -1;
        this.h = -1;
        this.b = as3.b;
    }

    public nmr(lmr lmrVar) {
        this.g = (byte) -1;
        this.h = -1;
        this.b = lmrVar.b;
    }
}
