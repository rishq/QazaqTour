package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jlr extends she {
    public static final jlr l;
    public static final bdh m = new bdh((byte) 9);
    public final as3 c;
    public int d;
    public int e;
    public List f;
    public List g;
    public List h;
    public List i;
    public byte j;
    public int k;

    static {
        jlr jlrVar = new jlr();
        l = jlrVar;
        jlrVar.e = 6;
        List list = Collections.EMPTY_LIST;
        jlrVar.f = list;
        jlrVar.g = list;
        jlrVar.h = list;
        jlrVar.i = list;
    }

    public jlr(hs4 hs4Var, z5c z5cVar) {
        this.j = (byte) -1;
        this.k = -1;
        this.e = 6;
        List list = Collections.EMPTY_LIST;
        this.f = list;
        this.g = list;
        this.h = list;
        this.i = list;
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
                        } else if (iN == 18) {
                            if ((i & 2) != 2) {
                                this.f = new ArrayList();
                                i |= 2;
                            }
                            this.f.add(hs4Var.g(xmr.p, z5cVar));
                        } else if (iN == 26) {
                            if ((i & 16) != 16) {
                                this.i = new ArrayList();
                                i |= 16;
                            }
                            this.i.add(hs4Var.g(clr.i, z5cVar));
                        } else if (iN == 248) {
                            if ((i & 4) != 4) {
                                this.g = new ArrayList();
                                i |= 4;
                            }
                            this.g.add(Integer.valueOf(hs4Var.k()));
                        } else if (iN == 250) {
                            int iE = hs4Var.e(hs4Var.k());
                            if ((i & 4) != 4 && hs4Var.c() > 0) {
                                this.g = new ArrayList();
                                i |= 4;
                            }
                            while (hs4Var.c() > 0) {
                                this.g.add(Integer.valueOf(hs4Var.k()));
                            }
                            hs4Var.d(iE);
                        } else if (iN == 258) {
                            if ((i & 8) != 8) {
                                this.h = new ArrayList();
                                i |= 8;
                            }
                            this.h.add(hs4Var.g(hlr.i, z5cVar));
                        } else if (!n(hs4Var, ps4VarK, z5cVar, iN)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if ((i & 2) == 2) {
                        this.f = Collections.unmodifiableList(this.f);
                    }
                    if ((i & 16) == 16) {
                        this.i = Collections.unmodifiableList(this.i);
                    }
                    if ((i & 4) == 4) {
                        this.g = Collections.unmodifiableList(this.g);
                    }
                    if ((i & 8) == 8) {
                        this.h = Collections.unmodifiableList(this.h);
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
        if ((i & 2) == 2) {
            this.f = Collections.unmodifiableList(this.f);
        }
        if ((i & 16) == 16) {
            this.i = Collections.unmodifiableList(this.i);
        }
        if ((i & 4) == 4) {
            this.g = Collections.unmodifiableList(this.g);
        }
        if ((i & 8) == 8) {
            this.h = Collections.unmodifiableList(this.h);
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
        byte b = this.j;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.f.size(); i++) {
            if (!((xmr) this.f.get(i)).a()) {
                this.j = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            if (!((hlr) this.h.get(i2)).a()) {
                this.j = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.i.size(); i3++) {
            if (!((clr) this.i.get(i3)).a()) {
                this.j = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.j = (byte) 1;
            return true;
        }
        this.j = (byte) 0;
        return false;
    }

    @Override // defpackage.r1l
    public final s4 b() {
        return l;
    }

    @Override // defpackage.s4
    public final int c() {
        List list;
        int i = this.k;
        if (i != -1) {
            return i;
        }
        int iB = (this.d & 1) == 1 ? ps4.b(1, this.e) : 0;
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            iB += ps4.d(2, (s4) this.f.get(i2));
        }
        for (int i3 = 0; i3 < this.i.size(); i3++) {
            iB += ps4.d(3, (s4) this.i.get(i3));
        }
        int i4 = 0;
        int iC = 0;
        while (true) {
            int size = this.g.size();
            list = this.g;
            if (i4 >= size) {
                break;
            }
            iC += ps4.c(((Integer) list.get(i4)).intValue());
            i4++;
        }
        int size2 = (list.size() * 2) + iB + iC;
        for (int i5 = 0; i5 < this.h.size(); i5++) {
            size2 += ps4.d(32, (s4) this.h.get(i5));
        }
        int size3 = this.c.size() + j() + size2;
        this.k = size3;
        return size3;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return ilr.h();
    }

    @Override // defpackage.s4
    public final mhe e() {
        ilr ilrVarH = ilr.h();
        ilrVarH.j(this);
        return ilrVarH;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        k930 k930Var = new k930(this);
        if ((this.d & 1) == 1) {
            ps4Var.o(1, this.e);
        }
        for (int i = 0; i < this.f.size(); i++) {
            ps4Var.q(2, (s4) this.f.get(i));
        }
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            ps4Var.q(3, (s4) this.i.get(i2));
        }
        for (int i3 = 0; i3 < this.g.size(); i3++) {
            ps4Var.o(31, ((Integer) this.g.get(i3)).intValue());
        }
        for (int i4 = 0; i4 < this.h.size(); i4++) {
            ps4Var.q(32, (s4) this.h.get(i4));
        }
        k930Var.A(19000, ps4Var);
        ps4Var.t(this.c);
    }

    public jlr() {
        this.j = (byte) -1;
        this.k = -1;
        this.c = as3.b;
    }

    public jlr(ilr ilrVar) {
        super(ilrVar);
        this.j = (byte) -1;
        this.k = -1;
        this.c = ilrVar.b;
    }
}
