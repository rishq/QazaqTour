package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class rmr extends she {
    public static final rmr q;
    public static final glr r = new glr((byte) 3);
    public final as3 c;
    public int d;
    public int e;
    public int f;
    public List g;
    public pmr h;
    public int i;
    public pmr j;
    public int k;
    public List l;
    public List m;
    public List n;
    public byte o;
    public int p;

    static {
        rmr rmrVar = new rmr();
        q = rmrVar;
        rmrVar.e = 6;
        rmrVar.f = 0;
        List list = Collections.EMPTY_LIST;
        rmrVar.g = list;
        pmr pmrVar = pmr.v;
        rmrVar.h = pmrVar;
        rmrVar.i = 0;
        rmrVar.j = pmrVar;
        rmrVar.k = 0;
        rmrVar.l = list;
        rmrVar.m = list;
        rmrVar.n = list;
    }

    public rmr(hs4 hs4Var, z5c z5cVar) {
        this.o = (byte) -1;
        this.p = -1;
        this.e = 6;
        boolean z = false;
        this.f = 0;
        List list = Collections.EMPTY_LIST;
        this.g = list;
        pmr pmrVar = pmr.v;
        this.h = pmrVar;
        this.i = 0;
        this.j = pmrVar;
        this.k = 0;
        this.l = list;
        this.m = list;
        this.n = list;
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        int i = 0;
        while (!z) {
            try {
                try {
                    int iN = hs4Var.n();
                    omr omrVarR = null;
                    switch (iN) {
                        case 0:
                            break;
                        case 8:
                            this.d |= 1;
                            this.e = hs4Var.k();
                            continue;
                        case 16:
                            this.d |= 2;
                            this.f = hs4Var.k();
                            continue;
                        case ct10.CITYID_FIELD_NUMBER /* 26 */:
                            if ((i & 4) != 4) {
                                this.g = new ArrayList();
                                i |= 4;
                            }
                            this.g.add(hs4Var.g(umr.p, z5cVar));
                            continue;
                        case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                            if ((this.d & 4) == 4) {
                                pmr pmrVar2 = this.h;
                                pmrVar2.getClass();
                                omrVarR = pmr.r(pmrVar2);
                            }
                            pmr pmrVar3 = (pmr) hs4Var.g(pmr.w, z5cVar);
                            this.h = pmrVar3;
                            if (omrVarR != null) {
                                omrVarR.k(pmrVar3);
                                this.h = omrVarR.j();
                            }
                            this.d |= 4;
                            continue;
                        case 40:
                            this.d |= 8;
                            this.i = hs4Var.k();
                            continue;
                        case 50:
                            if ((this.d & 16) == 16) {
                                pmr pmrVar4 = this.j;
                                pmrVar4.getClass();
                                omrVarR = pmr.r(pmrVar4);
                            }
                            pmr pmrVar5 = (pmr) hs4Var.g(pmr.w, z5cVar);
                            this.j = pmrVar5;
                            if (omrVarR != null) {
                                omrVarR.k(pmrVar5);
                                this.j = omrVarR.j();
                            }
                            this.d |= 16;
                            continue;
                        case SyslogConstants.LOG_NEWS /* 56 */:
                            this.d |= 32;
                            this.k = hs4Var.k();
                            continue;
                        case 66:
                            if ((i & 128) != 128) {
                                this.l = new ArrayList();
                                i |= 128;
                            }
                            this.l.add(hs4Var.g(clr.i, z5cVar));
                            continue;
                        case 248:
                            if ((i & 256) != 256) {
                                this.m = new ArrayList();
                                i |= 256;
                            }
                            this.m.add(Integer.valueOf(hs4Var.k()));
                            continue;
                        case 250:
                            int iE = hs4Var.e(hs4Var.k());
                            if ((i & 256) != 256 && hs4Var.c() > 0) {
                                this.m = new ArrayList();
                                i |= 256;
                            }
                            while (hs4Var.c() > 0) {
                                this.m.add(Integer.valueOf(hs4Var.k()));
                            }
                            hs4Var.d(iE);
                            continue;
                        case 258:
                            if ((i & 512) != 512) {
                                this.n = new ArrayList();
                                i |= 512;
                            }
                            this.n.add(hs4Var.g(hlr.i, z5cVar));
                            continue;
                        default:
                            if (!n(hs4Var, ps4VarK, z5cVar, iN)) {
                                break;
                            }
                            break;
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
                if ((i & 4) == 4) {
                    this.g = Collections.unmodifiableList(this.g);
                }
                if ((i & 128) == 128) {
                    this.l = Collections.unmodifiableList(this.l);
                }
                if ((i & 256) == 256) {
                    this.m = Collections.unmodifiableList(this.m);
                }
                if ((i & 512) == 512) {
                    this.n = Collections.unmodifiableList(this.n);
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
        if ((i & 4) == 4) {
            this.g = Collections.unmodifiableList(this.g);
        }
        if ((i & 128) == 128) {
            this.l = Collections.unmodifiableList(this.l);
        }
        if ((i & 256) == 256) {
            this.m = Collections.unmodifiableList(this.m);
        }
        if ((i & 512) == 512) {
            this.n = Collections.unmodifiableList(this.n);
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
        byte b = this.o;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.d & 2) != 2) {
            this.o = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.g.size(); i++) {
            if (!((umr) this.g.get(i)).a()) {
                this.o = (byte) 0;
                return false;
            }
        }
        if ((this.d & 4) == 4 && !this.h.a()) {
            this.o = (byte) 0;
            return false;
        }
        if ((this.d & 16) == 16 && !this.j.a()) {
            this.o = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            if (!((clr) this.l.get(i2)).a()) {
                this.o = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.n.size(); i3++) {
            if (!((hlr) this.n.get(i3)).a()) {
                this.o = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.o = (byte) 1;
            return true;
        }
        this.o = (byte) 0;
        return false;
    }

    @Override // defpackage.r1l
    public final s4 b() {
        return q;
    }

    @Override // defpackage.s4
    public final int c() {
        List list;
        int i = this.p;
        if (i != -1) {
            return i;
        }
        int iB = (this.d & 1) == 1 ? ps4.b(1, this.e) : 0;
        if ((this.d & 2) == 2) {
            iB += ps4.b(2, this.f);
        }
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            iB += ps4.d(3, (s4) this.g.get(i2));
        }
        if ((this.d & 4) == 4) {
            iB += ps4.d(4, this.h);
        }
        if ((this.d & 8) == 8) {
            iB += ps4.b(5, this.i);
        }
        if ((this.d & 16) == 16) {
            iB += ps4.d(6, this.j);
        }
        if ((this.d & 32) == 32) {
            iB += ps4.b(7, this.k);
        }
        for (int i3 = 0; i3 < this.l.size(); i3++) {
            iB += ps4.d(8, (s4) this.l.get(i3));
        }
        int i4 = 0;
        int iC = 0;
        while (true) {
            int size = this.m.size();
            list = this.m;
            if (i4 >= size) {
                break;
            }
            iC += ps4.c(((Integer) list.get(i4)).intValue());
            i4++;
        }
        int size2 = (list.size() * 2) + iB + iC;
        for (int i5 = 0; i5 < this.n.size(); i5++) {
            size2 += ps4.d(32, (s4) this.n.get(i5));
        }
        int size3 = this.c.size() + j() + size2;
        this.p = size3;
        return size3;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return qmr.i();
    }

    @Override // defpackage.s4
    public final mhe e() {
        qmr qmrVarI = qmr.i();
        qmrVarI.j(this);
        return qmrVarI;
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
        for (int i = 0; i < this.g.size(); i++) {
            ps4Var.q(3, (s4) this.g.get(i));
        }
        if ((this.d & 4) == 4) {
            ps4Var.q(4, this.h);
        }
        if ((this.d & 8) == 8) {
            ps4Var.o(5, this.i);
        }
        if ((this.d & 16) == 16) {
            ps4Var.q(6, this.j);
        }
        if ((this.d & 32) == 32) {
            ps4Var.o(7, this.k);
        }
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            ps4Var.q(8, (s4) this.l.get(i2));
        }
        for (int i3 = 0; i3 < this.m.size(); i3++) {
            ps4Var.o(31, ((Integer) this.m.get(i3)).intValue());
        }
        for (int i4 = 0; i4 < this.n.size(); i4++) {
            ps4Var.q(32, (s4) this.n.get(i4));
        }
        k930Var.A(200, ps4Var);
        ps4Var.t(this.c);
    }

    public final int p() {
        return this.f;
    }

    public rmr() {
        this.o = (byte) -1;
        this.p = -1;
        this.c = as3.b;
    }

    public rmr(qmr qmrVar) {
        super(qmrVar);
        this.o = (byte) -1;
        this.p = -1;
        this.c = qmrVar.b;
    }
}
