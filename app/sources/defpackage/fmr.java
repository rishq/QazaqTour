package defpackage;

import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class fmr extends mhe implements r1l {
    public int c;
    public int d;
    public int e;
    public gmr f;

    public static fmr f() {
        fmr fmrVar = new fmr();
        fmrVar.d = -1;
        fmrVar.f = gmr.PACKAGE;
        return fmrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        hmr hmrVarG = g();
        if (hmrVarG.a()) {
            return hmrVarG;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        fmr fmrVar = new fmr();
        fmrVar.d = -1;
        fmrVar.f = gmr.PACKAGE;
        fmrVar.h(g());
        return fmrVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        hmr hmrVar = null;
        try {
            try {
                hmr.j.getClass();
                h(new hmr(hs4Var));
                return this;
            } catch (InvalidProtocolBufferException e) {
                hmr hmrVar2 = (hmr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    hmrVar = hmrVar2;
                    if (hmrVar != null) {
                        h(hmrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (hmrVar != null) {
                h(hmrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        h((hmr) yheVar);
        return this;
    }

    public final hmr g() {
        hmr hmrVar = new hmr(this);
        int i = this.c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        hmrVar.d = this.d;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        hmrVar.e = this.e;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        hmrVar.f = this.f;
        hmrVar.c = i2;
        return hmrVar;
    }

    public final void h(hmr hmrVar) {
        if (hmrVar == hmr.i) {
            return;
        }
        int i = hmrVar.c;
        if ((i & 1) == 1) {
            int i2 = hmrVar.d;
            this.c = 1 | this.c;
            this.d = i2;
        }
        if ((i & 2) == 2) {
            int i3 = hmrVar.e;
            this.c = 2 | this.c;
            this.e = i3;
        }
        if ((i & 4) == 4) {
            gmr gmrVar = hmrVar.f;
            gmrVar.getClass();
            this.c = 4 | this.c;
            this.f = gmrVar;
        }
        this.b = this.b.f(hmrVar.b);
    }
}
