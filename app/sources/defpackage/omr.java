package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class omr extends rhe {
    public int e;
    public List f;
    public boolean g;
    public int h;
    public pmr i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public pmr o;
    public int p;
    public pmr q;
    public int r;
    public int s;
    public List t;

    public static omr h() {
        omr omrVar = new omr();
        List list = Collections.EMPTY_LIST;
        omrVar.f = list;
        pmr pmrVar = pmr.v;
        omrVar.i = pmrVar;
        omrVar.o = pmrVar;
        omrVar.q = pmrVar;
        omrVar.t = list;
        return omrVar;
    }

    public final Object clone() {
        omr omrVar = new omr();
        List list = Collections.EMPTY_LIST;
        omrVar.f = list;
        pmr pmrVar = pmr.v;
        omrVar.i = pmrVar;
        omrVar.o = pmrVar;
        omrVar.q = pmrVar;
        omrVar.t = list;
        omrVar.k(j());
        return omrVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        pmr pmrVar = null;
        try {
            try {
                pmr.w.getClass();
                k(new pmr(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                pmr pmrVar2 = (pmr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    pmrVar = pmrVar2;
                    if (pmrVar != null) {
                        k(pmrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (pmrVar != null) {
                k(pmrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        k((pmr) yheVar);
        return this;
    }

    @Override // defpackage.mhe
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final pmr c() {
        pmr pmrVarJ = j();
        if (pmrVarJ.a()) {
            return pmrVarJ;
        }
        throw new UninitializedMessageException();
    }

    public final pmr j() {
        int i;
        pmr pmrVar = new pmr(this);
        int i2 = this.e;
        if ((i2 & 1) == 1) {
            this.f = Collections.unmodifiableList(this.f);
            i = this.e & (-2);
            this.e = i;
        } else {
            i = i2;
        }
        pmrVar.e = this.f;
        int i3 = (i2 & 2) != 2 ? 0 : 1;
        pmrVar.f = this.g;
        if ((i2 & 4) == 4) {
            i3 |= 2;
        }
        pmrVar.g = this.h;
        if ((i2 & 8) == 8) {
            i3 |= 4;
        }
        pmrVar.h = this.i;
        if ((i2 & 16) == 16) {
            i3 |= 8;
        }
        pmrVar.i = this.j;
        if ((i2 & 32) == 32) {
            i3 |= 16;
        }
        pmrVar.j = this.k;
        if ((i2 & 64) == 64) {
            i3 |= 32;
        }
        pmrVar.k = this.l;
        if ((i2 & 128) == 128) {
            i3 |= 64;
        }
        pmrVar.l = this.m;
        if ((i2 & 256) == 256) {
            i3 |= 128;
        }
        pmrVar.m = this.n;
        if ((i2 & 512) == 512) {
            i3 |= 256;
        }
        pmrVar.n = this.o;
        if ((i2 & 1024) == 1024) {
            i3 |= 512;
        }
        pmrVar.o = this.p;
        if ((i2 & 2048) == 2048) {
            i3 |= 1024;
        }
        pmrVar.p = this.q;
        if ((i2 & 4096) == 4096) {
            i3 |= 2048;
        }
        pmrVar.q = this.r;
        if ((i2 & 8192) == 8192) {
            i3 |= 4096;
        }
        pmrVar.r = this.s;
        if ((i & 16384) == 16384) {
            this.t = Collections.unmodifiableList(this.t);
            this.e &= -16385;
        }
        pmrVar.s = this.t;
        pmrVar.d = i3;
        return pmrVar;
    }

    public final omr k(pmr pmrVar) {
        pmr pmrVar2;
        pmr pmrVar3;
        pmr pmrVar4;
        pmr pmrVar5 = pmr.v;
        if (pmrVar == pmrVar5) {
            return this;
        }
        if (!pmrVar.e.isEmpty()) {
            if (this.f.isEmpty()) {
                this.f = pmrVar.e;
                this.e &= -2;
            } else {
                if ((this.e & 1) != 1) {
                    this.f = new ArrayList(this.f);
                    this.e |= 1;
                }
                this.f.addAll(pmrVar.e);
            }
        }
        if ((pmrVar.d & 1) == 1) {
            l(pmrVar.f);
        }
        int i = pmrVar.d;
        if ((i & 2) == 2) {
            int i2 = pmrVar.g;
            this.e |= 4;
            this.h = i2;
        }
        if ((i & 4) == 4) {
            pmr pmrVar6 = pmrVar.h;
            if ((this.e & 8) != 8 || (pmrVar4 = this.i) == pmrVar5) {
                this.i = pmrVar6;
            } else {
                omr omrVarR = pmr.r(pmrVar4);
                omrVarR.k(pmrVar6);
                this.i = omrVarR.j();
            }
            this.e |= 8;
        }
        if ((pmrVar.d & 8) == 8) {
            int i3 = pmrVar.i;
            this.e |= 16;
            this.j = i3;
        }
        if (pmrVar.p()) {
            int i4 = pmrVar.j;
            this.e |= 32;
            this.k = i4;
        }
        int i5 = pmrVar.d;
        if ((i5 & 32) == 32) {
            int i6 = pmrVar.k;
            this.e |= 64;
            this.l = i6;
        }
        if ((i5 & 64) == 64) {
            int i7 = pmrVar.l;
            this.e |= 128;
            this.m = i7;
        }
        if ((i5 & 128) == 128) {
            int i8 = pmrVar.m;
            this.e |= 256;
            this.n = i8;
        }
        if ((i5 & 256) == 256) {
            pmr pmrVar7 = pmrVar.n;
            if ((this.e & 512) != 512 || (pmrVar3 = this.o) == pmrVar5) {
                this.o = pmrVar7;
            } else {
                omr omrVarR2 = pmr.r(pmrVar3);
                omrVarR2.k(pmrVar7);
                this.o = omrVarR2.j();
            }
            this.e |= 512;
        }
        int i9 = pmrVar.d;
        if ((i9 & 512) == 512) {
            int i10 = pmrVar.o;
            this.e |= 1024;
            this.p = i10;
        }
        if ((i9 & 1024) == 1024) {
            pmr pmrVar8 = pmrVar.p;
            if ((this.e & 2048) != 2048 || (pmrVar2 = this.q) == pmrVar5) {
                this.q = pmrVar8;
            } else {
                omr omrVarR3 = pmr.r(pmrVar2);
                omrVarR3.k(pmrVar8);
                this.q = omrVarR3.j();
            }
            this.e |= 2048;
        }
        int i11 = pmrVar.d;
        if ((i11 & 2048) == 2048) {
            int i12 = pmrVar.q;
            this.e |= 4096;
            this.r = i12;
        }
        if ((i11 & 4096) == 4096) {
            int i13 = pmrVar.r;
            this.e |= 8192;
            this.s = i13;
        }
        if (!pmrVar.s.isEmpty()) {
            if (this.t.isEmpty()) {
                this.t = pmrVar.s;
                this.e &= -16385;
            } else {
                if ((this.e & 16384) != 16384) {
                    this.t = new ArrayList(this.t);
                    this.e |= 16384;
                }
                this.t.addAll(pmrVar.s);
            }
        }
        g(pmrVar);
        this.b = this.b.f(pmrVar.c);
        return this;
    }

    public final void l(boolean z) {
        this.e |= 2;
        this.g = z;
    }
}
