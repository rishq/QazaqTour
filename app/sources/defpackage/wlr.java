package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class wlr extends rhe {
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
    public List q;
    public vmr r;
    public List s;
    public llr t;
    public List u;
    public List v;
    public List w;

    public static wlr j() {
        wlr wlrVar = new wlr();
        wlrVar.f = 6;
        wlrVar.g = 6;
        pmr pmrVar = pmr.v;
        wlrVar.i = pmrVar;
        List list = Collections.EMPTY_LIST;
        wlrVar.k = list;
        wlrVar.l = pmrVar;
        wlrVar.n = list;
        wlrVar.o = list;
        wlrVar.p = list;
        wlrVar.q = list;
        wlrVar.r = vmr.h;
        wlrVar.s = list;
        wlrVar.t = llr.f;
        wlrVar.u = list;
        wlrVar.v = list;
        wlrVar.w = list;
        return wlrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        xlr xlrVarI = i();
        if (xlrVarI.a()) {
            return xlrVarI;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        wlr wlrVarJ = j();
        wlrVarJ.k(i());
        return wlrVarJ;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        xlr xlrVar = null;
        try {
            try {
                xlr.A.getClass();
                k(new xlr(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                xlr xlrVar2 = (xlr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    xlrVar = xlrVar2;
                    if (xlrVar != null) {
                        k(xlrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (xlrVar != null) {
                k(xlrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        k((xlr) yheVar);
        return this;
    }

    public final xlr i() {
        int i;
        xlr xlrVar = new xlr(this);
        int i2 = this.e;
        int i3 = (i2 & 1) != 1 ? 0 : 1;
        xlrVar.e = this.f;
        if ((i2 & 2) == 2) {
            i3 |= 2;
        }
        xlrVar.f = this.g;
        if ((i2 & 4) == 4) {
            i3 |= 4;
        }
        xlrVar.g = this.h;
        if ((i2 & 8) == 8) {
            i3 |= 8;
        }
        xlrVar.h = this.i;
        if ((i2 & 16) == 16) {
            i3 |= 16;
        }
        xlrVar.i = this.j;
        if ((i2 & 32) == 32) {
            this.k = Collections.unmodifiableList(this.k);
            i = this.e & (-33);
            this.e = i;
        } else {
            i = i2;
        }
        xlrVar.j = this.k;
        if ((i2 & 64) == 64) {
            i3 |= 32;
        }
        xlrVar.k = this.l;
        if ((i2 & 128) == 128) {
            i3 |= 64;
        }
        xlrVar.l = this.m;
        if ((i & 256) == 256) {
            this.n = Collections.unmodifiableList(this.n);
            i = this.e & (-257);
            this.e = i;
        }
        xlrVar.m = this.n;
        if ((i & 512) == 512) {
            this.o = Collections.unmodifiableList(this.o);
            i = this.e & (-513);
            this.e = i;
        }
        xlrVar.n = this.o;
        if ((i & 1024) == 1024) {
            this.p = Collections.unmodifiableList(this.p);
            i = this.e & (-1025);
            this.e = i;
        }
        xlrVar.p = this.p;
        if ((i & 2048) == 2048) {
            this.q = Collections.unmodifiableList(this.q);
            i = this.e & (-2049);
            this.e = i;
        }
        xlrVar.q = this.q;
        if ((i2 & 4096) == 4096) {
            i3 |= 128;
        }
        xlrVar.r = this.r;
        if ((i & 8192) == 8192) {
            this.s = Collections.unmodifiableList(this.s);
            i = this.e & (-8193);
            this.e = i;
        }
        xlrVar.s = this.s;
        if ((i2 & 16384) == 16384) {
            i3 |= 256;
        }
        xlrVar.t = this.t;
        if ((i & 32768) == 32768) {
            this.u = Collections.unmodifiableList(this.u);
            i = (-32769) & this.e;
            this.e = i;
        }
        xlrVar.u = this.u;
        if ((i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 65536) {
            this.v = Collections.unmodifiableList(this.v);
            i = (-65537) & this.e;
            this.e = i;
        }
        xlrVar.v = this.v;
        if ((i & 131072) == 131072) {
            this.w = Collections.unmodifiableList(this.w);
            this.e &= -131073;
        }
        xlrVar.w = this.w;
        xlrVar.d = i3;
        return xlrVar;
    }

    public final void k(xlr xlrVar) {
        llr llrVar;
        vmr vmrVar;
        pmr pmrVar;
        pmr pmrVar2;
        if (xlrVar == xlr.z) {
            return;
        }
        int i = xlrVar.d;
        if ((i & 1) == 1) {
            int i2 = xlrVar.e;
            this.e = 1 | this.e;
            this.f = i2;
        }
        if ((i & 2) == 2) {
            int i3 = xlrVar.f;
            this.e = 2 | this.e;
            this.g = i3;
        }
        if ((i & 4) == 4) {
            int i4 = xlrVar.g;
            this.e = 4 | this.e;
            this.h = i4;
        }
        if ((i & 8) == 8) {
            pmr pmrVar3 = xlrVar.h;
            if ((this.e & 8) != 8 || (pmrVar2 = this.i) == pmr.v) {
                this.i = pmrVar3;
            } else {
                omr omrVarR = pmr.r(pmrVar2);
                omrVarR.k(pmrVar3);
                this.i = omrVarR.j();
            }
            this.e |= 8;
        }
        if ((xlrVar.d & 16) == 16) {
            int i5 = xlrVar.i;
            this.e = 16 | this.e;
            this.j = i5;
        }
        if (!xlrVar.j.isEmpty()) {
            if (this.k.isEmpty()) {
                this.k = xlrVar.j;
                this.e &= -33;
            } else {
                if ((this.e & 32) != 32) {
                    this.k = new ArrayList(this.k);
                    this.e |= 32;
                }
                this.k.addAll(xlrVar.j);
            }
        }
        if ((xlrVar.d & 32) == 32) {
            pmr pmrVar4 = xlrVar.k;
            if ((this.e & 64) != 64 || (pmrVar = this.l) == pmr.v) {
                this.l = pmrVar4;
            } else {
                omr omrVarR2 = pmr.r(pmrVar);
                omrVarR2.k(pmrVar4);
                this.l = omrVarR2.j();
            }
            this.e |= 64;
        }
        if ((xlrVar.d & 64) == 64) {
            int i6 = xlrVar.l;
            this.e |= 128;
            this.m = i6;
        }
        if (!xlrVar.m.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = xlrVar.m;
                this.e &= -257;
            } else {
                if ((this.e & 256) != 256) {
                    this.n = new ArrayList(this.n);
                    this.e |= 256;
                }
                this.n.addAll(xlrVar.m);
            }
        }
        if (!xlrVar.n.isEmpty()) {
            if (this.o.isEmpty()) {
                this.o = xlrVar.n;
                this.e &= -513;
            } else {
                if ((this.e & 512) != 512) {
                    this.o = new ArrayList(this.o);
                    this.e |= 512;
                }
                this.o.addAll(xlrVar.n);
            }
        }
        if (!xlrVar.p.isEmpty()) {
            if (this.p.isEmpty()) {
                this.p = xlrVar.p;
                this.e &= -1025;
            } else {
                if ((this.e & 1024) != 1024) {
                    this.p = new ArrayList(this.p);
                    this.e |= 1024;
                }
                this.p.addAll(xlrVar.p);
            }
        }
        if (!xlrVar.q.isEmpty()) {
            if (this.q.isEmpty()) {
                this.q = xlrVar.q;
                this.e &= -2049;
            } else {
                if ((this.e & 2048) != 2048) {
                    this.q = new ArrayList(this.q);
                    this.e |= 2048;
                }
                this.q.addAll(xlrVar.q);
            }
        }
        if ((xlrVar.d & 128) == 128) {
            vmr vmrVar2 = xlrVar.r;
            if ((this.e & 4096) != 4096 || (vmrVar = this.r) == vmr.h) {
                this.r = vmrVar2;
            } else {
                wkr wkrVarI = vmr.i(vmrVar);
                wkrVarI.m(vmrVar2);
                this.r = wkrVarI.j();
            }
            this.e |= 4096;
        }
        if (!xlrVar.s.isEmpty()) {
            if (this.s.isEmpty()) {
                this.s = xlrVar.s;
                this.e &= -8193;
            } else {
                if ((this.e & 8192) != 8192) {
                    this.s = new ArrayList(this.s);
                    this.e |= 8192;
                }
                this.s.addAll(xlrVar.s);
            }
        }
        if ((xlrVar.d & 256) == 256) {
            llr llrVar2 = xlrVar.t;
            if ((this.e & 16384) != 16384 || (llrVar = this.t) == llr.f) {
                this.t = llrVar2;
            } else {
                klr klrVarI = llr.i(llrVar);
                klrVarI.n(llrVar2);
                this.t = klrVarI.j();
            }
            this.e |= 16384;
        }
        if (!xlrVar.u.isEmpty()) {
            if (this.u.isEmpty()) {
                this.u = xlrVar.u;
                this.e &= -32769;
            } else {
                if ((this.e & 32768) != 32768) {
                    this.u = new ArrayList(this.u);
                    this.e |= 32768;
                }
                this.u.addAll(xlrVar.u);
            }
        }
        if (!xlrVar.v.isEmpty()) {
            if (this.v.isEmpty()) {
                this.v = xlrVar.v;
                this.e &= -65537;
            } else {
                if ((this.e & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 65536) {
                    this.v = new ArrayList(this.v);
                    this.e |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                this.v.addAll(xlrVar.v);
            }
        }
        if (!xlrVar.w.isEmpty()) {
            if (this.w.isEmpty()) {
                this.w = xlrVar.w;
                this.e &= -131073;
            } else {
                if ((this.e & 131072) != 131072) {
                    this.w = new ArrayList(this.w);
                    this.e |= 131072;
                }
                this.w.addAll(xlrVar.w);
            }
        }
        g(xlrVar);
        this.b = this.b.f(xlrVar.c);
    }
}
