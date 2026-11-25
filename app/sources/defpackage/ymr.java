package defpackage;

import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ymr extends mhe implements r1l {
    public int c;
    public int d;
    public int e;
    public zmr f;
    public int g;
    public int h;
    public anr i;

    @Override // defpackage.mhe
    public final s4 c() {
        bnr bnrVarF = f();
        if (bnrVarF.a()) {
            return bnrVarF;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        ymr ymrVar = new ymr();
        ymrVar.f = zmr.ERROR;
        ymrVar.i = anr.LANGUAGE_VERSION;
        ymrVar.g(f());
        return ymrVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        bnr bnrVar = null;
        try {
            try {
                bnr.m.getClass();
                g(new bnr(hs4Var));
                return this;
            } catch (InvalidProtocolBufferException e) {
                bnr bnrVar2 = (bnr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    bnrVar = bnrVar2;
                    if (bnrVar != null) {
                        g(bnrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (bnrVar != null) {
                g(bnrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        g((bnr) yheVar);
        return this;
    }

    public final bnr f() {
        bnr bnrVar = new bnr(this);
        int i = this.c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        bnrVar.d = this.d;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        bnrVar.e = this.e;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        bnrVar.f = this.f;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        bnrVar.g = this.g;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        bnrVar.h = this.h;
        if ((i & 32) == 32) {
            i2 |= 32;
        }
        bnrVar.i = this.i;
        bnrVar.c = i2;
        return bnrVar;
    }

    public final void g(bnr bnrVar) {
        if (bnrVar == bnr.l) {
            return;
        }
        int i = bnrVar.c;
        if ((i & 1) == 1) {
            int i2 = bnrVar.d;
            this.c = 1 | this.c;
            this.d = i2;
        }
        if ((i & 2) == 2) {
            int i3 = bnrVar.e;
            this.c = 2 | this.c;
            this.e = i3;
        }
        if ((i & 4) == 4) {
            zmr zmrVar = bnrVar.f;
            zmrVar.getClass();
            this.c = 4 | this.c;
            this.f = zmrVar;
        }
        int i4 = bnrVar.c;
        if ((i4 & 8) == 8) {
            int i5 = bnrVar.g;
            this.c = 8 | this.c;
            this.g = i5;
        }
        if ((i4 & 16) == 16) {
            int i6 = bnrVar.h;
            this.c = 16 | this.c;
            this.h = i6;
        }
        if ((i4 & 32) == 32) {
            anr anrVar = bnrVar.i;
            anrVar.getClass();
            this.c = 32 | this.c;
            this.i = anrVar;
        }
        this.b = this.b.f(bnrVar.b);
    }
}
