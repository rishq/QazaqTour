package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class odg {
    private final String value;

    private /* synthetic */ odg(String str) {
        this.value = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ odg m579boximpl(String str) {
        return new odg(str);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m580constructorimpl(String str) {
        str.getClass();
        return str;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m581equalsimpl(String str, Object obj) {
        return (obj instanceof odg) && Intrinsics.f(str, ((odg) obj).m586unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m582equalsimpl0(String str, String str2) {
        return Intrinsics.f(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m583hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toImageUrlGeneric-impl, reason: not valid java name */
    public static final oeg m584toImageUrlGenericimpl(String str) {
        str.getClass();
        return new oeg(str, "", wdg.c, null, null, false, null, false, false, null, null, null, null, null, null, 65528);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m585toStringimpl(String str) {
        return d6e.B("ImageUrl(value=", str, ")");
    }

    public boolean equals(Object obj) {
        return m581equalsimpl(this.value, obj);
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return m583hashCodeimpl(this.value);
    }

    public String toString() {
        return m585toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m586unboximpl() {
        return this.value;
    }
}
