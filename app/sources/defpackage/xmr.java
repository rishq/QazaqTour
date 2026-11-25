package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xmr extends she {
    public static final xmr o;
    public static final bdh p = new bdh((byte) 23);
    public final as3 c;
    public int d;
    public int e;
    public int f;
    public pmr g;
    public int h;
    public pmr i;
    public int j;
    public List k;
    public zkr l;
    public byte m;
    public int n;

    static {
        xmr xmrVar = new xmr();
        o = xmrVar;
        xmrVar.e = 0;
        xmrVar.f = 0;
        pmr pmrVar = pmr.v;
        xmrVar.g = pmrVar;
        xmrVar.h = 0;
        xmrVar.i = pmrVar;
        xmrVar.j = 0;
        xmrVar.k = Collections.EMPTY_LIST;
        xmrVar.l = zkr.q;
    }

    public xmr(hs4 hs4Var, z5c z5cVar) {
        this.m = (byte) -1;
        this.n = -1;
        boolean z = false;
        this.e = 0;
        this.f = 0;
        pmr pmrVar = pmr.v;
        this.g = pmrVar;
        this.h = 0;
        this.i = pmrVar;
        this.j = 0;
        this.k = Collections.EMPTY_LIST;
        this.l = zkr.q;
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
                        } else if (iN != 16) {
                            xkr xkrVarF = null;
                            omr omrVarR = null;
                            omr omrVarR2 = null;
                            if (iN == 26) {
                                if ((this.d & 4) == 4) {
                                    pmr pmrVar2 = this.g;
                                    pmrVar2.getClass();
                                    omrVarR = pmr.r(pmrVar2);
                                }
                                pmr pmrVar3 = (pmr) hs4Var.g(pmr.w, z5cVar);
                                this.g = pmrVar3;
                                if (omrVarR != null) {
                                    omrVarR.k(pmrVar3);
                                    this.g = omrVarR.j();
                                }
                                this.d |= 4;
                            } else if (iN == 34) {
                                if ((this.d & 16) == 16) {
                                    pmr pmrVar4 = this.i;
                                    pmrVar4.getClass();
                                    omrVarR2 = pmr.r(pmrVar4);
                                }
                                pmr pmrVar5 = (pmr) hs4Var.g(pmr.w, z5cVar);
                                this.i = pmrVar5;
                                if (omrVarR2 != null) {
                                    omrVarR2.k(pmrVar5);
                                    this.i = omrVarR2.j();
                                }
                                this.d |= 16;
                            } else if (iN == 40) {
                                this.d |= 8;
                                this.h = hs4Var.k();
                            } else if (iN == 48) {
                                this.d |= 32;
                                this.j = hs4Var.k();
                            } else if (iN == 58) {
                                int i = (c == true ? 1 : 0) & '@';
                                c = c;
                                if (i != 64) {
                                    this.k = new ArrayList();
                                    c = '@';
                                }
                                this.k.add(hs4Var.g(clr.i, z5cVar));
                            } else if (iN == 66) {
                                if ((this.d & 64) == 64) {
                                    zkr zkrVar = this.l;
                                    zkrVar.getClass();
                                    xkrVarF = xkr.f();
                                    xkrVarF.h(zkrVar);
                                }
                                zkr zkrVar2 = (zkr) hs4Var.g(zkr.r, z5cVar);
                                this.l = zkrVar2;
                                if (xkrVarF != null) {
                                    xkrVarF.h(zkrVar2);
                                    this.l = xkrVarF.g();
                                }
                                this.d |= 64;
                            } else if (!n(hs4Var, ps4VarK, z5cVar, iN)) {
                            }
                        } else {
                            this.d |= 2;
                            this.f = hs4Var.k();
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (((c == true ? 1 : 0) & '@') == 64) {
                        this.k = Collections.unmodifiableList(this.k);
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
        if (((c == true ? 1 : 0) & '@') == 64) {
            this.k = Collections.unmodifiableList(this.k);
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
        if ((i & 2) != 2) {
            this.m = (byte) 0;
            return false;
        }
        if ((i & 4) == 4 && !this.g.a()) {
            this.m = (byte) 0;
            return false;
        }
        if ((this.d & 16) == 16 && !this.i.a()) {
            this.m = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            if (!((clr) this.k.get(i2)).a()) {
                this.m = (byte) 0;
                return false;
            }
        }
        if ((this.d & 64) == 64 && !this.l.a()) {
            this.m = (byte) 0;
            return false;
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
        int i = this.n;
        if (i != -1) {
            return i;
        }
        int iB = (this.d & 1) == 1 ? ps4.b(1, this.e) : 0;
        if ((this.d & 2) == 2) {
            iB += ps4.b(2, this.f);
        }
        if ((this.d & 4) == 4) {
            iB += ps4.d(3, this.g);
        }
        if ((this.d & 16) == 16) {
            iB += ps4.d(4, this.i);
        }
        if ((this.d & 8) == 8) {
            iB += ps4.b(5, this.h);
        }
        if ((this.d & 32) == 32) {
            iB += ps4.b(6, this.j);
        }
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            iB += ps4.d(7, (s4) this.k.get(i2));
        }
        if ((this.d & 64) == 64) {
            iB += ps4.d(8, this.l);
        }
        int size = this.c.size() + j() + iB;
        this.n = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return wmr.h();
    }

    @Override // defpackage.s4
    public final mhe e() {
        wmr wmrVarH = wmr.h();
        wmrVarH.j(this);
        return wmrVarH;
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
            ps4Var.q(3, this.g);
        }
        if ((this.d & 16) == 16) {
            ps4Var.q(4, this.i);
        }
        if ((this.d & 8) == 8) {
            ps4Var.o(5, this.h);
        }
        if ((this.d & 32) == 32) {
            ps4Var.o(6, this.j);
        }
        for (int i = 0; i < this.k.size(); i++) {
            ps4Var.q(7, (s4) this.k.get(i));
        }
        if ((this.d & 64) == 64) {
            ps4Var.q(8, this.l);
        }
        k930Var.A(200, ps4Var);
        ps4Var.t(this.c);
    }

    public xmr() {
        this.m = (byte) -1;
        this.n = -1;
        this.c = as3.b;
    }

    public xmr(wmr wmrVar) {
        super(wmrVar);
        this.m = (byte) -1;
        this.n = -1;
        this.c = wmrVar.b;
    }
}
