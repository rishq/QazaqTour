package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class clr extends yhe {
    public static final clr h;
    public static final bdh i = new bdh((byte) 5);
    public final as3 b;
    public int c;
    public int d;
    public List e;
    public byte f;
    public int g;

    static {
        clr clrVar = new clr();
        h = clrVar;
        clrVar.d = 0;
        clrVar.e = Collections.EMPTY_LIST;
    }

    public clr(hs4 hs4Var, z5c z5cVar) {
        this.f = (byte) -1;
        this.g = -1;
        boolean z = false;
        this.d = 0;
        this.e = Collections.EMPTY_LIST;
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        char c = 0;
        while (!z) {
            try {
                try {
                    int iN = hs4Var.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.c |= 1;
                            this.d = hs4Var.k();
                        } else if (iN == 18) {
                            if ((c & 2) != 2) {
                                this.e = new ArrayList();
                                c = 2;
                            }
                            this.e.add(hs4Var.g(alr.i, z5cVar));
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
                if ((c & 2) == 2) {
                    this.e = Collections.unmodifiableList(this.e);
                }
                try {
                    ps4VarK.l();
                } catch (IOException unused) {
                } finally {
                    this.b = zr3Var.c();
                }
                throw th;
            }
        }
        if ((c & 2) == 2) {
            this.e = Collections.unmodifiableList(this.e);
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
        if ((this.c & 1) != 1) {
            this.f = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            if (!((alr) this.e.get(i2)).a()) {
                this.f = (byte) 0;
                return false;
            }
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
        for (int i3 = 0; i3 < this.e.size(); i3++) {
            iB += ps4.d(2, (s4) this.e.get(i3));
        }
        int size = this.b.size() + iB;
        this.g = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        blr blrVar = new blr();
        blrVar.e = Collections.EMPTY_LIST;
        return blrVar;
    }

    @Override // defpackage.s4
    public final mhe e() {
        blr blrVar = new blr();
        blrVar.e = Collections.EMPTY_LIST;
        blrVar.g(this);
        return blrVar;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        if ((this.c & 1) == 1) {
            ps4Var.o(1, this.d);
        }
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ps4Var.q(2, (s4) this.e.get(i2));
        }
        ps4Var.t(this.b);
    }

    public clr() {
        this.f = (byte) -1;
        this.g = -1;
        this.b = as3.b;
    }

    public clr(blr blrVar) {
        this.f = (byte) -1;
        this.g = -1;
        this.b = blrVar.b;
    }
}
