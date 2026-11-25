package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hlk {
    public static final hlk DAY;
    public static final hlk YEAR;
    public static final /* synthetic */ hlk[] b;

    static {
        hlk hlkVar = new hlk("DAY", 0);
        DAY = hlkVar;
        hlk hlkVar2 = new hlk("YEAR", 1);
        YEAR = hlkVar2;
        b = new hlk[]{hlkVar, hlkVar2};
    }

    public static hlk valueOf(String str) {
        return (hlk) Enum.valueOf(hlk.class, str);
    }

    public static hlk[] values() {
        return (hlk[]) b.clone();
    }
}
