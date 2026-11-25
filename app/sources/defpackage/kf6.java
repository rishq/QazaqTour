package defpackage;

import java.util.UUID;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kf6 extends kg6 {
    public static final kf6 b;

    static {
        byte[] bytes = "collab-list-bubble-stack".getBytes(Charsets.UTF_8);
        bytes.getClass();
        b = new kf6(UUID.nameUUIDFromBytes(bytes).getLeastSignificantBits());
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof kf6);
    }

    public final int hashCode() {
        return 2023156293;
    }

    public final String toString() {
        return "CollabListBubbleStack";
    }
}
