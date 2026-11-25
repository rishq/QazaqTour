package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class vlr extends yhe {
    public static final vlr m;
    public static final glr n = new glr((byte) 2);
    public final as3 b;
    public int c;
    public int d;
    public int e;
    public ulr f;
    public pmr g;
    public int h;
    public List i;
    public List j;
    public byte k;
    public int l;

    static {
        vlr vlrVar = new vlr();
        m = vlrVar;
        vlrVar.d = 0;
        vlrVar.e = 0;
        vlrVar.f = ulr.TRUE;
        vlrVar.g = pmr.v;
        vlrVar.h = 0;
        List list = Collections.EMPTY_LIST;
        vlrVar.i = list;
        vlrVar.j = list;
    }

    public vlr(hs4 hs4Var, z5c z5cVar) {
        omr omrVarR;
        this.k = (byte) -1;
        this.l = -1;
        boolean z = false;
        this.d = 0;
        this.e = 0;
        this.f = ulr.TRUE;
        this.g = pmr.v;
        this.h = 0;
        List list = Collections.EMPTY_LIST;
        this.i = list;
        this.j = list;
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        int i = 0;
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
                            ulr ulrVarValueOf = ulr.valueOf(iK);
                            if (ulrVarValueOf == null) {
                                ps4VarK.x(iN);
                                ps4VarK.x(iK);
                            } else {
                                this.c |= 4;
                                this.f = ulrVarValueOf;
                            }
                        } else if (iN == 34) {
                            if ((this.c & 8) == 8) {
                                pmr pmrVar = this.g;
                                pmrVar.getClass();
                                omrVarR = pmr.r(pmrVar);
                            } else {
                                omrVarR = null;
                            }
                            pmr pmrVar2 = (pmr) hs4Var.g(pmr.w, z5cVar);
                            this.g = pmrVar2;
                            if (omrVarR != null) {
                                omrVarR.k(pmrVar2);
                                this.g = omrVarR.j();
                            }
                            this.c |= 8;
                        } else if (iN != 40) {
                            glr glrVar = n;
                            if (iN == 50) {
                                if ((i & 32) != 32) {
                                    this.i = new ArrayList();
                                    i |= 32;
                                }
                                this.i.add(hs4Var.g(glrVar, z5cVar));
                            } else if (iN == 58) {
                                if ((i & 64) != 64) {
                                    this.j = new ArrayList();
                                    i |= 64;
                                }
                                this.j.add(hs4Var.g(glrVar, z5cVar));
                            } else if (!hs4Var.q(iN, ps4VarK)) {
                            }
                        } else {
                            this.c |= 16;
                            this.h = hs4Var.k();
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if ((i & 32) == 32) {
                        this.i = Collections.unmodifiableList(this.i);
                    }
                    if ((i & 64) == 64) {
                        this.j = Collections.unmodifiableList(this.j);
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
        if ((i & 32) == 32) {
            this.i = Collections.unmodifiableList(this.i);
        }
        if ((i & 64) == 64) {
            this.j = Collections.unmodifiableList(this.j);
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
        byte b = this.k;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.c & 8) == 8 && !this.g.a()) {
            this.k = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.i.size(); i++) {
            if (!((vlr) this.i.get(i)).a()) {
                this.k = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            if (!((vlr) this.j.get(i2)).a()) {
                this.k = (byte) 0;
                return false;
            }
        }
        this.k = (byte) 1;
        return true;
    }

    @Override // defpackage.s4
    public final int c() {
        int i = this.l;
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
            iB += ps4.d(4, this.g);
        }
        if ((this.c & 16) == 16) {
            iB += ps4.b(5, this.h);
        }
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            iB += ps4.d(6, (s4) this.i.get(i2));
        }
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            iB += ps4.d(7, (s4) this.j.get(i3));
        }
        int size = this.b.size() + iB;
        this.l = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return tlr.g();
    }

    @Override // defpackage.s4
    public final mhe e() {
        tlr tlrVarG = tlr.g();
        tlrVarG.h(this);
        return tlrVarG;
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
            ps4Var.q(4, this.g);
        }
        if ((this.c & 16) == 16) {
            ps4Var.o(5, this.h);
        }
        for (int i = 0; i < this.i.size(); i++) {
            ps4Var.q(6, (s4) this.i.get(i));
        }
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            ps4Var.q(7, (s4) this.j.get(i2));
        }
        ps4Var.t(this.b);
    }

    public vlr() {
        this.k = (byte) -1;
        this.l = -1;
        this.b = as3.b;
    }

    public vlr(tlr tlrVar) {
        this.k = (byte) -1;
        this.l = -1;
        this.b = tlrVar.b;
    }
}
