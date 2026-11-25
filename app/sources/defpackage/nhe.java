package defpackage;

import androidx.datastore.preferences.protobuf.UninitializedMessageException;
import androidx.datastore.preferences.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class nhe implements Cloneable {
    public final e b;
    public e c;

    public nhe(e eVar) {
        this.b = eVar;
        if (eVar.f()) {
            k530.l("Default instance must be immutable.");
            throw null;
        }
        this.c = eVar.h();
    }

    public final e a() {
        e eVarB = b();
        eVarB.getClass();
        if (e.e(eVarB, true)) {
            return eVarB;
        }
        throw new UninitializedMessageException();
    }

    public final e b() {
        boolean zF = this.c.f();
        e eVar = this.c;
        if (!zF) {
            return eVar;
        }
        eVar.getClass();
        snr snrVar = snr.c;
        snrVar.getClass();
        snrVar.a(eVar.getClass()).b(eVar);
        eVar.g();
        return this.c;
    }

    public final void c() {
        if (this.c.f()) {
            return;
        }
        e eVarH = this.b.h();
        e eVar = this.c;
        snr snrVar = snr.c;
        snrVar.getClass();
        snrVar.a(eVarH.getClass()).a(eVarH, eVar);
        this.c = eVarH;
    }

    public final Object clone() {
        nhe nheVar = (nhe) this.b.b(xhe.NEW_BUILDER);
        nheVar.c = b();
        return nheVar;
    }
}
