package defpackage;

import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dmr extends rhe {
    public List A;
    public llr B;
    public llr C;
    public int e;
    public int f;
    public int g;
    public int h;
    public pmr i;
    public int j;
    public List k;
    public pmr l;
    public int m;
    public List n;
    public List o;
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

    public static dmr j() {
        dmr dmrVar = new dmr();
        dmrVar.f = 518;
        dmrVar.g = 2054;
        pmr pmrVar = pmr.v;
        dmrVar.i = pmrVar;
        List list = Collections.EMPTY_LIST;
        dmrVar.k = list;
        dmrVar.l = pmrVar;
        dmrVar.n = list;
        dmrVar.o = list;
        dmrVar.p = list;
        dmrVar.q = xmr.o;
        dmrVar.t = list;
        dmrVar.u = list;
        dmrVar.v = list;
        dmrVar.w = list;
        dmrVar.x = list;
        dmrVar.y = list;
        dmrVar.z = list;
        dmrVar.A = list;
        llr llrVar = llr.f;
        dmrVar.B = llrVar;
        dmrVar.C = llrVar;
        return dmrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        emr emrVarI = i();
        if (emrVarI.a()) {
            return emrVarI;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        dmr dmrVarJ = j();
        dmrVarJ.k(i());
        return dmrVarJ;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        emr emrVar = null;
        try {
            try {
                emr.G.getClass();
                k(new emr(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                emr emrVar2 = (emr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    emrVar = emrVar2;
                    if (emrVar != null) {
                        k(emrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (emrVar != null) {
                k(emrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        k((emr) yheVar);
        return this;
    }

    public final emr i() {
        int i;
        emr emrVar = new emr(this);
        int i2 = this.e;
        int i3 = (i2 & 1) != 1 ? 0 : 1;
        emrVar.e = this.f;
        if ((i2 & 2) == 2) {
            i3 |= 2;
        }
        emrVar.f = this.g;
        if ((i2 & 4) == 4) {
            i3 |= 4;
        }
        emrVar.g = this.h;
        if ((i2 & 8) == 8) {
            i3 |= 8;
        }
        emrVar.h = this.i;
        if ((i2 & 16) == 16) {
            i3 |= 16;
        }
        emrVar.i = this.j;
        if ((i2 & 32) == 32) {
            this.k = Collections.unmodifiableList(this.k);
            i = this.e & (-33);
            this.e = i;
        } else {
            i = i2;
        }
        emrVar.j = this.k;
        if ((i2 & 64) == 64) {
            i3 |= 32;
        }
        emrVar.k = this.l;
        if ((i2 & 128) == 128) {
            i3 |= 64;
        }
        emrVar.l = this.m;
        if ((i & 256) == 256) {
            this.n = Collections.unmodifiableList(this.n);
            i = this.e & (-257);
            this.e = i;
        }
        emrVar.m = this.n;
        if ((i & 512) == 512) {
            this.o = Collections.unmodifiableList(this.o);
            i = this.e & (-513);
            this.e = i;
        }
        emrVar.n = this.o;
        if ((i & 1024) == 1024) {
            this.p = Collections.unmodifiableList(this.p);
            i = this.e & (-1025);
            this.e = i;
        }
        emrVar.p = this.p;
        if ((i2 & 2048) == 2048) {
            i3 |= 128;
        }
        emrVar.q = this.q;
        if ((i2 & 4096) == 4096) {
            i3 |= 256;
        }
        emrVar.r = this.r;
        if ((i2 & 8192) == 8192) {
            i3 |= 512;
        }
        emrVar.s = this.s;
        if ((i & 16384) == 16384) {
            this.t = Collections.unmodifiableList(this.t);
            i = this.e & (-16385);
            this.e = i;
        }
        emrVar.t = this.t;
        if ((i & 32768) == 32768) {
            this.u = Collections.unmodifiableList(this.u);
            i = this.e & (-32769);
            this.e = i;
        }
        emrVar.u = this.u;
        if ((i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 65536) {
            this.v = Collections.unmodifiableList(this.v);
            i = this.e & (-65537);
            this.e = i;
        }
        emrVar.v = this.v;
        if ((i & 131072) == 131072) {
            this.w = Collections.unmodifiableList(this.w);
            i = this.e & (-131073);
            this.e = i;
        }
        emrVar.w = this.w;
        if ((i & 262144) == 262144) {
            this.x = Collections.unmodifiableList(this.x);
            i = this.e & (-262145);
            this.e = i;
        }
        emrVar.x = this.x;
        if ((i & 524288) == 524288) {
            this.y = Collections.unmodifiableList(this.y);
            i = this.e & (-524289);
            this.e = i;
        }
        emrVar.y = this.y;
        if ((i & ByteChannelKt.CHANNEL_MAX_SIZE) == 1048576) {
            this.z = Collections.unmodifiableList(this.z);
            i = this.e & (-1048577);
            this.e = i;
        }
        emrVar.z = this.z;
        if ((i & 2097152) == 2097152) {
            this.A = Collections.unmodifiableList(this.A);
            this.e &= -2097153;
        }
        emrVar.A = this.A;
        if ((i2 & 4194304) == 4194304) {
            i3 |= 1024;
        }
        emrVar.B = this.B;
        if ((i2 & 8388608) == 8388608) {
            i3 |= 2048;
        }
        emrVar.C = this.C;
        emrVar.d = i3;
        return emrVar;
    }

    public final void k(emr emrVar) {
        llr llrVar;
        llr llrVar2;
        xmr xmrVar;
        pmr pmrVar;
        pmr pmrVar2;
        if (emrVar == emr.F) {
            return;
        }
        int i = emrVar.d;
        if ((i & 1) == 1) {
            int i2 = emrVar.e;
            this.e = 1 | this.e;
            this.f = i2;
        }
        if ((i & 2) == 2) {
            int i3 = emrVar.f;
            this.e = 2 | this.e;
            this.g = i3;
        }
        if ((i & 4) == 4) {
            int i4 = emrVar.g;
            this.e = 4 | this.e;
            this.h = i4;
        }
        if ((i & 8) == 8) {
            pmr pmrVar3 = emrVar.h;
            if ((this.e & 8) != 8 || (pmrVar2 = this.i) == pmr.v) {
                this.i = pmrVar3;
            } else {
                omr omrVarR = pmr.r(pmrVar2);
                omrVarR.k(pmrVar3);
                this.i = omrVarR.j();
            }
            this.e |= 8;
        }
        if ((emrVar.d & 16) == 16) {
            int i5 = emrVar.i;
            this.e = 16 | this.e;
            this.j = i5;
        }
        if (!emrVar.j.isEmpty()) {
            if (this.k.isEmpty()) {
                this.k = emrVar.j;
                this.e &= -33;
            } else {
                if ((this.e & 32) != 32) {
                    this.k = new ArrayList(this.k);
                    this.e |= 32;
                }
                this.k.addAll(emrVar.j);
            }
        }
        if ((emrVar.d & 32) == 32) {
            pmr pmrVar4 = emrVar.k;
            if ((this.e & 64) != 64 || (pmrVar = this.l) == pmr.v) {
                this.l = pmrVar4;
            } else {
                omr omrVarR2 = pmr.r(pmrVar);
                omrVarR2.k(pmrVar4);
                this.l = omrVarR2.j();
            }
            this.e |= 64;
        }
        if ((emrVar.d & 64) == 64) {
            int i6 = emrVar.l;
            this.e |= 128;
            this.m = i6;
        }
        if (!emrVar.m.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = emrVar.m;
                this.e &= -257;
            } else {
                if ((this.e & 256) != 256) {
                    this.n = new ArrayList(this.n);
                    this.e |= 256;
                }
                this.n.addAll(emrVar.m);
            }
        }
        if (!emrVar.n.isEmpty()) {
            if (this.o.isEmpty()) {
                this.o = emrVar.n;
                this.e &= -513;
            } else {
                if ((this.e & 512) != 512) {
                    this.o = new ArrayList(this.o);
                    this.e |= 512;
                }
                this.o.addAll(emrVar.n);
            }
        }
        if (!emrVar.p.isEmpty()) {
            if (this.p.isEmpty()) {
                this.p = emrVar.p;
                this.e &= -1025;
            } else {
                if ((this.e & 1024) != 1024) {
                    this.p = new ArrayList(this.p);
                    this.e |= 1024;
                }
                this.p.addAll(emrVar.p);
            }
        }
        if ((emrVar.d & 128) == 128) {
            xmr xmrVar2 = emrVar.q;
            if ((this.e & 2048) != 2048 || (xmrVar = this.q) == xmr.o) {
                this.q = xmrVar2;
            } else {
                wmr wmrVarH = wmr.h();
                wmrVarH.j(xmrVar);
                wmrVarH.j(xmrVar2);
                this.q = wmrVarH.i();
            }
            this.e |= 2048;
        }
        int i7 = emrVar.d;
        if ((i7 & 256) == 256) {
            int i8 = emrVar.r;
            this.e |= 4096;
            this.r = i8;
        }
        if ((i7 & 512) == 512) {
            int i9 = emrVar.s;
            this.e |= 8192;
            this.s = i9;
        }
        if (!emrVar.t.isEmpty()) {
            if (this.t.isEmpty()) {
                this.t = emrVar.t;
                this.e &= -16385;
            } else {
                if ((this.e & 16384) != 16384) {
                    this.t = new ArrayList(this.t);
                    this.e |= 16384;
                }
                this.t.addAll(emrVar.t);
            }
        }
        if (!emrVar.u.isEmpty()) {
            if (this.u.isEmpty()) {
                this.u = emrVar.u;
                this.e &= -32769;
            } else {
                if ((this.e & 32768) != 32768) {
                    this.u = new ArrayList(this.u);
                    this.e |= 32768;
                }
                this.u.addAll(emrVar.u);
            }
        }
        if (!emrVar.v.isEmpty()) {
            if (this.v.isEmpty()) {
                this.v = emrVar.v;
                this.e &= -65537;
            } else {
                if ((this.e & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 65536) {
                    this.v = new ArrayList(this.v);
                    this.e |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                this.v.addAll(emrVar.v);
            }
        }
        if (!emrVar.w.isEmpty()) {
            if (this.w.isEmpty()) {
                this.w = emrVar.w;
                this.e &= -131073;
            } else {
                if ((this.e & 131072) != 131072) {
                    this.w = new ArrayList(this.w);
                    this.e |= 131072;
                }
                this.w.addAll(emrVar.w);
            }
        }
        if (!emrVar.x.isEmpty()) {
            if (this.x.isEmpty()) {
                this.x = emrVar.x;
                this.e &= -262145;
            } else {
                if ((this.e & 262144) != 262144) {
                    this.x = new ArrayList(this.x);
                    this.e |= 262144;
                }
                this.x.addAll(emrVar.x);
            }
        }
        if (!emrVar.y.isEmpty()) {
            if (this.y.isEmpty()) {
                this.y = emrVar.y;
                this.e &= -524289;
            } else {
                if ((this.e & 524288) != 524288) {
                    this.y = new ArrayList(this.y);
                    this.e |= 524288;
                }
                this.y.addAll(emrVar.y);
            }
        }
        if (!emrVar.z.isEmpty()) {
            if (this.z.isEmpty()) {
                this.z = emrVar.z;
                this.e &= -1048577;
            } else {
                if ((this.e & ByteChannelKt.CHANNEL_MAX_SIZE) != 1048576) {
                    this.z = new ArrayList(this.z);
                    this.e |= ByteChannelKt.CHANNEL_MAX_SIZE;
                }
                this.z.addAll(emrVar.z);
            }
        }
        if (!emrVar.A.isEmpty()) {
            if (this.A.isEmpty()) {
                this.A = emrVar.A;
                this.e &= -2097153;
            } else {
                if ((this.e & 2097152) != 2097152) {
                    this.A = new ArrayList(this.A);
                    this.e |= 2097152;
                }
                this.A.addAll(emrVar.A);
            }
        }
        if ((emrVar.d & 1024) == 1024) {
            llr llrVar3 = emrVar.B;
            if ((this.e & 4194304) != 4194304 || (llrVar2 = this.B) == llr.f) {
                this.B = llrVar3;
            } else {
                klr klrVarI = llr.i(llrVar2);
                klrVarI.n(llrVar3);
                this.B = klrVarI.j();
            }
            this.e |= 4194304;
        }
        if ((emrVar.d & 2048) == 2048) {
            llr llrVar4 = emrVar.C;
            if ((this.e & 8388608) != 8388608 || (llrVar = this.C) == llr.f) {
                this.C = llrVar4;
            } else {
                klr klrVarI2 = llr.i(llrVar);
                klrVarI2.n(llrVar4);
                this.C = klrVarI2.j();
            }
            this.e |= 8388608;
        }
        g(emrVar);
        this.b = this.b.f(emrVar.c);
    }
}
