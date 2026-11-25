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
public final class dlr extends rhe {
    public cnr A;
    public List B;
    public int e;
    public int f;
    public int g;
    public int h;
    public List i;
    public List j;
    public List k;
    public List l;
    public List m;
    public List n;
    public List o;
    public List p;
    public List q;
    public List r;
    public List s;
    public List t;
    public int u;
    public pmr v;
    public int w;
    public List x;
    public vmr y;
    public List z;

    public static dlr j() {
        dlr dlrVar = new dlr();
        dlrVar.f = 6;
        List list = Collections.EMPTY_LIST;
        dlrVar.i = list;
        dlrVar.j = list;
        dlrVar.k = list;
        dlrVar.l = list;
        dlrVar.m = list;
        dlrVar.n = list;
        dlrVar.o = list;
        dlrVar.p = list;
        dlrVar.q = list;
        dlrVar.r = list;
        dlrVar.s = list;
        dlrVar.t = list;
        dlrVar.v = pmr.v;
        dlrVar.x = list;
        dlrVar.y = vmr.h;
        dlrVar.z = list;
        dlrVar.A = cnr.f;
        dlrVar.B = list;
        return dlrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        flr flrVarI = i();
        if (flrVarI.a()) {
            return flrVarI;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        dlr dlrVarJ = j();
        dlrVarJ.k(i());
        return dlrVarJ;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        flr flrVar = null;
        try {
            try {
                flr.I.getClass();
                k(new flr(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                flr flrVar2 = (flr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    flrVar = flrVar2;
                    if (flrVar != null) {
                        k(flrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (flrVar != null) {
                k(flrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        k((flr) yheVar);
        return this;
    }

    public final flr i() {
        int i;
        flr flrVar = new flr(this);
        int i2 = this.e;
        int i3 = (i2 & 1) != 1 ? 0 : 1;
        flrVar.e = this.f;
        if ((i2 & 2) == 2) {
            i3 |= 2;
        }
        flrVar.f = this.g;
        if ((i2 & 4) == 4) {
            i3 |= 4;
        }
        flrVar.g = this.h;
        if ((i2 & 8) == 8) {
            this.i = Collections.unmodifiableList(this.i);
            i = this.e & (-9);
            this.e = i;
        } else {
            i = i2;
        }
        flrVar.h = this.i;
        if ((i & 16) == 16) {
            this.j = Collections.unmodifiableList(this.j);
            i = this.e & (-17);
            this.e = i;
        }
        flrVar.i = this.j;
        if ((i & 32) == 32) {
            this.k = Collections.unmodifiableList(this.k);
            i = this.e & (-33);
            this.e = i;
        }
        flrVar.j = this.k;
        if ((i & 64) == 64) {
            this.l = Collections.unmodifiableList(this.l);
            i = this.e & (-65);
            this.e = i;
        }
        flrVar.l = this.l;
        if ((i & 128) == 128) {
            this.m = Collections.unmodifiableList(this.m);
            i = this.e & (-129);
            this.e = i;
        }
        flrVar.n = this.m;
        if ((i & 256) == 256) {
            this.n = Collections.unmodifiableList(this.n);
            i = this.e & (-257);
            this.e = i;
        }
        flrVar.o = this.n;
        if ((i & 512) == 512) {
            this.o = Collections.unmodifiableList(this.o);
            i = this.e & (-513);
            this.e = i;
        }
        flrVar.q = this.o;
        if ((i & 1024) == 1024) {
            this.p = Collections.unmodifiableList(this.p);
            i = this.e & (-1025);
            this.e = i;
        }
        flrVar.r = this.p;
        if ((i & 2048) == 2048) {
            this.q = Collections.unmodifiableList(this.q);
            i = this.e & (-2049);
            this.e = i;
        }
        flrVar.s = this.q;
        if ((i & 4096) == 4096) {
            this.r = Collections.unmodifiableList(this.r);
            i = this.e & (-4097);
            this.e = i;
        }
        flrVar.t = this.r;
        if ((i & 8192) == 8192) {
            this.s = Collections.unmodifiableList(this.s);
            i = this.e & (-8193);
            this.e = i;
        }
        flrVar.u = this.s;
        if ((i & 16384) == 16384) {
            this.t = Collections.unmodifiableList(this.t);
            i = this.e & (-16385);
            this.e = i;
        }
        flrVar.v = this.t;
        if ((i2 & 32768) == 32768) {
            i3 |= 8;
        }
        flrVar.x = this.u;
        if ((i2 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 65536) {
            i3 |= 16;
        }
        flrVar.y = this.v;
        if ((i2 & 131072) == 131072) {
            i3 |= 32;
        }
        flrVar.z = this.w;
        if ((i & 262144) == 262144) {
            this.x = Collections.unmodifiableList(this.x);
            i = this.e & (-262145);
            this.e = i;
        }
        flrVar.A = this.x;
        if ((i2 & 524288) == 524288) {
            i3 |= 64;
        }
        flrVar.B = this.y;
        if ((i & ByteChannelKt.CHANNEL_MAX_SIZE) == 1048576) {
            this.z = Collections.unmodifiableList(this.z);
            i = this.e & (-1048577);
            this.e = i;
        }
        flrVar.C = this.z;
        if ((i2 & 2097152) == 2097152) {
            i3 |= 128;
        }
        flrVar.D = this.A;
        if ((i & 4194304) == 4194304) {
            this.B = Collections.unmodifiableList(this.B);
            this.e &= -4194305;
        }
        flrVar.E = this.B;
        flrVar.d = i3;
        return flrVar;
    }

    public final void k(flr flrVar) {
        cnr cnrVar;
        vmr vmrVar;
        pmr pmrVar;
        if (flrVar == flr.H) {
            return;
        }
        int i = flrVar.d;
        if ((i & 1) == 1) {
            int i2 = flrVar.e;
            this.e = 1 | this.e;
            this.f = i2;
        }
        if ((i & 2) == 2) {
            int i3 = flrVar.f;
            this.e = 2 | this.e;
            this.g = i3;
        }
        if ((i & 4) == 4) {
            int i4 = flrVar.g;
            this.e = 4 | this.e;
            this.h = i4;
        }
        if (!flrVar.h.isEmpty()) {
            if (this.i.isEmpty()) {
                this.i = flrVar.h;
                this.e &= -9;
            } else {
                if ((this.e & 8) != 8) {
                    this.i = new ArrayList(this.i);
                    this.e |= 8;
                }
                this.i.addAll(flrVar.h);
            }
        }
        if (!flrVar.i.isEmpty()) {
            if (this.j.isEmpty()) {
                this.j = flrVar.i;
                this.e &= -17;
            } else {
                if ((this.e & 16) != 16) {
                    this.j = new ArrayList(this.j);
                    this.e |= 16;
                }
                this.j.addAll(flrVar.i);
            }
        }
        if (!flrVar.j.isEmpty()) {
            if (this.k.isEmpty()) {
                this.k = flrVar.j;
                this.e &= -33;
            } else {
                if ((this.e & 32) != 32) {
                    this.k = new ArrayList(this.k);
                    this.e |= 32;
                }
                this.k.addAll(flrVar.j);
            }
        }
        if (!flrVar.l.isEmpty()) {
            if (this.l.isEmpty()) {
                this.l = flrVar.l;
                this.e &= -65;
            } else {
                if ((this.e & 64) != 64) {
                    this.l = new ArrayList(this.l);
                    this.e |= 64;
                }
                this.l.addAll(flrVar.l);
            }
        }
        if (!flrVar.n.isEmpty()) {
            if (this.m.isEmpty()) {
                this.m = flrVar.n;
                this.e &= -129;
            } else {
                if ((this.e & 128) != 128) {
                    this.m = new ArrayList(this.m);
                    this.e |= 128;
                }
                this.m.addAll(flrVar.n);
            }
        }
        if (!flrVar.o.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = flrVar.o;
                this.e &= -257;
            } else {
                if ((this.e & 256) != 256) {
                    this.n = new ArrayList(this.n);
                    this.e |= 256;
                }
                this.n.addAll(flrVar.o);
            }
        }
        if (!flrVar.q.isEmpty()) {
            if (this.o.isEmpty()) {
                this.o = flrVar.q;
                this.e &= -513;
            } else {
                if ((this.e & 512) != 512) {
                    this.o = new ArrayList(this.o);
                    this.e |= 512;
                }
                this.o.addAll(flrVar.q);
            }
        }
        if (!flrVar.r.isEmpty()) {
            if (this.p.isEmpty()) {
                this.p = flrVar.r;
                this.e &= -1025;
            } else {
                if ((this.e & 1024) != 1024) {
                    this.p = new ArrayList(this.p);
                    this.e |= 1024;
                }
                this.p.addAll(flrVar.r);
            }
        }
        if (!flrVar.s.isEmpty()) {
            if (this.q.isEmpty()) {
                this.q = flrVar.s;
                this.e &= -2049;
            } else {
                if ((this.e & 2048) != 2048) {
                    this.q = new ArrayList(this.q);
                    this.e |= 2048;
                }
                this.q.addAll(flrVar.s);
            }
        }
        if (!flrVar.t.isEmpty()) {
            if (this.r.isEmpty()) {
                this.r = flrVar.t;
                this.e &= -4097;
            } else {
                if ((this.e & 4096) != 4096) {
                    this.r = new ArrayList(this.r);
                    this.e |= 4096;
                }
                this.r.addAll(flrVar.t);
            }
        }
        if (!flrVar.u.isEmpty()) {
            if (this.s.isEmpty()) {
                this.s = flrVar.u;
                this.e &= -8193;
            } else {
                if ((this.e & 8192) != 8192) {
                    this.s = new ArrayList(this.s);
                    this.e |= 8192;
                }
                this.s.addAll(flrVar.u);
            }
        }
        if (!flrVar.v.isEmpty()) {
            if (this.t.isEmpty()) {
                this.t = flrVar.v;
                this.e &= -16385;
            } else {
                if ((this.e & 16384) != 16384) {
                    this.t = new ArrayList(this.t);
                    this.e |= 16384;
                }
                this.t.addAll(flrVar.v);
            }
        }
        if (flrVar.p()) {
            int i5 = flrVar.x;
            this.e |= 32768;
            this.u = i5;
        }
        if ((flrVar.d & 16) == 16) {
            pmr pmrVar2 = flrVar.y;
            if ((this.e & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 65536 || (pmrVar = this.v) == pmr.v) {
                this.v = pmrVar2;
            } else {
                omr omrVarR = pmr.r(pmrVar);
                omrVarR.k(pmrVar2);
                this.v = omrVarR.j();
            }
            this.e |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((flrVar.d & 32) == 32) {
            int i6 = flrVar.z;
            this.e |= 131072;
            this.w = i6;
        }
        if (!flrVar.A.isEmpty()) {
            if (this.x.isEmpty()) {
                this.x = flrVar.A;
                this.e &= -262145;
            } else {
                if ((this.e & 262144) != 262144) {
                    this.x = new ArrayList(this.x);
                    this.e |= 262144;
                }
                this.x.addAll(flrVar.A);
            }
        }
        if ((flrVar.d & 64) == 64) {
            vmr vmrVar2 = flrVar.B;
            if ((this.e & 524288) != 524288 || (vmrVar = this.y) == vmr.h) {
                this.y = vmrVar2;
            } else {
                wkr wkrVarI = vmr.i(vmrVar);
                wkrVarI.m(vmrVar2);
                this.y = wkrVarI.j();
            }
            this.e |= 524288;
        }
        if (!flrVar.C.isEmpty()) {
            if (this.z.isEmpty()) {
                this.z = flrVar.C;
                this.e &= -1048577;
            } else {
                if ((this.e & ByteChannelKt.CHANNEL_MAX_SIZE) != 1048576) {
                    this.z = new ArrayList(this.z);
                    this.e |= ByteChannelKt.CHANNEL_MAX_SIZE;
                }
                this.z.addAll(flrVar.C);
            }
        }
        if ((flrVar.d & 128) == 128) {
            cnr cnrVar2 = flrVar.D;
            if ((this.e & 2097152) != 2097152 || (cnrVar = this.A) == cnr.f) {
                this.A = cnrVar2;
            } else {
                klr klrVarH = klr.h();
                klrVarH.q(cnrVar);
                klrVarH.q(cnrVar2);
                this.A = klrVarH.m();
            }
            this.e |= 2097152;
        }
        if (!flrVar.E.isEmpty()) {
            if (this.B.isEmpty()) {
                this.B = flrVar.E;
                this.e &= -4194305;
            } else {
                if ((this.e & 4194304) != 4194304) {
                    this.B = new ArrayList(this.B);
                    this.e |= 4194304;
                }
                this.B.addAll(flrVar.E);
            }
        }
        g(flrVar);
        this.b = this.b.f(flrVar.c);
    }
}
