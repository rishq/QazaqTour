package defpackage;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fdh extends yhe {
    public static final fdh h;
    public static final bdh i = new bdh((byte) 1);
    public final as3 b;
    public int c;
    public int d;
    public int e;
    public byte f;
    public int g;

    static {
        fdh fdhVar = new fdh();
        h = fdhVar;
        fdhVar.d = 0;
        fdhVar.e = 0;
    }

    public fdh(hs4 hs4Var) {
        this.f = (byte) -1;
        this.g = -1;
        boolean z = false;
        this.d = 0;
        this.e = 0;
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

    public static edh i(fdh fdhVar) {
        edh edhVar = new edh();
        edhVar.g(fdhVar);
        return edhVar;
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
        this.f = (byte) 1;
        return true;
    }

    @Override // defpackage.s4
    public final int c() {
        int i2 = this.g;
        if (i2 != -1) {
            return i2;
        }
        int iB = (this.c & 1) == 1 ? ps4.b(1, this.d) : 0;
        if ((this.c & 2) == 2) {
            iB += ps4.b(2, this.e);
        }
        int size = this.b.size() + iB;
        this.g = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return new edh();
    }

    @Override // defpackage.s4
    public final mhe e() {
        return i(this);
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
        ps4Var.t(this.b);
    }

    public fdh() {
        this.f = (byte) -1;
        this.g = -1;
        this.b = as3.b;
    }

    public fdh(edh edhVar) {
        this.f = (byte) -1;
        this.g = -1;
        this.b = edhVar.b;
    }
}
