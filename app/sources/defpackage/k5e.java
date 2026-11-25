package defpackage;

import java.util.Comparator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class k5e implements Comparator {
    public static final k5e INSTANCE;
    public static final /* synthetic */ k5e[] b;

    static {
        k5e k5eVar = new k5e("INSTANCE", 0);
        INSTANCE = k5eVar;
        b = new k5e[]{k5eVar};
    }

    public static k5e valueOf(String str) {
        return (k5e) Enum.valueOf(k5e.class, str);
    }

    public static k5e[] values() {
        return (k5e[]) b.clone();
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((Comparable) obj).compareTo(obj2);
    }
}
