package defpackage;

import java.util.Arrays;
import java.util.EnumSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum anw {
    None(0),
    Enabled(1),
    RequireConfirm(2);

    public static final zmw Companion = new zmw();
    public static final EnumSet c;
    public final byte b;

    static {
        EnumSet enumSetAllOf = EnumSet.allOf(anw.class);
        enumSetAllOf.getClass();
        c = enumSetAllOf;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [byte, int] */
    anw(long j) {
        this.b = (int) j;
    }

    public static final EnumSet<anw> parseOptions(long j) {
        Companion.getClass();
        return zmw.a(j);
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static anw[] valuesCustom() {
        return (anw[]) Arrays.copyOf(values(), 3);
    }

    public final long getValue() {
        return this.b;
    }
}
