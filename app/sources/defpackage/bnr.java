package defpackage;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class bnr extends yhe {
    public static final bnr l;
    public static final glr m = new glr((byte) 4);
    public final as3 b;
    public int c;
    public int d;
    public int e;
    public zmr f;
    public int g;
    public int h;
    public anr i;
    public byte j;
    public int k;

    static {
        bnr bnrVar = new bnr();
        l = bnrVar;
        bnrVar.d = 0;
        bnrVar.e = 0;
        bnrVar.f = zmr.ERROR;
        bnrVar.g = 0;
        bnrVar.h = 0;
        bnrVar.i = anr.LANGUAGE_VERSION;
    }

    public bnr(hs4 hs4Var) {
        this.j = (byte) -1;
        this.k = -1;
        boolean z = false;
        this.d = 0;
        this.e = 0;
        this.f = zmr.ERROR;
        this.g = 0;
        this.h = 0;
        this.i = anr.LANGUAGE_VERSION;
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
                            zmr zmrVarValueOf = zmr.valueOf(iK);
                            if (zmrVarValueOf == null) {
                                ps4VarK.x(iN);
                                ps4VarK.x(iK);
                            } else {
                                this.c |= 4;
                                this.f = zmrVarValueOf;
                            }
                        } else if (iN == 32) {
                            this.c |= 8;
                            this.g = hs4Var.k();
                        } else if (iN == 40) {
                            this.c |= 16;
                            this.h = hs4Var.k();
                        } else if (iN == 48) {
                            int iK2 = hs4Var.k();
                            anr anrVarValueOf = anr.valueOf(iK2);
                            if (anrVarValueOf == null) {
                                ps4VarK.x(iN);
                                ps4VarK.x(iK2);
                            } else {
                                this.c |= 32;
                                this.i = anrVarValueOf;
                            }
                        } else if (!hs4Var.q(iN, ps4VarK)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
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
        try {
            ps4VarK.l();
        } catch (IOException unused2) {
        } finally {
            this.b = zr3Var.c();
        }
    }

    @Override // defpackage.r1l
    public final boolean a() {
        byte b = this.j;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.j = (byte) 1;
        return true;
    }

    @Override // defpackage.s4
    public final int c() {
        int i = this.k;
        if (i != -1) {
            return i;
        }
        int iB = (this.c & 1) == 1 ? ps4.b(1, this.d) : 0;
        if ((this.c & 2) == 2) {
            iB += ps4.b(2, this.e);
        }
        if ((this.c & 4) == 4) {
            iB += ps4.a(3, this.f.getNumber());
        }
        if ((this.c & 8) == 8) {
            iB += ps4.b(4, this.g);
        }
        if ((this.c & 16) == 16) {
            iB += ps4.b(5, this.h);
        }
        if ((this.c & 32) == 32) {
            iB += ps4.a(6, this.i.getNumber());
        }
        int size = this.b.size() + iB;
        this.k = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        ymr ymrVar = new ymr();
        ymrVar.f = zmr.ERROR;
        ymrVar.i = anr.LANGUAGE_VERSION;
        return ymrVar;
    }

    @Override // defpackage.s4
    public final mhe e() {
        ymr ymrVar = new ymr();
        ymrVar.f = zmr.ERROR;
        ymrVar.i = anr.LANGUAGE_VERSION;
        ymrVar.g(this);
        return ymrVar;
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
        if ((this.c & 8) == 8) {
            ps4Var.o(4, this.g);
        }
        if ((this.c & 16) == 16) {
            ps4Var.o(5, this.h);
        }
        if ((this.c & 32) == 32) {
            ps4Var.n(6, this.i.getNumber());
        }
        ps4Var.t(this.b);
    }

    public bnr() {
        this.j = (byte) -1;
        this.k = -1;
        this.b = as3.b;
    }

    public bnr(ymr ymrVar) {
        this.j = (byte) -1;
        this.k = -1;
        this.b = ymrVar.b;
    }
}
