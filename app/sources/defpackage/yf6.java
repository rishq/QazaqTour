package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yf6 extends kg6 {
    public static final yf6 b = new yf6(UUID.randomUUID().getLeastSignificantBits());

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof yf6);
    }

    public final int hashCode() {
        return -1182109999;
    }

    public final String toString() {
        return "ListNotFoundNullState";
    }
}
