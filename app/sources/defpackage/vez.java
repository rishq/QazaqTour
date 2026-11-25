package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vez {
    public final gbz a;
    public final sfg b;

    static {
        va20.L(0);
        va20.L(1);
    }

    public vez(gbz gbzVar, cqs cqsVar) {
        if (!cqsVar.isEmpty() && (((Integer) Collections.min(cqsVar)).intValue() < 0 || ((Integer) Collections.max(cqsVar)).intValue() >= gbzVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = gbzVar;
        this.b = sfg.u(cqsVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vez.class != obj.getClass()) {
            return false;
        }
        vez vezVar = (vez) obj;
        return this.a.equals(vezVar.a) && this.b.equals(vezVar.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }
}
