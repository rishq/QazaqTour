package defpackage;

import java.util.StringJoiner;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class tt2 {
    public final boolean equals(Object obj) {
        return obj == this || (obj instanceof tt2);
    }

    public final int hashCode() {
        return ((1000003 * 1000003) ^ 42) * 1525764945;
    }

    public final String toString() {
        StringJoiner stringJoiner = new StringJoiner(", ", "InstrumentSelector{", "}");
        stringJoiner.add("instrumentName=*");
        return stringJoiner.toString();
    }
}
