package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bmr extends she {
    public static final bmr l;
    public static final bdh m = new bdh(HttpConstants.CR);
    public final as3 c;
    public int d;
    public List e;
    public List f;
    public List g;
    public vmr h;
    public cnr i;
    public byte j;
    public int k;

    static {
        bmr bmrVar = new bmr();
        l = bmrVar;
        List list = Collections.EMPTY_LIST;
        bmrVar.e = list;
        bmrVar.f = list;
        bmrVar.g = list;
        bmrVar.h = vmr.h;
        bmrVar.i = cnr.f;
    }

    public bmr(hs4 hs4Var, z5c z5cVar) {
        this.j = (byte) -1;
        this.k = -1;
        List list = Collections.EMPTY_LIST;
        this.e = list;
        this.f = list;
        this.g = list;
        this.h = vmr.h;
        this.i = cnr.f;
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    int iN = hs4Var.n();
                    if (iN != 0) {
                        if (iN == 26) {
                            int i2 = (i == true ? 1 : 0) & 1;
                            i = i;
                            if (i2 != 1) {
                                this.e = new ArrayList();
                                i = (i == true ? 1 : 0) | 1;
                            }
                            this.e.add(hs4Var.g(xlr.A, z5cVar));
                        } else if (iN == 34) {
                            int i3 = (i == true ? 1 : 0) & 2;
                            i = i;
                            if (i3 != 2) {
                                this.f = new ArrayList();
                                i = (i == true ? 1 : 0) | 2;
                            }
                            this.f.add(hs4Var.g(emr.G, z5cVar));
                        } else if (iN != 42) {
                            klr klrVarH = null;
                            wkr wkrVarI = null;
                            if (iN == 242) {
                                if ((this.d & 1) == 1) {
                                    vmr vmrVar = this.h;
                                    vmrVar.getClass();
                                    wkrVarI = vmr.i(vmrVar);
                                }
                                vmr vmrVar2 = (vmr) hs4Var.g(vmr.i, z5cVar);
                                this.h = vmrVar2;
                                if (wkrVarI != null) {
                                    wkrVarI.m(vmrVar2);
                                    this.h = wkrVarI.j();
                                }
                                this.d |= 1;
                            } else if (iN == 258) {
                                if ((this.d & 2) == 2) {
                                    cnr cnrVar = this.i;
                                    cnrVar.getClass();
                                    klrVarH = klr.h();
                                    klrVarH.q(cnrVar);
                                }
                                cnr cnrVar2 = (cnr) hs4Var.g(cnr.g, z5cVar);
                                this.i = cnrVar2;
                                if (klrVarH != null) {
                                    klrVarH.q(cnrVar2);
                                    this.i = klrVarH.m();
                                }
                                this.d |= 2;
                            } else if (!n(hs4Var, ps4VarK, z5cVar, iN)) {
                            }
                        } else {
                            int i4 = (i == true ? 1 : 0) & 4;
                            i = i;
                            if (i4 != 4) {
                                this.g = new ArrayList();
                                i = (i == true ? 1 : 0) | 4;
                            }
                            this.g.add(hs4Var.g(rmr.r, z5cVar));
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (((i == true ? 1 : 0) & 1) == 1) {
                        this.e = Collections.unmodifiableList(this.e);
                    }
                    if (((i == true ? 1 : 0) & 2) == 2) {
                        this.f = Collections.unmodifiableList(this.f);
                    }
                    if (((i == true ? 1 : 0) & 4) == 4) {
                        this.g = Collections.unmodifiableList(this.g);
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
        if (((i == true ? 1 : 0) & 1) == 1) {
            this.e = Collections.unmodifiableList(this.e);
        }
        if (((i == true ? 1 : 0) & 2) == 2) {
            this.f = Collections.unmodifiableList(this.f);
        }
        if (((i == true ? 1 : 0) & 4) == 4) {
            this.g = Collections.unmodifiableList(this.g);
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
        for (int i = 0; i < this.e.size(); i++) {
            if (!((xlr) this.e.get(i)).a()) {
                this.j = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            if (!((emr) this.f.get(i2)).a()) {
                this.j = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.g.size(); i3++) {
            if (!((rmr) this.g.get(i3)).a()) {
                this.j = (byte) 0;
                return false;
            }
        }
        if ((this.d & 1) == 1 && !this.h.a()) {
            this.j = (byte) 0;
            return false;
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
        int iD = 0;
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            iD += ps4.d(3, (s4) this.e.get(i2));
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            iD += ps4.d(4, (s4) this.f.get(i3));
        }
        for (int i4 = 0; i4 < this.g.size(); i4++) {
            iD += ps4.d(5, (s4) this.g.get(i4));
        }
        if ((this.d & 1) == 1) {
            iD += ps4.d(30, this.h);
        }
        if ((this.d & 2) == 2) {
            iD += ps4.d(32, this.i);
        }
        int size = this.c.size() + j() + iD;
        this.k = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return amr.h();
    }

    @Override // defpackage.s4
    public final mhe e() {
        amr amrVarH = amr.h();
        amrVarH.l(this);
        return amrVarH;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        k930 k930Var = new k930(this);
        for (int i = 0; i < this.e.size(); i++) {
            ps4Var.q(3, (s4) this.e.get(i));
        }
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            ps4Var.q(4, (s4) this.f.get(i2));
        }
        for (int i3 = 0; i3 < this.g.size(); i3++) {
            ps4Var.q(5, (s4) this.g.get(i3));
        }
        if ((this.d & 1) == 1) {
            ps4Var.q(30, this.h);
        }
        if ((this.d & 2) == 2) {
            ps4Var.q(32, this.i);
        }
        k930Var.A(200, ps4Var);
        ps4Var.t(this.c);
    }

    public bmr() {
        this.j = (byte) -1;
        this.k = -1;
        this.c = as3.b;
    }

    public bmr(amr amrVar) {
        super(amrVar);
        this.j = (byte) -1;
        this.k = -1;
        this.c = amrVar.b;
    }
}
