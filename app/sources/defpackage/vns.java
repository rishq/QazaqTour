package defpackage;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vns extends pns implements c5h {
    public final evd a;

    public vns(evd evdVar) {
        evdVar.getClass();
        this.a = evdVar;
    }

    @Override // defpackage.c5h
    public final ans a(evd evdVar) {
        evdVar.getClass();
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vns) {
            return Intrinsics.f(this.a, ((vns) obj).a);
        }
        return false;
    }

    @Override // defpackage.c5h
    public final Collection getAnnotations() {
        return y9a.b;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return vns.class.getName() + ": " + this.a;
    }
}
