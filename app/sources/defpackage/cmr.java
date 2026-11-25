package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cmr extends she {
    public static final cmr l;
    public static final bdh m = new bdh((byte) 14);
    public final as3 c;
    public int d;
    public kmr e;
    public imr f;
    public bmr g;
    public List h;
    public List i;
    public byte j;
    public int k;

    static {
        cmr cmrVar = new cmr();
        l = cmrVar;
        cmrVar.e = kmr.f;
        cmrVar.f = imr.f;
        cmrVar.g = bmr.l;
        List list = Collections.EMPTY_LIST;
        cmrVar.h = list;
        cmrVar.i = list;
    }

    public cmr(hs4 hs4Var, z5c z5cVar) {
        this.j = (byte) -1;
        this.k = -1;
        this.e = kmr.f;
        this.f = imr.f;
        this.g = bmr.l;
        List list = Collections.EMPTY_LIST;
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
                        amr amrVarH = null;
                        klr klrVarF = null;
                        klr klrVarG = null;
                        if (iN == 10) {
                            if ((this.d & 1) == 1) {
                                kmr kmrVar = this.e;
                                kmrVar.getClass();
                                klrVarF = klr.f();
                                klrVarF.p(kmrVar);
                            }
                            kmr kmrVar2 = (kmr) hs4Var.g(kmr.g, z5cVar);
                            this.e = kmrVar2;
                            if (klrVarF != null) {
                                klrVarF.p(kmrVar2);
                                this.e = klrVarF.l();
                            }
                            this.d |= 1;
                        } else if (iN == 18) {
                            if ((this.d & 2) == 2) {
                                imr imrVar = this.f;
                                imrVar.getClass();
                                klrVarG = klr.g();
                                klrVarG.o(imrVar);
                            }
                            imr imrVar2 = (imr) hs4Var.g(imr.g, z5cVar);
                            this.f = imrVar2;
                            if (klrVarG != null) {
                                klrVarG.o(imrVar2);
                                this.f = klrVarG.k();
                            }
                            this.d |= 2;
                        } else if (iN == 26) {
                            if ((this.d & 4) == 4) {
                                bmr bmrVar = this.g;
                                bmrVar.getClass();
                                amrVarH = amr.h();
                                amrVarH.l(bmrVar);
                            }
                            bmr bmrVar2 = (bmr) hs4Var.g(bmr.m, z5cVar);
                            this.g = bmrVar2;
                            if (amrVarH != null) {
                                amrVarH.l(bmrVar2);
                                this.g = amrVarH.j();
                            }
                            this.d |= 4;
                        } else if (iN == 34) {
                            int i2 = (i == true ? 1 : 0) & 8;
                            i = i;
                            if (i2 != 8) {
                                this.h = new ArrayList();
                                i = (i == true ? 1 : 0) | 8;
                            }
                            this.h.add(hs4Var.g(flr.I, z5cVar));
                        } else if (iN == 42) {
                            int i3 = (i == true ? 1 : 0) & 16;
                            i = i;
                            if (i3 != 16) {
                                this.i = new ArrayList();
                                i = (i == true ? 1 : 0) | 16;
                            }
                            this.i.add(hs4Var.g(clr.i, z5cVar));
                        } else if (!n(hs4Var, ps4VarK, z5cVar, iN)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (((i == true ? 1 : 0) & 8) == 8) {
                        this.h = Collections.unmodifiableList(this.h);
                    }
                    if (((i == true ? 1 : 0) & 16) == 16) {
                        this.i = Collections.unmodifiableList(this.i);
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
        if (((i == true ? 1 : 0) & 8) == 8) {
            this.h = Collections.unmodifiableList(this.h);
        }
        if (((i == true ? 1 : 0) & 16) == 16) {
            this.i = Collections.unmodifiableList(this.i);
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
        if ((this.d & 2) == 2 && !this.f.a()) {
            this.j = (byte) 0;
            return false;
        }
        if ((this.d & 4) == 4 && !this.g.a()) {
            this.j = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.h.size(); i++) {
            if (!((flr) this.h.get(i)).a()) {
                this.j = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            if (!((clr) this.i.get(i2)).a()) {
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
        int i = this.k;
        if (i != -1) {
            return i;
        }
        int iD = (this.d & 1) == 1 ? ps4.d(1, this.e) : 0;
        if ((this.d & 2) == 2) {
            iD += ps4.d(2, this.f);
        }
        if ((this.d & 4) == 4) {
            iD += ps4.d(3, this.g);
        }
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            iD += ps4.d(4, (s4) this.h.get(i2));
        }
        for (int i3 = 0; i3 < this.i.size(); i3++) {
            iD += ps4.d(5, (s4) this.i.get(i3));
        }
        int size = this.c.size() + j() + iD;
        this.k = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return amr.i();
    }

    @Override // defpackage.s4
    public final mhe e() {
        amr amrVarI = amr.i();
        amrVarI.m(this);
        return amrVarI;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        k930 k930Var = new k930(this);
        if ((this.d & 1) == 1) {
            ps4Var.q(1, this.e);
        }
        if ((this.d & 2) == 2) {
            ps4Var.q(2, this.f);
        }
        if ((this.d & 4) == 4) {
            ps4Var.q(3, this.g);
        }
        for (int i = 0; i < this.h.size(); i++) {
            ps4Var.q(4, (s4) this.h.get(i));
        }
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            ps4Var.q(5, (s4) this.i.get(i2));
        }
        k930Var.A(200, ps4Var);
        ps4Var.t(this.c);
    }

    public cmr() {
        this.j = (byte) -1;
        this.k = -1;
        this.c = as3.b;
    }

    public cmr(amr amrVar) {
        super(amrVar);
        this.j = (byte) -1;
        this.k = -1;
        this.c = amrVar.b;
    }
}
