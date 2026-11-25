package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class imr extends yhe {
    public static final imr f;
    public static final bdh g = new bdh((byte) 16);
    public final as3 b;
    public List c;
    public byte d;
    public int e;

    static {
        imr imrVar = new imr();
        f = imrVar;
        imrVar.c = Collections.EMPTY_LIST;
    }

    public imr(hs4 hs4Var, z5c z5cVar) {
        this.d = (byte) -1;
        this.e = -1;
        this.c = Collections.EMPTY_LIST;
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
                            if (!z2) {
                                this.c = new ArrayList();
                                z2 = true;
                            }
                            this.c.add(hs4Var.g(hmr.j, z5cVar));
                        } else if (!hs4Var.q(iN, ps4VarK)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (z2) {
                        this.c = Collections.unmodifiableList(this.c);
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
            this.c = Collections.unmodifiableList(this.c);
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
        for (int i = 0; i < this.c.size(); i++) {
            if (!((hmr) this.c.get(i)).a()) {
                this.d = (byte) 0;
                return false;
            }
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
        int iD = 0;
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            iD += ps4.d(1, (s4) this.c.get(i2));
        }
        int size = this.b.size() + iD;
        this.e = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return klr.g();
    }

    @Override // defpackage.s4
    public final mhe e() {
        klr klrVarG = klr.g();
        klrVarG.o(this);
        return klrVarG;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        for (int i = 0; i < this.c.size(); i++) {
            ps4Var.q(1, (s4) this.c.get(i));
        }
        ps4Var.t(this.b);
    }

    public imr() {
        this.d = (byte) -1;
        this.e = -1;
        this.b = as3.b;
    }

    public imr(klr klrVar) {
        this.d = (byte) -1;
        this.e = -1;
        this.b = klrVar.b;
    }
}
