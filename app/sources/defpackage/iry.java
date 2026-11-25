package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class iry implements dxu {
    public static final iry INSTANCE;
    public static final /* synthetic */ iry[] b;

    static {
        iry iryVar = new iry("INSTANCE", 0);
        INSTANCE = iryVar;
        b = new iry[]{iryVar};
    }

    public static iry valueOf(String str) {
        return (iry) Enum.valueOf(iry.class, str);
    }

    public static iry[] values() {
        return (iry[]) b.clone();
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }
}
