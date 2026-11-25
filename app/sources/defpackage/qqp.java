package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public enum qqp {
    ID(1),
    TEXT(2),
    TAG(4),
    DESCRIPTION(8),
    HINT(16);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    qqp(int i) {
        this.b = i;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static qqp[] valuesCustom() {
        return (qqp[]) Arrays.copyOf(values(), 5);
    }

    public final int getValue() {
        return this.b;
    }
}
