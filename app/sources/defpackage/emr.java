package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class emr extends she {
    public static final emr F;
    public static final bdh G = new bdh((byte) 15);
    public List A;
    public llr B;
    public llr C;
    public byte D;
    public int E;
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
    public xmr q;
    public int r;
    public int s;
    public List t;
    public List u;
    public List v;
    public List w;
    public List x;
    public List y;
    public List z;

    static {
        emr emrVar = new emr();
        F = emrVar;
        emrVar.p();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0042  */
    /* JADX WARN: Multi-variable type inference failed */
    public emr(hs4 hs4Var, z5c z5cVar) throws Throwable {
        wmr wmrVarH;
        this.o = -1;
        this.D = (byte) -1;
        this.E = -1;
        p();
        zr3 zr3VarR = as3.r();
        boolean z = true;
        ps4 ps4VarK = ps4.k(zr3VarR, 1);
        boolean z2 = false;
        int i = 0;
        while (true) {
            boolean z3 = z;
            if (z2) {
                if ((i & 32) == 32) {
                    this.j = Collections.unmodifiableList(this.j);
                }
                if ((i & 256) == 256) {
                    this.m = Collections.unmodifiableList(this.m);
                }
                if ((i & 512) == 512) {
                    this.n = Collections.unmodifiableList(this.n);
                }
                if ((i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 65536) {
                    this.v = Collections.unmodifiableList(this.v);
                }
                if ((i & 131072) == 131072) {
                    this.w = Collections.unmodifiableList(this.w);
                }
                if ((i & 262144) == 262144) {
                    this.x = Collections.unmodifiableList(this.x);
                }
                if ((i & 1024) == 1024) {
                    this.p = Collections.unmodifiableList(this.p);
                }
                if ((i & 16384) == 16384) {
                    this.t = Collections.unmodifiableList(this.t);
                }
                if ((i & 32768) == 32768) {
                    this.u = Collections.unmodifiableList(this.u);
                }
                if ((i & 524288) == 524288) {
                    this.y = Collections.unmodifiableList(this.y);
                }
                if ((i & ByteChannelKt.CHANNEL_MAX_SIZE) == 1048576) {
                    this.z = Collections.unmodifiableList(this.z);
                }
                if ((i & 2097152) == 2097152) {
                    this.A = Collections.unmodifiableList(this.A);
                }
                try {
                    ps4VarK.i();
                } catch (IOException unused) {
                } finally {
                    this.c = zr3VarR.c();
                }
                m();
                return;
            }
            try {
                try {
                    int iN = hs4Var.n();
                    Cloneable cloneableI = null;
                    switch (iN) {
                        case 0:
                            z2 = z3;
                            z = z3;
                            break;
                        case 8:
                            this.d |= 2;
                            this.f = hs4Var.k();
                            z = z3;
                            break;
                        case 16:
                            this.d |= 4;
                            this.g = hs4Var.k();
                            z = z3;
                            break;
                        case ct10.CITYID_FIELD_NUMBER /* 26 */:
                            if ((this.d & 8) == 8) {
                                pmr pmrVar = this.h;
                                pmrVar.getClass();
                                cloneableI = pmr.r(pmrVar);
                            }
                            omr omrVar = cloneableI;
                            pmr pmrVar2 = (pmr) hs4Var.g(pmr.w, z5cVar);
                            this.h = pmrVar2;
                            if (omrVar != 0) {
                                omrVar.k(pmrVar2);
                                this.h = omrVar.j();
                            }
                            this.d |= 8;
                            z = z3;
                            break;
                        case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                            if ((i & 32) != 32) {
                                this.j = new ArrayList();
                                i |= 32;
                            }
                            this.j.add(hs4Var.g(umr.p, z5cVar));
                            z = z3;
                            break;
                        case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                            if ((this.d & 32) == 32) {
                                pmr pmrVar3 = this.k;
                                pmrVar3.getClass();
                                cloneableI = pmr.r(pmrVar3);
                            }
                            omr omrVar2 = cloneableI;
                            pmr pmrVar4 = (pmr) hs4Var.g(pmr.w, z5cVar);
                            this.k = pmrVar4;
                            if (omrVar2 != 0) {
                                omrVar2.k(pmrVar4);
                                this.k = omrVar2.j();
                            }
                            this.d |= 32;
                            z = z3;
                            break;
                        case 50:
                            if ((this.d & 128) == 128) {
                                xmr xmrVar = this.q;
                                xmrVar.getClass();
                                wmrVarH = wmr.h();
                                wmrVarH.j(xmrVar);
                            } else {
                                wmrVarH = null;
                            }
                            xmr xmrVar2 = (xmr) hs4Var.g(xmr.p, z5cVar);
                            this.q = xmrVar2;
                            if (wmrVarH != null) {
                                wmrVarH.j(xmrVar2);
                                this.q = wmrVarH.i();
                            }
                            this.d |= 128;
                            z = z3;
                            break;
                        case SyslogConstants.LOG_NEWS /* 56 */:
                            this.d |= 256;
                            this.r = hs4Var.k();
                            z = z3;
                            break;
                        case 64:
                            this.d |= 512;
                            this.s = hs4Var.k();
                            z = z3;
                            break;
                        case SyslogConstants.LOG_CRON /* 72 */:
                            this.d |= 16;
                            this.i = hs4Var.k();
                            z = z3;
                            break;
                        case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                            this.d |= 64;
                            this.l = hs4Var.k();
                            z = z3;
                            break;
                        case SyslogConstants.LOG_FTP /* 88 */:
                            this.d |= 1;
                            this.e = hs4Var.k();
                            z = z3;
                            break;
                        case 98:
                            if ((i & 256) != 256) {
                                this.m = new ArrayList();
                                i |= 256;
                            }
                            this.m.add(hs4Var.g(pmr.w, z5cVar));
                            z = z3;
                            break;
                        case SyslogConstants.LOG_AUDIT /* 104 */:
                            if ((i & 512) != 512) {
                                this.n = new ArrayList();
                                i |= 512;
                            }
                            this.n.add(Integer.valueOf(hs4Var.k()));
                            z = z3;
                            break;
                        case 106:
                            int iE = hs4Var.e(hs4Var.k());
                            if ((i & 512) != 512 && hs4Var.c() > 0) {
                                this.n = new ArrayList();
                                i |= 512;
                            }
                            while (hs4Var.c() > 0) {
                                this.n.add(Integer.valueOf(hs4Var.k()));
                            }
                            hs4Var.d(iE);
                            z = z3;
                            break;
                        case 114:
                            if ((i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 65536) {
                                this.v = new ArrayList();
                                i |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            this.v.add(hs4Var.g(clr.i, z5cVar));
                            z = z3;
                            break;
                        case 122:
                            if ((i & 131072) != 131072) {
                                this.w = new ArrayList();
                                i |= 131072;
                            }
                            this.w.add(hs4Var.g(clr.i, z5cVar));
                            z = z3;
                            break;
                        case 130:
                            if ((i & 262144) != 262144) {
                                this.x = new ArrayList();
                                i |= 262144;
                            }
                            this.x.add(hs4Var.g(clr.i, z5cVar));
                            z = z3;
                            break;
                        case 138:
                            if ((i & 1024) != 1024) {
                                this.p = new ArrayList();
                                i |= 1024;
                            }
                            this.p.add(hs4Var.g(xmr.p, z5cVar));
                            z = z3;
                            break;
                        case 248:
                            if ((i & 16384) != 16384) {
                                this.t = new ArrayList();
                                i |= 16384;
                            }
                            this.t.add(Integer.valueOf(hs4Var.k()));
                            z = z3;
                            break;
                        case 250:
                            int iE2 = hs4Var.e(hs4Var.k());
                            if ((i & 16384) != 16384 && hs4Var.c() > 0) {
                                this.t = new ArrayList();
                                i |= 16384;
                            }
                            while (hs4Var.c() > 0) {
                                this.t.add(Integer.valueOf(hs4Var.k()));
                            }
                            hs4Var.d(iE2);
                            z = z3;
                            break;
                        case 258:
                            if ((i & 32768) != 32768) {
                                this.u = new ArrayList();
                                i |= 32768;
                            }
                            this.u.add(hs4Var.g(hlr.i, z5cVar));
                            z = z3;
                            break;
                        case 266:
                            if ((i & 524288) != 524288) {
                                this.y = new ArrayList();
                                i |= 524288;
                            }
                            this.y.add(hs4Var.g(clr.i, z5cVar));
                            z = z3;
                            break;
                        case 274:
                            if ((i & ByteChannelKt.CHANNEL_MAX_SIZE) != 1048576) {
                                this.z = new ArrayList();
                                i |= ByteChannelKt.CHANNEL_MAX_SIZE;
                            }
                            this.z.add(hs4Var.g(clr.i, z5cVar));
                            z = z3;
                            break;
                        case 282:
                            if ((i & 2097152) != 2097152) {
                                this.A = new ArrayList();
                                i |= 2097152;
                            }
                            this.A.add(hs4Var.g(clr.i, z5cVar));
                            z = z3;
                            break;
                        case 322:
                            if ((this.d & 1024) == 1024) {
                                llr llrVar = this.B;
                                llrVar.getClass();
                                cloneableI = llr.i(llrVar);
                            }
                            klr klrVar = cloneableI;
                            llr llrVar2 = (llr) hs4Var.g(llr.g, z5cVar);
                            this.B = llrVar2;
                            if (klrVar != 0) {
                                klrVar.n(llrVar2);
                                this.B = klrVar.j();
                            }
                            this.d |= 1024;
                            z = z3;
                            break;
                        case 330:
                            try {
                                if ((this.d & 2048) == 2048) {
                                    llr llrVar3 = this.C;
                                    llrVar3.getClass();
                                    cloneableI = llr.i(llrVar3);
                                }
                                klr klrVar2 = cloneableI;
                                llr llrVar4 = (llr) hs4Var.g(llr.g, z5cVar);
                                this.C = llrVar4;
                                if (klrVar2 != 0) {
                                    klrVar2.n(llrVar4);
                                    this.C = klrVar2.j();
                                }
                                this.d |= 2048;
                                z = z3;
                            } catch (InvalidProtocolBufferException e) {
                                e = e;
                                e.b = this;
                                throw e;
                            } catch (IOException e2) {
                                e = e2;
                                InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e.getMessage());
                                invalidProtocolBufferException.b = this;
                                throw invalidProtocolBufferException;
                            } catch (Throwable th) {
                                th = th;
                                if ((i & 32) == 32) {
                                    this.j = Collections.unmodifiableList(this.j);
                                }
                                if ((i & 256) == 256) {
                                    this.m = Collections.unmodifiableList(this.m);
                                }
                                if ((i & 512) == 512) {
                                    this.n = Collections.unmodifiableList(this.n);
                                }
                                if ((i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 65536) {
                                    this.v = Collections.unmodifiableList(this.v);
                                }
                                if ((i & 131072) == 131072) {
                                    this.w = Collections.unmodifiableList(this.w);
                                }
                                if ((i & 262144) == 262144) {
                                    this.x = Collections.unmodifiableList(this.x);
                                }
                                if ((i & 1024) == 1024) {
                                    this.p = Collections.unmodifiableList(this.p);
                                }
                                if ((i & 16384) == 16384) {
                                    this.t = Collections.unmodifiableList(this.t);
                                }
                                if ((i & 32768) == 32768) {
                                    this.u = Collections.unmodifiableList(this.u);
                                }
                                if ((i & 524288) == 524288) {
                                    this.y = Collections.unmodifiableList(this.y);
                                }
                                if ((i & ByteChannelKt.CHANNEL_MAX_SIZE) == 1048576) {
                                    this.z = Collections.unmodifiableList(this.z);
                                }
                                if ((i & 2097152) == 2097152) {
                                    this.A = Collections.unmodifiableList(this.A);
                                }
                                try {
                                    ps4VarK.i();
                                    break;
                                } catch (IOException unused2) {
                                } finally {
                                    this.c = zr3VarR.c();
                                }
                                m();
                                throw th;
                            }
                            break;
                        default:
                            if (!n(hs4Var, ps4VarK, z5cVar, iN)) {
                                z2 = z3;
                            }
                            z = z3;
                            break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (InvalidProtocolBufferException e3) {
                e = e3;
            } catch (IOException e4) {
                e = e4;
            }
        }
    }

    @Override // defpackage.r1l
    public final boolean a() {
        byte b = this.D;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.d;
        if ((i & 4) != 4) {
            this.D = (byte) 0;
            return false;
        }
        if ((i & 8) == 8 && !this.h.a()) {
            this.D = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            if (!((umr) this.j.get(i2)).a()) {
                this.D = (byte) 0;
                return false;
            }
        }
        if ((this.d & 32) == 32 && !this.k.a()) {
            this.D = (byte) 0;
            return false;
        }
        for (int i3 = 0; i3 < this.m.size(); i3++) {
            if (!((pmr) this.m.get(i3)).a()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.p.size(); i4++) {
            if (!((xmr) this.p.get(i4)).a()) {
                this.D = (byte) 0;
                return false;
            }
        }
        if ((this.d & 128) == 128 && !this.q.a()) {
            this.D = (byte) 0;
            return false;
        }
        for (int i5 = 0; i5 < this.u.size(); i5++) {
            if (!((hlr) this.u.get(i5)).a()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i6 = 0; i6 < this.v.size(); i6++) {
            if (!((clr) this.v.get(i6)).a()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.w.size(); i7++) {
            if (!((clr) this.w.get(i7)).a()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.x.size(); i8++) {
            if (!((clr) this.x.get(i8)).a()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i9 = 0; i9 < this.y.size(); i9++) {
            if (!((clr) this.y.get(i9)).a()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i10 = 0; i10 < this.z.size(); i10++) {
            if (!((clr) this.z.get(i10)).a()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.A.size(); i11++) {
            if (!((clr) this.A.get(i11)).a()) {
                this.D = (byte) 0;
                return false;
            }
        }
        if ((this.d & 1024) == 1024 && !this.B.a()) {
            this.D = (byte) 0;
            return false;
        }
        if ((this.d & 2048) == 2048 && !this.C.a()) {
            this.D = (byte) 0;
            return false;
        }
        if (i()) {
            this.D = (byte) 1;
            return true;
        }
        this.D = (byte) 0;
        return false;
    }

    @Override // defpackage.r1l
    public final s4 b() {
        return F;
    }

    @Override // defpackage.s4
    public final int c() {
        List list;
        List list2;
        int i = this.E;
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
        if ((this.d & 128) == 128) {
            iB += ps4.d(6, this.q);
        }
        if ((this.d & 256) == 256) {
            iB += ps4.b(7, this.r);
        }
        if ((this.d & 512) == 512) {
            iB += ps4.b(8, this.s);
        }
        if ((this.d & 16) == 16) {
            iB += ps4.b(9, this.i);
        }
        if ((this.d & 64) == 64) {
            iB += ps4.b(10, this.l);
        }
        if ((this.d & 1) == 1) {
            iB += ps4.b(11, this.e);
        }
        for (int i3 = 0; i3 < this.m.size(); i3++) {
            iB += ps4.d(12, (s4) this.m.get(i3));
        }
        int i4 = 0;
        int iC = 0;
        while (true) {
            int size = this.n.size();
            list = this.n;
            if (i4 >= size) {
                break;
            }
            iC += ps4.c(((Integer) list.get(i4)).intValue());
            i4++;
        }
        int iD = iB + iC;
        if (!list.isEmpty()) {
            iD = iD + 1 + ps4.c(iC);
        }
        this.o = iC;
        for (int i5 = 0; i5 < this.v.size(); i5++) {
            iD += ps4.d(14, (s4) this.v.get(i5));
        }
        for (int i6 = 0; i6 < this.w.size(); i6++) {
            iD += ps4.d(15, (s4) this.w.get(i6));
        }
        for (int i7 = 0; i7 < this.x.size(); i7++) {
            iD += ps4.d(16, (s4) this.x.get(i7));
        }
        for (int i8 = 0; i8 < this.p.size(); i8++) {
            iD += ps4.d(17, (s4) this.p.get(i8));
        }
        int i9 = 0;
        int iC2 = 0;
        while (true) {
            int size2 = this.t.size();
            list2 = this.t;
            if (i9 >= size2) {
                break;
            }
            iC2 += ps4.c(((Integer) list2.get(i9)).intValue());
            i9++;
        }
        int size3 = (list2.size() * 2) + iD + iC2;
        for (int i10 = 0; i10 < this.u.size(); i10++) {
            size3 += ps4.d(32, (s4) this.u.get(i10));
        }
        for (int i11 = 0; i11 < this.y.size(); i11++) {
            size3 += ps4.d(33, (s4) this.y.get(i11));
        }
        for (int i12 = 0; i12 < this.z.size(); i12++) {
            size3 += ps4.d(34, (s4) this.z.get(i12));
        }
        for (int i13 = 0; i13 < this.A.size(); i13++) {
            size3 += ps4.d(35, (s4) this.A.get(i13));
        }
        if ((this.d & 1024) == 1024) {
            size3 += ps4.d(40, this.B);
        }
        if ((this.d & 2048) == 2048) {
            size3 += ps4.d(41, this.C);
        }
        int size4 = this.c.size() + j() + size3;
        this.E = size4;
        return size4;
    }

    @Override // defpackage.s4
    public final mhe d() {
        return dmr.j();
    }

    @Override // defpackage.s4
    public final mhe e() {
        dmr dmrVarJ = dmr.j();
        dmrVarJ.k(this);
        return dmrVarJ;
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
        if ((this.d & 128) == 128) {
            ps4Var.q(6, this.q);
        }
        if ((this.d & 256) == 256) {
            ps4Var.o(7, this.r);
        }
        if ((this.d & 512) == 512) {
            ps4Var.o(8, this.s);
        }
        if ((this.d & 16) == 16) {
            ps4Var.o(9, this.i);
        }
        if ((this.d & 64) == 64) {
            ps4Var.o(10, this.l);
        }
        if ((this.d & 1) == 1) {
            ps4Var.o(11, this.e);
        }
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            ps4Var.q(12, (s4) this.m.get(i2));
        }
        if (this.n.size() > 0) {
            ps4Var.x(106);
            ps4Var.x(this.o);
        }
        for (int i3 = 0; i3 < this.n.size(); i3++) {
            ps4Var.p(((Integer) this.n.get(i3)).intValue());
        }
        for (int i4 = 0; i4 < this.v.size(); i4++) {
            ps4Var.q(14, (s4) this.v.get(i4));
        }
        for (int i5 = 0; i5 < this.w.size(); i5++) {
            ps4Var.q(15, (s4) this.w.get(i5));
        }
        for (int i6 = 0; i6 < this.x.size(); i6++) {
            ps4Var.q(16, (s4) this.x.get(i6));
        }
        for (int i7 = 0; i7 < this.p.size(); i7++) {
            ps4Var.q(17, (s4) this.p.get(i7));
        }
        for (int i8 = 0; i8 < this.t.size(); i8++) {
            ps4Var.o(31, ((Integer) this.t.get(i8)).intValue());
        }
        for (int i9 = 0; i9 < this.u.size(); i9++) {
            ps4Var.q(32, (s4) this.u.get(i9));
        }
        for (int i10 = 0; i10 < this.y.size(); i10++) {
            ps4Var.q(33, (s4) this.y.get(i10));
        }
        for (int i11 = 0; i11 < this.z.size(); i11++) {
            ps4Var.q(34, (s4) this.z.get(i11));
        }
        for (int i12 = 0; i12 < this.A.size(); i12++) {
            ps4Var.q(35, (s4) this.A.get(i12));
        }
        if ((this.d & 1024) == 1024) {
            ps4Var.q(40, this.B);
        }
        if ((this.d & 2048) == 2048) {
            ps4Var.q(41, this.C);
        }
        k930Var.A(19000, ps4Var);
        ps4Var.t(this.c);
    }

    public final void p() {
        this.e = 518;
        this.f = 2054;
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
        this.q = xmr.o;
        this.r = 0;
        this.s = 0;
        this.t = list;
        this.u = list;
        this.v = list;
        this.w = list;
        this.x = list;
        this.y = list;
        this.z = list;
        this.A = list;
        llr llrVar = llr.f;
        this.B = llrVar;
        this.C = llrVar;
    }

    public emr() {
        this.o = -1;
        this.D = (byte) -1;
        this.E = -1;
        this.c = as3.b;
    }

    public emr(dmr dmrVar) {
        super(dmrVar);
        this.o = -1;
        this.D = (byte) -1;
        this.E = -1;
        this.c = dmrVar.b;
    }
}
