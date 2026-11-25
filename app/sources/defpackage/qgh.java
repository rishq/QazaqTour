package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qgh implements fgh {
    public final fgh b;

    public qgh(fgh fghVar) {
        fghVar.getClass();
        this.b = fghVar;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        qgh qghVar = obj instanceof qgh ? (qgh) obj : null;
        fgh fghVar = qghVar != null ? qghVar.b : null;
        fgh fghVar2 = this.b;
        if (!Intrinsics.f(fghVar2, fghVar)) {
            return false;
        }
        peh pehVarO = fghVar2.o();
        if (pehVarO instanceof ceh) {
            fgh fghVar3 = obj instanceof fgh ? (fgh) obj : null;
            peh pehVarO2 = fghVar3 != null ? fghVar3.o() : null;
            if (pehVarO2 != null && (pehVarO2 instanceof ceh)) {
                return vbh.E((ceh) pehVarO).equals(vbh.E((ceh) pehVarO2));
            }
        }
        return false;
    }

    @Override // defpackage.fgh
    public final boolean f() {
        return this.b.f();
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        return this.b.getAnnotations();
    }

    @Override // defpackage.fgh
    public final List getArguments() {
        return this.b.getArguments();
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.fgh
    public final peh o() {
        return this.b.o();
    }

    public final String toString() {
        return "KTypeWrapper: " + this.b;
    }
}
