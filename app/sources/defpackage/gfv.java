package defpackage;

import com.qazaqtour.model.MapIdentifier;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gfv extends ifv {
    public final String b;
    public final List c;
    public final MapIdentifier d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfv(String str, List list, MapIdentifier mapIdentifier) {
        super(false);
        str.getClass();
        list.getClass();
        mapIdentifier.getClass();
        this.b = str;
        this.c = list;
        this.d = mapIdentifier;
    }

    @Override // defpackage.ifv
    public final String a() {
        return this.b;
    }

    @Override // defpackage.ifv
    public final List b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gfv)) {
            return false;
        }
        gfv gfvVar = (gfv) obj;
        return Intrinsics.f(this.b, gfvVar.b) && Intrinsics.f(this.c, gfvVar.c) && Intrinsics.f(this.d, gfvVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.b(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        return "Map(routeName=" + this.b + ", routeStats=" + this.c + ", mapIdentifier=" + this.d + ")";
    }
}
