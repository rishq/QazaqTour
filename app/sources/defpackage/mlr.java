package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class mlr extends mhe implements r1l {
    public int c;
    public olr d;
    public List e;
    public vlr f;
    public plr g;
    public nlr h;

    public static mlr g() {
        mlr mlrVar = new mlr();
        mlrVar.d = olr.RETURNS_CONSTANT;
        mlrVar.e = Collections.EMPTY_LIST;
        mlrVar.f = vlr.m;
        mlrVar.g = plr.AT_MOST_ONCE;
        mlrVar.h = nlr.CONCLUSION_CONDITION;
        return mlrVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        qlr qlrVarF = f();
        if (qlrVarF.a()) {
            return qlrVarF;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        mlr mlrVarG = g();
        mlrVarG.h(f());
        return mlrVarG;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        qlr qlrVar = null;
        try {
            try {
                qlr.l.getClass();
                h(new qlr(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                qlr qlrVar2 = (qlr) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    qlrVar = qlrVar2;
                    if (qlrVar != null) {
                        h(qlrVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (qlrVar != null) {
                h(qlrVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        h((qlr) yheVar);
        return this;
    }

    public final qlr f() {
        qlr qlrVar = new qlr(this);
        int i = this.c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        qlrVar.d = this.d;
        if ((i & 2) == 2) {
            this.e = Collections.unmodifiableList(this.e);
            this.c &= -3;
        }
        qlrVar.e = this.e;
        if ((i & 4) == 4) {
            i2 |= 2;
        }
        qlrVar.f = this.f;
        if ((i & 8) == 8) {
            i2 |= 4;
        }
        qlrVar.g = this.g;
        if ((i & 16) == 16) {
            i2 |= 8;
        }
        qlrVar.h = this.h;
        qlrVar.c = i2;
        return qlrVar;
    }

    public final void h(qlr qlrVar) {
        vlr vlrVar;
        if (qlrVar == qlr.k) {
            return;
        }
        if ((qlrVar.c & 1) == 1) {
            olr olrVar = qlrVar.d;
            olrVar.getClass();
            this.c = 1 | this.c;
            this.d = olrVar;
        }
        if (!qlrVar.e.isEmpty()) {
            if (this.e.isEmpty()) {
                this.e = qlrVar.e;
                this.c &= -3;
            } else {
                if ((this.c & 2) != 2) {
                    this.e = new ArrayList(this.e);
                    this.c |= 2;
                }
                this.e.addAll(qlrVar.e);
            }
        }
        if ((qlrVar.c & 2) == 2) {
            vlr vlrVar2 = qlrVar.f;
            if ((this.c & 4) != 4 || (vlrVar = this.f) == vlr.m) {
                this.f = vlrVar2;
            } else {
                tlr tlrVarG = tlr.g();
                tlrVarG.h(vlrVar);
                tlrVarG.h(vlrVar2);
                this.f = tlrVarG.f();
            }
            this.c |= 4;
        }
        if ((qlrVar.c & 4) == 4) {
            plr plrVar = qlrVar.g;
            plrVar.getClass();
            this.c |= 8;
            this.g = plrVar;
        }
        if ((qlrVar.c & 8) == 8) {
            nlr nlrVar = qlrVar.h;
            nlrVar.getClass();
            this.c |= 16;
            this.h = nlrVar;
        }
        this.b = this.b.f(qlrVar.b);
    }
}
