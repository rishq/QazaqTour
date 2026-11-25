package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rf6 extends kg6 {
    public final q4i b;

    public rf6(q4i q4iVar) {
        super(UUID.randomUUID().getLeastSignificantBits());
        this.b = q4iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rf6) && this.b.equals(((rf6) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "DownloadedMapsFreeNullState(embeddedUpsell=" + this.b + ")";
    }
}
