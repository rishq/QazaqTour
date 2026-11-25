package defpackage;

import java.util.UUID;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dg6 extends kg6 {
    public static final dg6 b;

    static {
        byte[] bytes = "monthly-streak-card".getBytes(Charsets.UTF_8);
        bytes.getClass();
        b = new dg6(UUID.nameUUIDFromBytes(bytes).getLeastSignificantBits());
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof dg6);
    }

    public final int hashCode() {
        return 1635828255;
    }

    public final String toString() {
        return "MonthlyStreak";
    }
}
