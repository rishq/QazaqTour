package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class slr extends she {
    public static final slr i;
    public static final bdh j = new bdh((byte) 11);
    public final as3 c;
    public int d;
    public int e;
    public List f;
    public byte g;
    public int h;

    static {
        slr slrVar = new slr();
        i = slrVar;
        slrVar.e = 0;
        slrVar.f = Collections.EMPTY_LIST;
    }

    public slr(hs4 hs4Var, z5c z5cVar) {
        this.g = (byte) -1;
        this.h = -1;
        boolean z = false;
        this.e = 0;
        this.f = Collections.EMPTY_LIST;
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        char c = 0;
        while (!z) {
            try {
                try {
                    int iN = hs4Var.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.d |= 1;
                            this.e = hs4Var.k();
                        } else if (iN == 18) {
                            if ((c & 2) != 2) {
                                this.f = new ArrayList();
                                c = 2;
                            }
                            this.f.add(hs4Var.g(clr.i, z5cVar));
                        } else if (!n(hs4Var, ps4VarK, z5cVar, iN)) {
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
                    this.f = Collections.unmodifiableList(this.f);
                }
                try {
                    ps4VarK.l();
                } catch (IOException unused) {
                } finally {
                    this.c = zr3Var.c();
                }
                m();
                throw th;
            }
        }
        if ((c & 2) == 2) {
            this.f = Collections.unmodifiableList(this.f);
        }
        try {
            ps4VarK.l();
        } catch (IOException unused2) {
        } finally {
            this.c = zr3Var.c();
        }
        m();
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
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            if (!((clr) this.f.get(i2)).a()) {
                this.g = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.g = (byte) 1;
            return true;
        }
        this.g = (byte) 0;
        return false;
    }

    @Override // defpackage.r1l
    public final s4 b() {
        return i;
    }

    @Override // defpackage.s4
    public final int c() {
        int i2 = this.h;
        if (i2 != -1) {
            return i2;
        }
        int iB = (this.d & 1) == 1 ? ps4.b(1, this.e) : 0;
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            iB += ps4.d(2, (s4) this.f.get(i3));
        }
        int size = this.c.size() + j() + iB;
        this.h = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return rlr.h();
    }

    @Override // defpackage.s4
    public final mhe e() {
        rlr rlrVarH = rlr.h();
        rlrVarH.j(this);
        return rlrVarH;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        k930 k930Var = new k930(this);
        if ((this.d & 1) == 1) {
            ps4Var.o(1, this.e);
        }
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            ps4Var.q(2, (s4) this.f.get(i2));
        }
        k930Var.A(200, ps4Var);
        ps4Var.t(this.c);
    }

    public slr() {
        this.g = (byte) -1;
        this.h = -1;
        this.c = as3.b;
    }

    public slr(rlr rlrVar) {
        super(rlrVar);
        this.g = (byte) -1;
        this.h = -1;
        this.c = rlrVar.b;
    }
}
