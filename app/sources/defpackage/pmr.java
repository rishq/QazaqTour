package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pmr extends she {
    public static final pmr v;
    public static final bdh w = new bdh((byte) 19);
    public final as3 c;
    public int d;
    public List e;
    public boolean f;
    public int g;
    public pmr h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public pmr n;
    public int o;
    public pmr p;
    public int q;
    public int r;
    public List s;
    public byte t;
    public int u;

    static {
        pmr pmrVar = new pmr();
        v = pmrVar;
        pmrVar.q();
    }

    public pmr(hs4 hs4Var, z5c z5cVar) {
        this.t = (byte) -1;
        this.u = -1;
        q();
        zr3 zr3Var = new zr3();
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    int iN = hs4Var.n();
                    bdh bdhVar = w;
                    omr omrVarR = null;
                    switch (iN) {
                        case 0:
                            break;
                        case 8:
                            this.d |= 4096;
                            this.r = hs4Var.k();
                            continue;
                        case 18:
                            if ((i & 1) != 1) {
                                this.e = new ArrayList();
                                i |= 1;
                            }
                            this.e.add(hs4Var.g(nmr.j, z5cVar));
                            continue;
                        case 24:
                            this.d |= 1;
                            this.f = hs4Var.l() != 0;
                            continue;
                        case 32:
                            this.d |= 2;
                            this.g = hs4Var.k();
                            continue;
                        case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                            if ((this.d & 4) == 4) {
                                pmr pmrVar = this.h;
                                pmrVar.getClass();
                                omrVarR = r(pmrVar);
                            }
                            pmr pmrVar2 = (pmr) hs4Var.g(bdhVar, z5cVar);
                            this.h = pmrVar2;
                            if (omrVarR != null) {
                                omrVarR.k(pmrVar2);
                                this.h = omrVarR.j();
                            }
                            this.d |= 4;
                            continue;
                        case 48:
                            this.d |= 16;
                            this.j = hs4Var.k();
                            continue;
                        case SyslogConstants.LOG_NEWS /* 56 */:
                            this.d |= 32;
                            this.k = hs4Var.k();
                            continue;
                        case 64:
                            this.d |= 8;
                            this.i = hs4Var.k();
                            continue;
                        case SyslogConstants.LOG_CRON /* 72 */:
                            this.d |= 64;
                            this.l = hs4Var.k();
                            continue;
                        case 82:
                            if ((this.d & 256) == 256) {
                                pmr pmrVar3 = this.n;
                                pmrVar3.getClass();
                                omrVarR = r(pmrVar3);
                            }
                            pmr pmrVar4 = (pmr) hs4Var.g(bdhVar, z5cVar);
                            this.n = pmrVar4;
                            if (omrVarR != null) {
                                omrVarR.k(pmrVar4);
                                this.n = omrVarR.j();
                            }
                            this.d |= 256;
                            continue;
                        case SyslogConstants.LOG_FTP /* 88 */:
                            this.d |= 512;
                            this.o = hs4Var.k();
                            continue;
                        case SyslogConstants.LOG_NTP /* 96 */:
                            this.d |= 128;
                            this.m = hs4Var.k();
                            continue;
                        case 106:
                            if ((this.d & 1024) == 1024) {
                                pmr pmrVar5 = this.p;
                                pmrVar5.getClass();
                                omrVarR = r(pmrVar5);
                            }
                            pmr pmrVar6 = (pmr) hs4Var.g(bdhVar, z5cVar);
                            this.p = pmrVar6;
                            if (omrVarR != null) {
                                omrVarR.k(pmrVar6);
                                this.p = omrVarR.j();
                            }
                            this.d |= 1024;
                            continue;
                        case SyslogConstants.LOG_ALERT /* 112 */:
                            this.d |= 2048;
                            this.q = hs4Var.k();
                            continue;
                        case 802:
                            if ((i & 16384) != 16384) {
                                this.s = new ArrayList();
                                i |= 16384;
                            }
                            this.s.add(hs4Var.g(clr.i, z5cVar));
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
                if ((i & 1) == 1) {
                    this.e = Collections.unmodifiableList(this.e);
                }
                if ((i & 16384) == 16384) {
                    this.s = Collections.unmodifiableList(this.s);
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
        if ((i & 1) == 1) {
            this.e = Collections.unmodifiableList(this.e);
        }
        if ((i & 16384) == 16384) {
            this.s = Collections.unmodifiableList(this.s);
        }
        try {
            ps4VarK.l();
        } catch (IOException unused2) {
        } finally {
            this.c = zr3Var.c();
        }
        m();
    }

    public static omr r(pmr pmrVar) {
        omr omrVarH = omr.h();
        omrVarH.k(pmrVar);
        return omrVarH;
    }

    @Override // defpackage.r1l
    public final boolean a() {
        byte b = this.t;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.e.size(); i++) {
            if (!((nmr) this.e.get(i)).a()) {
                this.t = (byte) 0;
                return false;
            }
        }
        if ((this.d & 4) == 4 && !this.h.a()) {
            this.t = (byte) 0;
            return false;
        }
        if ((this.d & 256) == 256 && !this.n.a()) {
            this.t = (byte) 0;
            return false;
        }
        if ((this.d & 1024) == 1024 && !this.p.a()) {
            this.t = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.s.size(); i2++) {
            if (!((clr) this.s.get(i2)).a()) {
                this.t = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.t = (byte) 1;
            return true;
        }
        this.t = (byte) 0;
        return false;
    }

    @Override // defpackage.r1l
    public final s4 b() {
        return v;
    }

    @Override // defpackage.s4
    public final int c() {
        int i = this.u;
        if (i != -1) {
            return i;
        }
        int iB = (this.d & 4096) == 4096 ? ps4.b(1, this.r) : 0;
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            iB += ps4.d(2, (s4) this.e.get(i2));
        }
        if ((this.d & 1) == 1) {
            iB += ps4.h(3) + 1;
        }
        if ((this.d & 2) == 2) {
            iB += ps4.b(4, this.g);
        }
        if ((this.d & 4) == 4) {
            iB += ps4.d(5, this.h);
        }
        if ((this.d & 16) == 16) {
            iB += ps4.b(6, this.j);
        }
        if ((this.d & 32) == 32) {
            iB += ps4.b(7, this.k);
        }
        if ((this.d & 8) == 8) {
            iB += ps4.b(8, this.i);
        }
        if ((this.d & 64) == 64) {
            iB += ps4.b(9, this.l);
        }
        if ((this.d & 256) == 256) {
            iB += ps4.d(10, this.n);
        }
        if ((this.d & 512) == 512) {
            iB += ps4.b(11, this.o);
        }
        if ((this.d & 128) == 128) {
            iB += ps4.b(12, this.m);
        }
        if ((this.d & 1024) == 1024) {
            iB += ps4.d(13, this.p);
        }
        if ((this.d & 2048) == 2048) {
            iB += ps4.b(14, this.q);
        }
        for (int i3 = 0; i3 < this.s.size(); i3++) {
            iB += ps4.d(100, (s4) this.s.get(i3));
        }
        int size = this.c.size() + j() + iB;
        this.u = size;
        return size;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return omr.h();
    }

    @Override // defpackage.s4
    public final mhe e() {
        return r(this);
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        k930 k930Var = new k930(this);
        if ((this.d & 4096) == 4096) {
            ps4Var.o(1, this.r);
        }
        for (int i = 0; i < this.e.size(); i++) {
            ps4Var.q(2, (s4) this.e.get(i));
        }
        if ((this.d & 1) == 1) {
            boolean z = this.f;
            ps4Var.z(3, 0);
            ps4Var.s(z ? 1 : 0);
        }
        if ((this.d & 2) == 2) {
            ps4Var.o(4, this.g);
        }
        if ((this.d & 4) == 4) {
            ps4Var.q(5, this.h);
        }
        if ((this.d & 16) == 16) {
            ps4Var.o(6, this.j);
        }
        if ((this.d & 32) == 32) {
            ps4Var.o(7, this.k);
        }
        if ((this.d & 8) == 8) {
            ps4Var.o(8, this.i);
        }
        if ((this.d & 64) == 64) {
            ps4Var.o(9, this.l);
        }
        if ((this.d & 256) == 256) {
            ps4Var.q(10, this.n);
        }
        if ((this.d & 512) == 512) {
            ps4Var.o(11, this.o);
        }
        if ((this.d & 128) == 128) {
            ps4Var.o(12, this.m);
        }
        if ((this.d & 1024) == 1024) {
            ps4Var.q(13, this.p);
        }
        if ((this.d & 2048) == 2048) {
            ps4Var.o(14, this.q);
        }
        for (int i2 = 0; i2 < this.s.size(); i2++) {
            ps4Var.q(100, (s4) this.s.get(i2));
        }
        k930Var.A(200, ps4Var);
        ps4Var.t(this.c);
    }

    public final boolean p() {
        return (this.d & 16) == 16;
    }

    public final void q() {
        List list = Collections.EMPTY_LIST;
        this.e = list;
        this.f = false;
        this.g = 0;
        pmr pmrVar = v;
        this.h = pmrVar;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = pmrVar;
        this.o = 0;
        this.p = pmrVar;
        this.q = 0;
        this.r = 0;
        this.s = list;
    }

    public pmr() {
        this.t = (byte) -1;
        this.u = -1;
        this.c = as3.b;
    }

    public pmr(omr omrVar) {
        super(omrVar);
        this.t = (byte) -1;
        this.u = -1;
        this.c = omrVar.b;
    }
}
