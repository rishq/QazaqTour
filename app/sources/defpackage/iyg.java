package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iyg implements y210, z210 {
    public vmh b;
    public final LinkedHashSet c;
    public final int d;

    public iyg(AbstractCollection abstractCollection) {
        abstractCollection.isEmpty();
        LinkedHashSet linkedHashSet = new LinkedHashSet(abstractCollection);
        this.c = linkedHashSet;
        this.d = linkedHashSet.hashCode();
    }

    @Override // defpackage.y210
    public final do4 C() {
        return null;
    }

    @Override // defpackage.y210
    public final boolean E() {
        return false;
    }

    public final vcw a() {
        t210.c.getClass();
        return isg.b0(t210.d, this, y9a.b, false, b3j.w(this.c, "member scope for intersection type"), new c1(this, HttpConstants.CR));
    }

    public final String b(Function1 function1) {
        function1.getClass();
        return CollectionsKt.b0(CollectionsKt.B0(this.c, new ne6((Object) function1, (byte) 9)), " & ", "{", "}", new lp5(function1, (byte) 4), 24);
    }

    @Override // defpackage.y210
    public final Collection c() {
        return this.c;
    }

    @Override // defpackage.y210
    public final zkh d() {
        zkh zkhVarD = ((vmh) this.c.iterator().next()).c0().d();
        zkhVarD.getClass();
        return zkhVarD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iyg)) {
            return false;
        }
        return this.c.equals(((iyg) obj).c);
    }

    @Override // defpackage.y210
    public final List getParameters() {
        return y9a.b;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return b(a29.F);
    }
}
