package defpackage;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kmr extends yhe {
    public static final kmr f;
    public static final bdh g = new bdh((byte) 18);
    public final as3 b;
    public c2i c;
    public byte d;
    public int e;

    static {
        kmr kmrVar = new kmr();
        f = kmrVar;
        kmrVar.c = y1i.c;
    }

    public kmr(hs4 hs4Var) {
        this.d = (byte) -1;
        this.e = -1;
        this.c = y1i.c;
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    int iN = hs4Var.n();
                    if (iN != 0) {
                        if (iN == 10) {
                            pqi pqiVarF = hs4Var.f();
                            if (!z2) {
                                this.c = new y1i();
                                z2 = true;
                            }
                            this.c.b0(pqiVarF);
                        } else if (!hs4Var.q(iN, ps4VarK)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (z2) {
                        this.c = this.c.j();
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
        if (z2) {
            this.c = this.c.j();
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
        byte b = this.d;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.d = (byte) 1;
        return true;
    }

    @Override // defpackage.s4
    public final int c() {
        int i = this.e;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        int size = 0;
        while (true) {
            int size2 = this.c.size();
            c2i c2iVar = this.c;
            if (i2 >= size2) {
                int size3 = this.b.size() + c2iVar.size() + size;
                this.e = size3;
                return size3;
            }
            as3 as3VarY = c2iVar.Y(i2);
            size += as3VarY.size() + ps4.f(as3VarY.size());
            i2++;
        }
    }

    @Override // defpackage.s4
    public final mhe d() {
        return klr.f();
    }

    @Override // defpackage.s4
    public final mhe e() {
        klr klrVarF = klr.f();
        klrVarF.p(this);
        return klrVarF;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        for (int i = 0; i < this.c.size(); i++) {
            as3 as3VarY = this.c.Y(i);
            ps4Var.z(1, 2);
            ps4Var.x(as3VarY.size());
            ps4Var.t(as3VarY);
        }
        ps4Var.t(this.b);
    }

    public kmr() {
        this.d = (byte) -1;
        this.e = -1;
        this.b = as3.b;
    }

    public kmr(klr klrVar) {
        this.d = (byte) -1;
        this.e = -1;
        this.b = klrVar.b;
    }
}
