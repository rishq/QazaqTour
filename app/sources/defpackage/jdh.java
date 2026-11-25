package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class jdh extends mhe implements r1l {
    public int c;
    public int d;
    public int e;
    public Object f;
    public kdh g;
    public List h;
    public List i;

    public static jdh f() {
        jdh jdhVar = new jdh();
        jdhVar.d = 1;
        jdhVar.f = "";
        jdhVar.g = kdh.NONE;
        List list = Collections.EMPTY_LIST;
        jdhVar.h = list;
        jdhVar.i = list;
        return jdhVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        ldh ldhVarG = g();
        if (ldhVarG.a()) {
            return ldhVarG;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        jdh jdhVar = new jdh();
        jdhVar.d = 1;
        jdhVar.f = "";
        jdhVar.g = kdh.NONE;
        List list = Collections.EMPTY_LIST;
        jdhVar.h = list;
        jdhVar.i = list;
        jdhVar.h(g());
        return jdhVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        ldh ldhVar = null;
        try {
            try {
                ldh.o.getClass();
                h(new ldh(hs4Var));
                return this;
            } catch (InvalidProtocolBufferException e) {
                ldh ldhVar2 = (ldh) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    ldhVar = ldhVar2;
                    if (ldhVar != null) {
                        h(ldhVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (ldhVar != null) {
                h(ldhVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        h((ldh) yheVar);
        return this;
    }

    public final ldh g() {
        ldh ldhVar = new ldh(this);
        int i = this.c;
        int i2 = (i & 1) != 1 ? 0 : 1;
        ldhVar.d = this.d;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        ldhVar.e = this.e;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        ldhVar.f = this.f;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        ldhVar.g = this.g;
        if ((i & 16) == 16) {
            this.h = Collections.unmodifiableList(this.h);
            i = this.c & (-17);
            this.c = i;
        }
        ldhVar.h = this.h;
        if ((i & 32) == 32) {
            this.i = Collections.unmodifiableList(this.i);
            this.c &= -33;
        }
        ldhVar.j = this.i;
        ldhVar.c = i2;
        return ldhVar;
    }

    public final void h(ldh ldhVar) {
        if (ldhVar == ldh.n) {
            return;
        }
        int i = ldhVar.c;
        if ((i & 1) == 1) {
            int i2 = ldhVar.d;
            this.c = 1 | this.c;
            this.d = i2;
        }
        if ((i & 2) == 2) {
            int i3 = ldhVar.e;
            this.c = 2 | this.c;
            this.e = i3;
        }
        if ((i & 4) == 4) {
            this.c |= 4;
            this.f = ldhVar.f;
        }
        if ((i & 8) == 8) {
            kdh kdhVar = ldhVar.g;
            kdhVar.getClass();
            this.c = 8 | this.c;
            this.g = kdhVar;
        }
        if (!ldhVar.h.isEmpty()) {
            if (this.h.isEmpty()) {
                this.h = ldhVar.h;
                this.c &= -17;
            } else {
                if ((this.c & 16) != 16) {
                    this.h = new ArrayList(this.h);
                    this.c |= 16;
                }
                this.h.addAll(ldhVar.h);
            }
        }
        if (!ldhVar.j.isEmpty()) {
            if (this.i.isEmpty()) {
                this.i = ldhVar.j;
                this.c &= -33;
            } else {
                if ((this.c & 32) != 32) {
                    this.i = new ArrayList(this.i);
                    this.c |= 32;
                }
                this.i.addAll(ldhVar.j);
            }
        }
        this.b = this.b.f(ldhVar.b);
    }
}
