package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cq10 {
    private final String value;

    private /* synthetic */ cq10(String str) {
        this.value = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ cq10 m389boximpl(String str) {
        return new cq10(str);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m390constructorimpl(String str) {
        str.getClass();
        return str;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m391equalsimpl(String str, Object obj) {
        return (obj instanceof cq10) && Intrinsics.f(str, ((cq10) obj).m395unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m392equalsimpl0(String str, String str2) {
        return Intrinsics.f(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m393hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m394toStringimpl(String str) {
        return d6e.B("UrlSuffix(value=", str, ")");
    }

    public boolean equals(Object obj) {
        return m391equalsimpl(this.value, obj);
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return m393hashCodeimpl(this.value);
    }

    public String toString() {
        return m394toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m395unboximpl() {
        return this.value;
    }
}
