package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hqk {
    public static final /* synthetic */ int g = 0;
    public final String a;
    public final eqk b;
    public final dqk c;
    public final pqk d;
    public final bqk e;
    public final fqk f;

    static {
        s5d s5dVar = new s5d((byte) 1);
        new pv5();
        List list = Collections.EMPTY_LIST;
        ofg ofgVar = sfg.c;
        cqs cqsVar = cqs.f;
        cqk cqkVar = new cqk();
        fqk fqkVar = fqk.a;
        new bqk(s5dVar);
        new dqk(cqkVar);
        pqk pqkVar = pqk.C;
        cy3.p(0, 1, 2, 3, 4);
        va20.L(5);
    }

    public hqk(String str, bqk bqkVar, eqk eqkVar, dqk dqkVar, pqk pqkVar, fqk fqkVar) {
        this.a = str;
        this.b = eqkVar;
        this.c = dqkVar;
        this.d = pqkVar;
        this.e = bqkVar;
        this.f = fqkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hqk)) {
            return false;
        }
        hqk hqkVar = (hqk) obj;
        return Objects.equals(this.a, hqkVar.a) && this.e.equals(hqkVar.e) && Objects.equals(this.b, hqkVar.b) && this.c.equals(hqkVar.c) && Objects.equals(this.d, hqkVar.d) && Objects.equals(this.f, hqkVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        eqk eqkVar = this.b;
        int iHashCode2 = (this.d.hashCode() + ((this.e.hashCode() + ((this.c.hashCode() + ((iHashCode + (eqkVar != null ? eqkVar.hashCode() : 0)) * 31)) * 31)) * 31)) * 31;
        this.f.getClass();
        return iHashCode2;
    }
}
