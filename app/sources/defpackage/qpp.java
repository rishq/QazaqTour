package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qpp {
    public final List a;
    public final List b;
    public final List c;
    public final iaj d;
    public final hwt e;
    public final m8a f;

    public qpp(List list, hwq hwqVar, m8a m8aVar) {
        List listJ = iz4.j(ehw.c, ehw.d, ehw.e);
        List listJ2 = iz4.j(pwv.a, owv.a);
        hwt hwtVar = new hwt();
        listJ.getClass();
        list.getClass();
        listJ2.getClass();
        this.a = listJ;
        this.b = list;
        this.c = listJ2;
        this.d = hwqVar;
        this.e = hwtVar;
        this.f = m8aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qpp) {
            qpp qppVar = (qpp) obj;
            return Float.compare(0.0f, 0.0f) == 0 && Float.compare(30.0f, 30.0f) == 0 && Float.compare(0.9f, 0.9f) == 0 && this.a.equals(qppVar.a) && this.b.equals(qppVar.b) && this.c.equals(qppVar.c) && this.d.equals(qppVar.d) && this.e.equals(qppVar.e) && this.f == qppVar.f;
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + d6e.a(0, (this.d.hashCode() + ((((Long.hashCode(2000L) + fbu.b(fbu.b(fbu.b(h18.b(h18.b(h18.b(d6e.a(360, Integer.hashCode(0) * 31, 31), 0.0f, 31), 30.0f, 31), 0.9f, 31), 31, this.a), 31, this.b), 31, this.c)) * 31) + 1) * 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        return "Party(angle=0, spread=360, speed=0.0, maxSpeed=30.0, damping=0.9, size=" + this.a + ", colors=" + this.b + ", shapes=" + this.c + ", timeToLive=2000, fadeOutEnabled=true, position=" + this.d + ", delay=0, rotation=" + this.e + ", emitter=" + this.f + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
