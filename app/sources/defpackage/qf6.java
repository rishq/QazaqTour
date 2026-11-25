package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qf6 extends kg6 {
    public static final qf6 b = new qf6(UUID.randomUUID().getLeastSignificantBits());

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof qf6);
    }

    public final int hashCode() {
        return -1484340317;
    }

    public final String toString() {
        return "CustomRoutesNullState";
    }
}
