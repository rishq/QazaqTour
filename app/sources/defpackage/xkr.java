package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xkr extends mhe implements r1l {
    public int c;
    public ykr d;
    public long e;
    public float f;
    public double g;
    public int h;
    public int i;
    public int j;
    public clr k;
    public List l;
    public int m;
    public int n;

    public static xkr f() {
        xkr xkrVar = new xkr();
        xkrVar.d = ykr.BYTE;
        xkrVar.k = clr.h;
        xkrVar.l = Collections.EMPTY_LIST;
        return xkrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        zkr zkrVarG = g();
        if (zkrVarG.a()) {
            return zkrVarG;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        xkr xkrVar = new xkr();
        xkrVar.d = ykr.BYTE;
        xkrVar.k = clr.h;
        xkrVar.l = Collections.EMPTY_LIST;
        xkrVar.h(g());
        return xkrVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        zkr zkrVar = null;
        try {
            try {
                zkr.r.getClass();
                h(new zkr(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                zkr zkrVar2 = (zkr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    zkrVar = zkrVar2;
                    if (zkrVar != null) {
                        h(zkrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (zkrVar != null) {
                h(zkrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        h((zkr) yheVar);
        return this;
    }

    public final zkr g() {
        zkr zkrVar = new zkr(this);
        int i = this.c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        zkrVar.d = this.d;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        zkrVar.e = this.e;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        zkrVar.f = this.f;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        zkrVar.g = this.g;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        zkrVar.h = this.h;
        if ((i & 32) == 32) {
            i2 |= 32;
        }
        zkrVar.i = this.i;
        if ((i & 64) == 64) {
            i2 |= 64;
        }
        zkrVar.j = this.j;
        if ((i & 128) == 128) {
            i2 |= 128;
        }
        zkrVar.k = this.k;
        if ((i & 256) == 256) {
            this.l = Collections.unmodifiableList(this.l);
            this.c &= -257;
        }
        zkrVar.l = this.l;
        if ((i & 512) == 512) {
            i2 |= 256;
        }
        zkrVar.m = this.m;
        if ((i & 1024) == 1024) {
            i2 |= 512;
        }
        zkrVar.n = this.n;
        zkrVar.c = i2;
        return zkrVar;
    }

    public final void h(zkr zkrVar) {
        clr clrVar;
        if (zkrVar == zkr.q) {
            return;
        }
        if ((zkrVar.c & 1) == 1) {
            ykr ykrVar = zkrVar.d;
            ykrVar.getClass();
            this.c = 1 | this.c;
            this.d = ykrVar;
        }
        int i = zkrVar.c;
        if ((i & 2) == 2) {
            long j = zkrVar.e;
            this.c |= 2;
            this.e = j;
        }
        if ((i & 4) == 4) {
            float f = zkrVar.f;
            this.c = 4 | this.c;
            this.f = f;
        }
        if ((i & 8) == 8) {
            double d = zkrVar.g;
            this.c |= 8;
            this.g = d;
        }
        if ((i & 16) == 16) {
            int i2 = zkrVar.h;
            this.c = 16 | this.c;
            this.h = i2;
        }
        if ((i & 32) == 32) {
            int i3 = zkrVar.i;
            this.c = 32 | this.c;
            this.i = i3;
        }
        if ((i & 64) == 64) {
            int i4 = zkrVar.j;
            this.c = 64 | this.c;
            this.j = i4;
        }
        if ((i & 128) == 128) {
            clr clrVar2 = zkrVar.k;
            if ((this.c & 128) != 128 || (clrVar = this.k) == clr.h) {
                this.k = clrVar2;
            } else {
                blr blrVar = new blr();
                blrVar.e = Collections.EMPTY_LIST;
                blrVar.g(clrVar);
                blrVar.g(clrVar2);
                this.k = blrVar.f();
            }
            this.c |= 128;
        }
        if (!zkrVar.l.isEmpty()) {
            if (this.l.isEmpty()) {
                this.l = zkrVar.l;
                this.c &= -257;
            } else {
                if ((this.c & 256) != 256) {
                    this.l = new ArrayList(this.l);
                    this.c |= 256;
                }
                this.l.addAll(zkrVar.l);
            }
        }
        int i5 = zkrVar.c;
        if ((i5 & 256) == 256) {
            int i6 = zkrVar.m;
            this.c |= 512;
            this.m = i6;
        }
        if ((i5 & 512) == 512) {
            int i7 = zkrVar.n;
            this.c |= 1024;
            this.n = i7;
        }
        this.b = this.b.f(zkrVar.b);
    }
}
