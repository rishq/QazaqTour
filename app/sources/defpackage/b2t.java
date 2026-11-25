package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b2t {
    public static final b2t HTML;
    public static final b2t PLAIN;
    public static final /* synthetic */ b2t[] b;

    static {
        a2t a2tVar = new a2t("PLAIN", 0, null);
        PLAIN = a2tVar;
        z1t z1tVar = new z1t("HTML", 1, null);
        HTML = z1tVar;
        b = new b2t[]{a2tVar, z1tVar};
    }

    public b2t(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        super(str, i);
    }

    public static b2t valueOf(String str) {
        return (b2t) Enum.valueOf(b2t.class, str);
    }

    public static b2t[] values() {
        return (b2t[]) b.clone();
    }

    public abstract String escape(String str);
}
