package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ff6 extends kg6 {
    public final boolean b;

    public ff6(boolean z) {
        super(UUID.randomUUID().getLeastSignificantBits());
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ff6) && this.b == ((ff6) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return rr4.n("ActivitiesNullState(isFirstParty=", ")", this.b);
    }
}
