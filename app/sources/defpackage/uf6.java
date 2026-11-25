package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uf6 extends kg6 {
    public static final uf6 b = new uf6(UUID.randomUUID().getLeastSignificantBits());

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof uf6);
    }

    public final int hashCode() {
        return -1495965953;
    }

    public final String toString() {
        return "FavoritesNullState";
    }
}
