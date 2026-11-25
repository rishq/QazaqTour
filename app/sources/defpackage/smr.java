package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class smr extends rhe {
    public int e;
    public int f;
    public int g;
    public boolean h;
    public tmr i;
    public List j;
    public List k;
    public List l;

    public static smr h() {
        smr smrVar = new smr();
        smrVar.i = tmr.INV;
        List list = Collections.EMPTY_LIST;
        smrVar.j = list;
        smrVar.k = list;
        smrVar.l = list;
        return smrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        umr umrVarI = i();
        if (umrVarI.a()) {
            return umrVarI;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        smr smrVar = new smr();
        smrVar.i = tmr.INV;
        List list = Collections.EMPTY_LIST;
        smrVar.j = list;
        smrVar.k = list;
        smrVar.l = list;
        smrVar.j(i());
        return smrVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        umr umrVar = null;
        try {
            try {
                umr.p.getClass();
                j(new umr(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                umr umrVar2 = (umr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    umrVar = umrVar2;
                    if (umrVar != null) {
                        j(umrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (umrVar != null) {
                j(umrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        j((umr) yheVar);
        return this;
    }

    public final umr i() {
        umr umrVar = new umr(this);
        int i = this.e;
        int i2 = (i & 1) != 1 ? 0 : 1;
        umrVar.e = this.f;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        umrVar.f = this.g;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        umrVar.g = this.h;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        umrVar.h = this.i;
        if ((i & 16) == 16) {
            this.j = Collections.unmodifiableList(this.j);
            i = this.e & (-17);
            this.e = i;
        }
        umrVar.i = this.j;
        if ((i & 32) == 32) {
            this.k = Collections.unmodifiableList(this.k);
            i = this.e & (-33);
            this.e = i;
        }
        umrVar.j = this.k;
        if ((i & 64) == 64) {
            this.l = Collections.unmodifiableList(this.l);
            this.e &= -65;
        }
        umrVar.l = this.l;
        umrVar.d = i2;
        return umrVar;
    }

    public final void j(umr umrVar) {
        if (umrVar == umr.o) {
            return;
        }
        int i = umrVar.d;
        if ((i & 1) == 1) {
            int i2 = umrVar.e;
            this.e = 1 | this.e;
            this.f = i2;
        }
        if ((i & 2) == 2) {
            int i3 = umrVar.f;
            this.e = 2 | this.e;
            this.g = i3;
        }
        if ((i & 4) == 4) {
            boolean z = umrVar.g;
            this.e = 4 | this.e;
            this.h = z;
        }
        if ((i & 8) == 8) {
            tmr tmrVar = umrVar.h;
            tmrVar.getClass();
            this.e = 8 | this.e;
            this.i = tmrVar;
        }
        if (!umrVar.i.isEmpty()) {
            if (this.j.isEmpty()) {
                this.j = umrVar.i;
                this.e &= -17;
            } else {
                if ((this.e & 16) != 16) {
                    this.j = new ArrayList(this.j);
                    this.e |= 16;
                }
                this.j.addAll(umrVar.i);
            }
        }
        if (!umrVar.j.isEmpty()) {
            if (this.k.isEmpty()) {
                this.k = umrVar.j;
                this.e &= -33;
            } else {
                if ((this.e & 32) != 32) {
                    this.k = new ArrayList(this.k);
                    this.e |= 32;
                }
                this.k.addAll(umrVar.j);
            }
        }
        if (!umrVar.l.isEmpty()) {
            if (this.l.isEmpty()) {
                this.l = umrVar.l;
                this.e &= -65;
            } else {
                if ((this.e & 64) != 64) {
                    this.l = new ArrayList(this.l);
                    this.e |= 64;
                }
                this.l.addAll(umrVar.l);
            }
        }
        g(umrVar);
        this.b = this.b.f(umrVar.c);
    }
}
