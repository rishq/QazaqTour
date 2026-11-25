package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class of6 extends kg6 {
    public static final of6 b = new of6(UUID.randomUUID().getLeastSignificantBits());

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof of6);
    }

    public final int hashCode() {
        return 573249014;
    }

    public final String toString() {
        return "CreateNewList";
    }
}
