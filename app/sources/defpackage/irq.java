package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class irq implements jrq {
    public final List a;
    public final long b;
    public final hrq c;

    static {
        new irq(y9a.b, 0L, null);
    }

    public irq(List list, long j, hrq hrqVar) {
        list.getClass();
        this.a = list;
        this.b = j;
        this.c = hrqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof irq)) {
            return false;
        }
        irq irqVar = (irq) obj;
        return Intrinsics.f(this.a, irqVar.a) && this.b == irqVar.b && Intrinsics.f(this.c, irqVar.c);
    }

    public final int hashCode() {
        int iB = u.b(this.a.hashCode() * 31, 31, this.b);
        hrq hrqVar = this.c;
        return iB + (hrqVar == null ? 0 : hrqVar.hashCode());
    }

    public final String toString() {
        return "Ready(pois=" + this.a + ", startingPoiListSize=" + this.b + ", overflowContent=" + this.c + ")";
    }
}
