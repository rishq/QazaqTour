package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class idh extends mhe implements r1l {
    public int c;
    public List d;
    public List e;

    public static idh f() {
        idh idhVar = new idh();
        List list = Collections.EMPTY_LIST;
        idhVar.d = list;
        idhVar.e = list;
        return idhVar;
    }

    @Override // defpackage.mhe
    public final s4 c() {
        mdh mdhVarG = g();
        if (mdhVarG.a()) {
            return mdhVarG;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        idh idhVar = new idh();
        List list = Collections.EMPTY_LIST;
        idhVar.d = list;
        idhVar.e = list;
        idhVar.h(g());
        return idhVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // defpackage.mhe
    public final mhe d(hs4 hs4Var, z5c z5cVar) throws Throwable {
        mdh mdhVar = null;
        try {
            try {
                mdh.i.getClass();
                h(new mdh(hs4Var, z5cVar));
                return this;
            } catch (InvalidProtocolBufferException e) {
                mdh mdhVar2 = (mdh) e.b;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    mdhVar = mdhVar2;
                    if (mdhVar != null) {
                        h(mdhVar);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (mdhVar != null) {
                h(mdhVar);
            }
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final /* bridge */ /* synthetic */ mhe e(yhe yheVar) {
        h((mdh) yheVar);
        return this;
    }

    public final mdh g() {
        mdh mdhVar = new mdh(this);
        int i = this.c;
        if ((i & 1) == 1) {
            this.d = Collections.unmodifiableList(this.d);
            i = this.c & (-2);
            this.c = i;
        }
        mdhVar.c = this.d;
        if ((i & 2) == 2) {
            this.e = Collections.unmodifiableList(this.e);
            this.c &= -3;
        }
        mdhVar.d = this.e;
        return mdhVar;
    }

    public final void h(mdh mdhVar) {
        if (mdhVar == mdh.h) {
            return;
        }
        if (!mdhVar.c.isEmpty()) {
            if (this.d.isEmpty()) {
                this.d = mdhVar.c;
                this.c &= -2;
            } else {
                if ((this.c & 1) != 1) {
                    this.d = new ArrayList(this.d);
                    this.c |= 1;
                }
                this.d.addAll(mdhVar.c);
            }
        }
        if (!mdhVar.d.isEmpty()) {
            if (this.e.isEmpty()) {
                this.e = mdhVar.d;
                this.c &= -3;
            } else {
                if ((this.c & 2) != 2) {
                    this.e = new ArrayList(this.e);
                    this.c |= 2;
                }
                this.e.addAll(mdhVar.d);
            }
        }
        this.b = this.b.f(mdhVar.b);
    }
}
