package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vmr extends yhe {
    public static final vmr h;
    public static final bdh i = new bdh((byte) 22);
    public final as3 b;
    public int c;
    public List d;
    public int e;
    public byte f;
    public int g;

    static {
        vmr vmrVar = new vmr();
        h = vmrVar;
        vmrVar.d = Collections.EMPTY_LIST;
        vmrVar.e = -1;
    }

    public vmr(hs4 hs4Var, z5c z5cVar) {
        this.f = (byte) -1;
        this.g = -1;
        this.d = Collections.EMPTY_LIST;
        this.e = -1;
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    try {
                        int iN = hs4Var.n();
                        if (iN != 0) {
                            if (iN == 10) {
                                if (!z2) {
                                    this.d = new ArrayList();
                                    z2 = true;
                                }
                                this.d.add(hs4Var.g(pmr.w, z5cVar));
                            } else if (iN == 16) {
                                this.c |= 1;
                                this.e = hs4Var.k();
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
                if (z2) {
                    this.d = Collections.unmodifiableList(this.d);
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
        if (z2) {
            this.d = Collections.unmodifiableList(this.d);
        }
        try {
            ps4VarK.l();
        } catch (IOException unused2) {
        } finally {
            this.b = zr3Var.c();
        }
    }

    public static wkr i(vmr vmrVar) {
        wkr wkrVarF = wkr.f();
        wkrVarF.m(vmrVar);
        return wkrVarF;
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
        for (int i2 = 0; i2 < this.d.size(); i2++) {
            if (!((pmr) this.d.get(i2)).a()) {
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
        int iB = 0;
        for (int i3 = 0; i3 < this.d.size(); i3++) {
            iB += ps4.d(1, (s4) this.d.get(i3));
        }
        if ((this.c & 1) == 1) {
            iB += ps4.b(2, this.e);
        }
        int size = this.b.size() + iB;
        this.g = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return wkr.f();
    }

    @Override // defpackage.s4
    public final mhe e() {
        return i(this);
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        for (int i2 = 0; i2 < this.d.size(); i2++) {
            ps4Var.q(1, (s4) this.d.get(i2));
        }
        if ((this.c & 1) == 1) {
            ps4Var.o(2, this.e);
        }
        ps4Var.t(this.b);
    }

    public vmr() {
        this.f = (byte) -1;
        this.g = -1;
        this.b = as3.b;
    }

    public vmr(wkr wkrVar) {
        this.f = (byte) -1;
        this.g = -1;
        this.b = wkrVar.b;
    }
}
