package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class umr extends she {
    public static final umr o;
    public static final bdh p = new bdh((byte) 21);
    public final as3 c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public tmr h;
    public List i;
    public List j;
    public int k;
    public List l;
    public byte m;
    public int n;

    static {
        umr umrVar = new umr();
        o = umrVar;
        umrVar.e = 0;
        umrVar.f = 0;
        umrVar.g = false;
        umrVar.h = tmr.INV;
        List list = Collections.EMPTY_LIST;
        umrVar.i = list;
        umrVar.j = list;
        umrVar.l = list;
    }

    public umr(hs4 hs4Var, z5c z5cVar) {
        this.k = -1;
        this.m = (byte) -1;
        this.n = -1;
        this.e = 0;
        this.f = 0;
        this.g = false;
        this.h = tmr.INV;
        List list = Collections.EMPTY_LIST;
        this.i = list;
        this.j = list;
        this.l = list;
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    int iN = hs4Var.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.d |= 1;
                            this.e = hs4Var.k();
                        } else if (iN == 16) {
                            this.d |= 2;
                            this.f = hs4Var.k();
                        } else if (iN == 24) {
                            this.d |= 4;
                            this.g = hs4Var.l() != 0;
                        } else if (iN == 32) {
                            int iK = hs4Var.k();
                            tmr tmrVarValueOf = tmr.valueOf(iK);
                            if (tmrVarValueOf == null) {
                                ps4VarK.x(iN);
                                ps4VarK.x(iK);
                            } else {
                                this.d |= 8;
                                this.h = tmrVarValueOf;
                            }
                        } else if (iN == 42) {
                            if ((i & 16) != 16) {
                                this.i = new ArrayList();
                                i |= 16;
                            }
                            this.i.add(hs4Var.g(pmr.w, z5cVar));
                        } else if (iN == 48) {
                            if ((i & 32) != 32) {
                                this.j = new ArrayList();
                                i |= 32;
                            }
                            this.j.add(Integer.valueOf(hs4Var.k()));
                        } else if (iN == 50) {
                            int iE = hs4Var.e(hs4Var.k());
                            if ((i & 32) != 32 && hs4Var.c() > 0) {
                                this.j = new ArrayList();
                                i |= 32;
                            }
                            while (hs4Var.c() > 0) {
                                this.j.add(Integer.valueOf(hs4Var.k()));
                            }
                            hs4Var.d(iE);
                        } else if (iN == 802) {
                            if ((i & 64) != 64) {
                                this.l = new ArrayList();
                                i |= 64;
                            }
                            this.l.add(hs4Var.g(clr.i, z5cVar));
                        } else if (!n(hs4Var, ps4VarK, z5cVar, iN)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if ((i & 16) == 16) {
                        this.i = Collections.unmodifiableList(this.i);
                    }
                    if ((i & 32) == 32) {
                        this.j = Collections.unmodifiableList(this.j);
                    }
                    if ((i & 64) == 64) {
                        this.l = Collections.unmodifiableList(this.l);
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
            } catch (InvalidProtocolBufferException e) {
                e.b = this;
                throw e;
            } catch (IOException e2) {
                InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e2.getMessage());
                invalidProtocolBufferException.b = this;
                throw invalidProtocolBufferException;
            }
        }
        if ((i & 16) == 16) {
            this.i = Collections.unmodifiableList(this.i);
        }
        if ((i & 32) == 32) {
            this.j = Collections.unmodifiableList(this.j);
        }
        if ((i & 64) == 64) {
            this.l = Collections.unmodifiableList(this.l);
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
        byte b = this.m;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.d;
        if ((i & 1) != 1) {
            this.m = (byte) 0;
            return false;
        }
        if ((i & 2) != 2) {
            this.m = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            if (!((pmr) this.i.get(i2)).a()) {
                this.m = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.l.size(); i3++) {
            if (!((clr) this.l.get(i3)).a()) {
                this.m = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.m = (byte) 1;
            return true;
        }
        this.m = (byte) 0;
        return false;
    }

    @Override // defpackage.r1l
    public final s4 b() {
        return o;
    }

    @Override // defpackage.s4
    public final int c() {
        List list;
        int i = this.n;
        if (i != -1) {
            return i;
        }
        int iB = (this.d & 1) == 1 ? ps4.b(1, this.e) : 0;
        if ((this.d & 2) == 2) {
            iB += ps4.b(2, this.f);
        }
        if ((this.d & 4) == 4) {
            iB += ps4.h(3) + 1;
        }
        if ((this.d & 8) == 8) {
            iB += ps4.a(4, this.h.getNumber());
        }
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            iB += ps4.d(5, (s4) this.i.get(i2));
        }
        int i3 = 0;
        int iC = 0;
        while (true) {
            int size = this.j.size();
            list = this.j;
            if (i3 >= size) {
                break;
            }
            iC += ps4.c(((Integer) list.get(i3)).intValue());
            i3++;
        }
        int iD = iB + iC;
        if (!list.isEmpty()) {
            iD = iD + 1 + ps4.c(iC);
        }
        this.k = iC;
        for (int i4 = 0; i4 < this.l.size(); i4++) {
            iD += ps4.d(100, (s4) this.l.get(i4));
        }
        int size2 = this.c.size() + j() + iD;
        this.n = size2;
        return size2;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return smr.h();
    }

    @Override // defpackage.s4
    public final mhe e() {
        smr smrVarH = smr.h();
        smrVarH.j(this);
        return smrVarH;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        k930 k930Var = new k930(this);
        if ((this.d & 1) == 1) {
            ps4Var.o(1, this.e);
        }
        if ((this.d & 2) == 2) {
            ps4Var.o(2, this.f);
        }
        if ((this.d & 4) == 4) {
            boolean z = this.g;
            ps4Var.z(3, 0);
            ps4Var.s(z ? 1 : 0);
        }
        if ((this.d & 8) == 8) {
            ps4Var.n(4, this.h.getNumber());
        }
        for (int i = 0; i < this.i.size(); i++) {
            ps4Var.q(5, (s4) this.i.get(i));
        }
        if (this.j.size() > 0) {
            ps4Var.x(50);
            ps4Var.x(this.k);
        }
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            ps4Var.p(((Integer) this.j.get(i2)).intValue());
        }
        for (int i3 = 0; i3 < this.l.size(); i3++) {
            ps4Var.q(100, (s4) this.l.get(i3));
        }
        k930Var.A(1000, ps4Var);
        ps4Var.t(this.c);
    }

    public umr() {
        this.k = -1;
        this.m = (byte) -1;
        this.n = -1;
        this.c = as3.b;
    }

    public umr(smr smrVar) {
        super(smrVar);
        this.k = -1;
        this.m = (byte) -1;
        this.n = -1;
        this.c = smrVar.b;
    }
}
