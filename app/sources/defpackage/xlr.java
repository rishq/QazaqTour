package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xlr extends she {
    public static final bdh A = new bdh((byte) 12);
    public static final xlr z;
    public final as3 c;
    public int d;
    public int e;
    public int f;
    public int g;
    public pmr h;
    public int i;
    public List j;
    public pmr k;
    public int l;
    public List m;
    public List n;
    public int o;
    public List p;
    public List q;
    public vmr r;
    public List s;
    public llr t;
    public List u;
    public List v;
    public List w;
    public byte x;
    public int y;

    static {
        xlr xlrVar = new xlr();
        z = xlrVar;
        xlrVar.p();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0045  */
    /* JADX WARN: Code duplicated, block: B:134:0x0339  */
    /* JADX WARN: Code duplicated, block: B:137:0x0345  */
    /* JADX WARN: Code duplicated, block: B:140:0x0351  */
    /* JADX WARN: Code duplicated, block: B:143:0x035d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0369  */
    /* JADX WARN: Code duplicated, block: B:149:0x0375  */
    /* JADX WARN: Code duplicated, block: B:152:0x0381  */
    /* JADX WARN: Code duplicated, block: B:155:0x038f  */
    /* JADX WARN: Code duplicated, block: B:158:0x039d  */
    /* JADX WARN: Multi-variable type inference failed */
    public xlr(hs4 hs4Var, z5c z5cVar) throws Throwable {
        int i;
        this.o = -1;
        this.x = (byte) -1;
        this.y = -1;
        p();
        zr3 zr3Var = new zr3();
        boolean z2 = true;
        ps4 ps4VarK = ps4.k(zr3Var, 1);
        boolean z3 = false;
        int i2 = 0;
        while (true) {
            int i3 = 32768;
            int i4 = 131072;
            boolean z4 = z2;
            if (z3) {
                if ((i2 & 32) == 32) {
                    this.j = Collections.unmodifiableList(this.j);
                }
                if ((i2 & 2048) == 2048) {
                    this.q = Collections.unmodifiableList(this.q);
                }
                if ((i2 & 256) == 256) {
                    this.m = Collections.unmodifiableList(this.m);
                }
                if ((i2 & 512) == 512) {
                    this.n = Collections.unmodifiableList(this.n);
                }
                if ((i2 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 65536) {
                    this.v = Collections.unmodifiableList(this.v);
                }
                if ((i2 & 1024) == 1024) {
                    this.p = Collections.unmodifiableList(this.p);
                }
                if ((i2 & 8192) == 8192) {
                    this.s = Collections.unmodifiableList(this.s);
                }
                if ((i2 & 32768) == 32768) {
                    this.u = Collections.unmodifiableList(this.u);
                }
                if ((i2 & 131072) == 131072) {
                    this.w = Collections.unmodifiableList(this.w);
                }
                try {
                    ps4VarK.l();
                } catch (IOException unused) {
                } finally {
                    this.c = zr3Var.c();
                }
                m();
                return;
            }
            try {
                int iN = hs4Var.n();
                Cloneable cloneableR = null;
                switch (iN) {
                    case 0:
                        z3 = z4;
                        z2 = z4;
                        break;
                    case 8:
                        this.d |= 2;
                        this.f = hs4Var.k();
                        z2 = z4;
                        break;
                    case 16:
                        this.d |= 4;
                        this.g = hs4Var.k();
                        z2 = z4;
                        break;
                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        if ((this.d & 8) == 8) {
                            pmr pmrVar = this.h;
                            pmrVar.getClass();
                            cloneableR = pmr.r(pmrVar);
                        }
                        omr omrVar = cloneableR;
                        pmr pmrVar2 = (pmr) hs4Var.g(pmr.w, z5cVar);
                        this.h = pmrVar2;
                        if (omrVar != 0) {
                            omrVar.k(pmrVar2);
                            this.h = omrVar.j();
                        }
                        this.d |= 8;
                        z2 = z4;
                        break;
                    case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        if ((i2 & 32) != 32) {
                            this.j = new ArrayList();
                            i2 |= 32;
                        }
                        this.j.add(hs4Var.g(umr.p, z5cVar));
                        z2 = z4;
                        break;
                    case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                        if ((this.d & 32) == 32) {
                            pmr pmrVar3 = this.k;
                            pmrVar3.getClass();
                            cloneableR = pmr.r(pmrVar3);
                        }
                        omr omrVar2 = cloneableR;
                        pmr pmrVar4 = (pmr) hs4Var.g(pmr.w, z5cVar);
                        this.k = pmrVar4;
                        if (omrVar2 != 0) {
                            omrVar2.k(pmrVar4);
                            this.k = omrVar2.j();
                        }
                        this.d |= 32;
                        z2 = z4;
                        break;
                    case 50:
                        if ((i2 & 2048) != 2048) {
                            this.q = new ArrayList();
                            i2 |= 2048;
                        }
                        this.q.add(hs4Var.g(xmr.p, z5cVar));
                        z2 = z4;
                        break;
                    case SyslogConstants.LOG_NEWS /* 56 */:
                        this.d |= 16;
                        this.i = hs4Var.k();
                        z2 = z4;
                        break;
                    case 64:
                        this.d |= 64;
                        this.l = hs4Var.k();
                        z2 = z4;
                        break;
                    case SyslogConstants.LOG_CRON /* 72 */:
                        this.d |= 1;
                        this.e = hs4Var.k();
                        z2 = z4;
                        break;
                    case 82:
                        if ((i2 & 256) != 256) {
                            this.m = new ArrayList();
                            i2 |= 256;
                        }
                        this.m.add(hs4Var.g(pmr.w, z5cVar));
                        z2 = z4;
                        break;
                    case SyslogConstants.LOG_FTP /* 88 */:
                        if ((i2 & 512) != 512) {
                            this.n = new ArrayList();
                            i2 |= 512;
                        }
                        this.n.add(Integer.valueOf(hs4Var.k()));
                        z2 = z4;
                        break;
                    case 90:
                        int iE = hs4Var.e(hs4Var.k());
                        if ((i2 & 512) != 512 && hs4Var.c() > 0) {
                            this.n = new ArrayList();
                            i2 |= 512;
                        }
                        while (hs4Var.c() > 0) {
                            this.n.add(Integer.valueOf(hs4Var.k()));
                        }
                        hs4Var.d(iE);
                        z2 = z4;
                        break;
                    case 98:
                        if ((i2 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 65536) {
                            this.v = new ArrayList();
                            i2 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        this.v.add(hs4Var.g(clr.i, z5cVar));
                        z2 = z4;
                        break;
                    case 106:
                        if ((i2 & 1024) != 1024) {
                            this.p = new ArrayList();
                            i2 |= 1024;
                        }
                        this.p.add(hs4Var.g(xmr.p, z5cVar));
                        z2 = z4;
                        break;
                    case 242:
                        if ((this.d & 128) == 128) {
                            vmr vmrVar = this.r;
                            vmrVar.getClass();
                            cloneableR = vmr.i(vmrVar);
                        }
                        wkr wkrVar = cloneableR;
                        vmr vmrVar2 = (vmr) hs4Var.g(vmr.i, z5cVar);
                        this.r = vmrVar2;
                        if (wkrVar != 0) {
                            wkrVar.m(vmrVar2);
                            this.r = wkrVar.j();
                        }
                        this.d |= 128;
                        z2 = z4;
                        break;
                    case 248:
                        if ((i2 & 8192) != 8192) {
                            this.s = new ArrayList();
                            i2 |= 8192;
                        }
                        this.s.add(Integer.valueOf(hs4Var.k()));
                        z2 = z4;
                        break;
                    case 250:
                        i4 = 131072;
                        int iE2 = hs4Var.e(hs4Var.k());
                        if ((i2 & 8192) != 8192 && hs4Var.c() > 0) {
                            this.s = new ArrayList();
                            i2 |= 8192;
                        }
                        while (hs4Var.c() > 0) {
                            i = i3;
                            try {
                                try {
                                    this.s.add(Integer.valueOf(hs4Var.k()));
                                    i3 = i;
                                } catch (Throwable th) {
                                    th = th;
                                    if ((i2 & 32) == 32) {
                                        this.j = Collections.unmodifiableList(this.j);
                                    }
                                    if ((i2 & 2048) == 2048) {
                                        this.q = Collections.unmodifiableList(this.q);
                                    }
                                    if ((i2 & 256) == 256) {
                                        this.m = Collections.unmodifiableList(this.m);
                                    }
                                    if ((i2 & 512) == 512) {
                                        this.n = Collections.unmodifiableList(this.n);
                                    }
                                    if ((i2 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 65536) {
                                        this.v = Collections.unmodifiableList(this.v);
                                    }
                                    if ((i2 & 1024) == 1024) {
                                        this.p = Collections.unmodifiableList(this.p);
                                    }
                                    if ((i2 & 8192) == 8192) {
                                        this.s = Collections.unmodifiableList(this.s);
                                    }
                                    if ((i2 & i) == i) {
                                        this.u = Collections.unmodifiableList(this.u);
                                    }
                                    if ((i2 & i4) == i4) {
                                        this.w = Collections.unmodifiableList(this.w);
                                    }
                                    try {
                                        ps4VarK.l();
                                        break;
                                    } catch (IOException unused2) {
                                    } finally {
                                        this.c = zr3Var.c();
                                    }
                                    m();
                                    throw th;
                                }
                            } catch (InvalidProtocolBufferException e) {
                                e = e;
                                e.b = this;
                                throw e;
                            } catch (IOException e2) {
                                e = e2;
                                InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e.getMessage());
                                invalidProtocolBufferException.b = this;
                                throw invalidProtocolBufferException;
                            }
                        }
                        hs4Var.d(iE2);
                        z2 = z4;
                        break;
                    case 258:
                        if ((this.d & 256) == 256) {
                            llr llrVar = this.t;
                            llrVar.getClass();
                            cloneableR = llr.i(llrVar);
                        }
                        klr klrVar = cloneableR;
                        llr llrVar2 = (llr) hs4Var.g(llr.g, z5cVar);
                        this.t = llrVar2;
                        if (klrVar != 0) {
                            klrVar.n(llrVar2);
                            this.t = klrVar.j();
                        }
                        this.d |= 256;
                        z2 = z4;
                        break;
                    case 266:
                        if ((i2 & 32768) != 32768) {
                            this.u = new ArrayList();
                            i2 |= 32768;
                        }
                        this.u.add(hs4Var.g(hlr.i, z5cVar));
                        z2 = z4;
                        break;
                    case 274:
                        if ((i2 & 131072) != 131072) {
                            this.w = new ArrayList();
                            i2 |= 131072;
                        }
                        try {
                            try {
                                this.w.add(hs4Var.g(clr.i, z5cVar));
                                z2 = z4;
                            } catch (InvalidProtocolBufferException e3) {
                                e = e3;
                                e.b = this;
                                throw e;
                            } catch (IOException e4) {
                                e = e4;
                                InvalidProtocolBufferException invalidProtocolBufferException2 = new InvalidProtocolBufferException(e.getMessage());
                                invalidProtocolBufferException2.b = this;
                                throw invalidProtocolBufferException2;
                            } catch (Throwable th2) {
                                th = th2;
                                i = 32768;
                                if ((i2 & 32) == 32) {
                                    this.j = Collections.unmodifiableList(this.j);
                                }
                                if ((i2 & 2048) == 2048) {
                                    this.q = Collections.unmodifiableList(this.q);
                                }
                                if ((i2 & 256) == 256) {
                                    this.m = Collections.unmodifiableList(this.m);
                                }
                                if ((i2 & 512) == 512) {
                                    this.n = Collections.unmodifiableList(this.n);
                                }
                                if ((i2 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 65536) {
                                    this.v = Collections.unmodifiableList(this.v);
                                }
                                if ((i2 & 1024) == 1024) {
                                    this.p = Collections.unmodifiableList(this.p);
                                }
                                if ((i2 & 8192) == 8192) {
                                    this.s = Collections.unmodifiableList(this.s);
                                }
                                if ((i2 & i) == i) {
                                    this.u = Collections.unmodifiableList(this.u);
                                }
                                if ((i2 & i4) == i4) {
                                    this.w = Collections.unmodifiableList(this.w);
                                }
                                ps4VarK.l();
                                m();
                                throw th;
                            }
                        } catch (InvalidProtocolBufferException e5) {
                            e = e5;
                        } catch (IOException e6) {
                            e = e6;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        break;
                    default:
                        if (!n(hs4Var, ps4VarK, z5cVar, iN)) {
                            z3 = z4;
                        }
                        z2 = z4;
                        break;
                }
            } catch (InvalidProtocolBufferException e7) {
                e = e7;
            } catch (IOException e8) {
                e = e8;
            } catch (Throwable th4) {
                th = th4;
                i = 32768;
                i4 = 131072;
            }
        }
    }

    @Override // defpackage.r1l
    public final boolean a() {
        byte b = this.x;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.d;
        if ((i & 4) != 4) {
            this.x = (byte) 0;
            return false;
        }
        if ((i & 8) == 8 && !this.h.a()) {
            this.x = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            if (!((umr) this.j.get(i2)).a()) {
                this.x = (byte) 0;
                return false;
            }
        }
        if ((this.d & 32) == 32 && !this.k.a()) {
            this.x = (byte) 0;
            return false;
        }
        for (int i3 = 0; i3 < this.m.size(); i3++) {
            if (!((pmr) this.m.get(i3)).a()) {
                this.x = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.p.size(); i4++) {
            if (!((xmr) this.p.get(i4)).a()) {
                this.x = (byte) 0;
                return false;
            }
        }
        for (int i5 = 0; i5 < this.q.size(); i5++) {
            if (!((xmr) this.q.get(i5)).a()) {
                this.x = (byte) 0;
                return false;
            }
        }
        if ((this.d & 128) == 128 && !this.r.a()) {
            this.x = (byte) 0;
            return false;
        }
        if ((this.d & 256) == 256 && !this.t.a()) {
            this.x = (byte) 0;
            return false;
        }
        for (int i6 = 0; i6 < this.u.size(); i6++) {
            if (!((hlr) this.u.get(i6)).a()) {
                this.x = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.v.size(); i7++) {
            if (!((clr) this.v.get(i7)).a()) {
                this.x = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.w.size(); i8++) {
            if (!((clr) this.w.get(i8)).a()) {
                this.x = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.x = (byte) 1;
            return true;
        }
        this.x = (byte) 0;
        return false;
    }

    @Override // defpackage.r1l
    public final s4 b() {
        return z;
    }

    @Override // defpackage.s4
    public final int c() {
        List list;
        List list2;
        int i = this.y;
        if (i != -1) {
            return i;
        }
        int iB = (this.d & 2) == 2 ? ps4.b(1, this.f) : 0;
        if ((this.d & 4) == 4) {
            iB += ps4.b(2, this.g);
        }
        if ((this.d & 8) == 8) {
            iB += ps4.d(3, this.h);
        }
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            iB += ps4.d(4, (s4) this.j.get(i2));
        }
        if ((this.d & 32) == 32) {
            iB += ps4.d(5, this.k);
        }
        for (int i3 = 0; i3 < this.q.size(); i3++) {
            iB += ps4.d(6, (s4) this.q.get(i3));
        }
        if ((this.d & 16) == 16) {
            iB += ps4.b(7, this.i);
        }
        if ((this.d & 64) == 64) {
            iB += ps4.b(8, this.l);
        }
        if ((this.d & 1) == 1) {
            iB += ps4.b(9, this.e);
        }
        for (int i4 = 0; i4 < this.m.size(); i4++) {
            iB += ps4.d(10, (s4) this.m.get(i4));
        }
        int i5 = 0;
        int iC = 0;
        while (true) {
            int size = this.n.size();
            list = this.n;
            if (i5 >= size) {
                break;
            }
            iC += ps4.c(((Integer) list.get(i5)).intValue());
            i5++;
        }
        int iD = iB + iC;
        if (!list.isEmpty()) {
            iD = iD + 1 + ps4.c(iC);
        }
        this.o = iC;
        for (int i6 = 0; i6 < this.v.size(); i6++) {
            iD += ps4.d(12, (s4) this.v.get(i6));
        }
        for (int i7 = 0; i7 < this.p.size(); i7++) {
            iD += ps4.d(13, (s4) this.p.get(i7));
        }
        if ((this.d & 128) == 128) {
            iD += ps4.d(30, this.r);
        }
        int i8 = 0;
        int iC2 = 0;
        while (true) {
            int size2 = this.s.size();
            list2 = this.s;
            if (i8 >= size2) {
                break;
            }
            iC2 += ps4.c(((Integer) list2.get(i8)).intValue());
            i8++;
        }
        int size3 = (list2.size() * 2) + iD + iC2;
        if ((this.d & 256) == 256) {
            size3 += ps4.d(32, this.t);
        }
        for (int i9 = 0; i9 < this.u.size(); i9++) {
            size3 += ps4.d(33, (s4) this.u.get(i9));
        }
        for (int i10 = 0; i10 < this.w.size(); i10++) {
            size3 += ps4.d(34, (s4) this.w.get(i10));
        }
        int size4 = this.c.size() + j() + size3;
        this.y = size4;
        return size4;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return wlr.j();
    }

    @Override // defpackage.s4
    public final mhe e() {
        wlr wlrVarJ = wlr.j();
        wlrVarJ.k(this);
        return wlrVarJ;
    }

    @Override // defpackage.s4
    public final void f(ps4 ps4Var) throws IOException {
        c();
        k930 k930Var = new k930(this);
        if ((this.d & 2) == 2) {
            ps4Var.o(1, this.f);
        }
        if ((this.d & 4) == 4) {
            ps4Var.o(2, this.g);
        }
        if ((this.d & 8) == 8) {
            ps4Var.q(3, this.h);
        }
        for (int i = 0; i < this.j.size(); i++) {
            ps4Var.q(4, (s4) this.j.get(i));
        }
        if ((this.d & 32) == 32) {
            ps4Var.q(5, this.k);
        }
        for (int i2 = 0; i2 < this.q.size(); i2++) {
            ps4Var.q(6, (s4) this.q.get(i2));
        }
        if ((this.d & 16) == 16) {
            ps4Var.o(7, this.i);
        }
        if ((this.d & 64) == 64) {
            ps4Var.o(8, this.l);
        }
        if ((this.d & 1) == 1) {
            ps4Var.o(9, this.e);
        }
        for (int i3 = 0; i3 < this.m.size(); i3++) {
            ps4Var.q(10, (s4) this.m.get(i3));
        }
        if (this.n.size() > 0) {
            ps4Var.x(90);
            ps4Var.x(this.o);
        }
        for (int i4 = 0; i4 < this.n.size(); i4++) {
            ps4Var.p(((Integer) this.n.get(i4)).intValue());
        }
        for (int i5 = 0; i5 < this.v.size(); i5++) {
            ps4Var.q(12, (s4) this.v.get(i5));
        }
        for (int i6 = 0; i6 < this.p.size(); i6++) {
            ps4Var.q(13, (s4) this.p.get(i6));
        }
        if ((this.d & 128) == 128) {
            ps4Var.q(30, this.r);
        }
        for (int i7 = 0; i7 < this.s.size(); i7++) {
            ps4Var.o(31, ((Integer) this.s.get(i7)).intValue());
        }
        if ((this.d & 256) == 256) {
            ps4Var.q(32, this.t);
        }
        for (int i8 = 0; i8 < this.u.size(); i8++) {
            ps4Var.q(33, (s4) this.u.get(i8));
        }
        for (int i9 = 0; i9 < this.w.size(); i9++) {
            ps4Var.q(34, (s4) this.w.get(i9));
        }
        k930Var.A(19000, ps4Var);
        ps4Var.t(this.c);
    }

    public final void p() {
        this.e = 6;
        this.f = 6;
        this.g = 0;
        pmr pmrVar = pmr.v;
        this.h = pmrVar;
        this.i = 0;
        List list = Collections.EMPTY_LIST;
        this.j = list;
        this.k = pmrVar;
        this.l = 0;
        this.m = list;
        this.n = list;
        this.p = list;
        this.q = list;
        this.r = vmr.h;
        this.s = list;
        this.t = llr.f;
        this.u = list;
        this.v = list;
        this.w = list;
    }

    public xlr() {
        this.o = -1;
        this.x = (byte) -1;
        this.y = -1;
        this.c = as3.b;
    }

    public xlr(wlr wlrVar) {
        super(wlrVar);
        this.o = -1;
        this.x = (byte) -1;
        this.y = -1;
        this.c = wlrVar.b;
    }
}
