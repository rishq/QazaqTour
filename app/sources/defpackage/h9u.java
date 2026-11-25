package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class h9u {
    public static final d9u Companion = new d9u();
    public static final xvh[] d;
    public final List a;
    public final tov b;
    public final boolean c;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        d = new xvh[]{myh.a(f2iVar, new o4u((byte) 12)), myh.a(f2iVar, new o4u(HttpConstants.CR)), null};
    }

    public /* synthetic */ h9u(int i, List list, tov tovVar, boolean z) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, c9u.a.getDescriptor());
            throw null;
        }
        this.a = list;
        this.b = tovVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h9u)) {
            return false;
        }
        h9u h9uVar = (h9u) obj;
        return Intrinsics.f(this.a, h9uVar.a) && this.b == h9uVar.b && this.c == h9uVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoutingMapMatchRequestApiModel(paths=");
        sb.append(this.a);
        sb.append(", routingMode=");
        sb.append(this.b);
        sb.append(", smartDraw=");
        return u.m(")", sb, this.c);
    }

    public h9u(List list, tov tovVar) {
        list.getClass();
        tovVar.getClass();
        this.a = list;
        this.b = tovVar;
        this.c = true;
    }
}
