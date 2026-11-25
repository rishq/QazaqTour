package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class tlr extends mhe implements r1l {
    public int c;
    public int d;
    public int e;
    public ulr f;
    public pmr g;
    public int h;
    public List i;
    public List j;

    public static tlr g() {
        tlr tlrVar = new tlr();
        tlrVar.f = ulr.TRUE;
        tlrVar.g = pmr.v;
        List list = Collections.EMPTY_LIST;
        tlrVar.i = list;
        tlrVar.j = list;
        return tlrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        vlr vlrVarF = f();
        if (vlrVarF.a()) {
            return vlrVarF;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        tlr tlrVarG = g();
        tlrVarG.h(f());
        return tlrVarG;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        vlr vlrVar = null;
        try {
            try {
                vlr.n.getClass();
                h(new vlr(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                vlr vlrVar2 = (vlr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    vlrVar = vlrVar2;
                    if (vlrVar != null) {
                        h(vlrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (vlrVar != null) {
                h(vlrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        h((vlr) yheVar);
        return this;
    }

    public final vlr f() {
        vlr vlrVar = new vlr(this);
        int i = this.c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        vlrVar.d = this.d;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        vlrVar.e = this.e;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        vlrVar.f = this.f;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        vlrVar.g = this.g;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        vlrVar.h = this.h;
        if ((i & 32) == 32) {
            this.i = Collections.unmodifiableList(this.i);
            i = this.c & (-33);
            this.c = i;
        }
        vlrVar.i = this.i;
        if ((i & 64) == 64) {
            this.j = Collections.unmodifiableList(this.j);
            this.c &= -65;
        }
        vlrVar.j = this.j;
        vlrVar.c = i2;
        return vlrVar;
    }

    public final void h(vlr vlrVar) {
        pmr pmrVar;
        if (vlrVar == vlr.m) {
            return;
        }
        int i = vlrVar.c;
        if ((i & 1) == 1) {
            int i2 = vlrVar.d;
            this.c = 1 | this.c;
            this.d = i2;
        }
        if ((i & 2) == 2) {
            int i3 = vlrVar.e;
            this.c = 2 | this.c;
            this.e = i3;
        }
        if ((i & 4) == 4) {
            ulr ulrVar = vlrVar.f;
            ulrVar.getClass();
            this.c = 4 | this.c;
            this.f = ulrVar;
        }
        if ((vlrVar.c & 8) == 8) {
            pmr pmrVar2 = vlrVar.g;
            if ((this.c & 8) != 8 || (pmrVar = this.g) == pmr.v) {
                this.g = pmrVar2;
            } else {
                omr omrVarR = pmr.r(pmrVar);
                omrVarR.k(pmrVar2);
                this.g = omrVarR.j();
            }
            this.c |= 8;
        }
        if ((vlrVar.c & 16) == 16) {
            int i4 = vlrVar.h;
            this.c = 16 | this.c;
            this.h = i4;
        }
        if (!vlrVar.i.isEmpty()) {
            if (this.i.isEmpty()) {
                this.i = vlrVar.i;
                this.c &= -33;
            } else {
                if ((this.c & 32) != 32) {
                    this.i = new ArrayList(this.i);
                    this.c |= 32;
                }
                this.i.addAll(vlrVar.i);
            }
        }
        if (!vlrVar.j.isEmpty()) {
            if (this.j.isEmpty()) {
                this.j = vlrVar.j;
                this.c &= -65;
            } else {
                if ((this.c & 64) != 64) {
                    this.j = new ArrayList(this.j);
                    this.c |= 64;
                }
                this.j.addAll(vlrVar.j);
            }
        }
        this.b = this.b.f(vlrVar.b);
    }
}
