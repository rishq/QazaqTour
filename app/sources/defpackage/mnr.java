package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mnr {
    public static final mnr EDITIONS;
    public static final mnr PROTO2;
    public static final mnr PROTO3;
    public static final /* synthetic */ mnr[] b;

    static {
        mnr mnrVar = new mnr("PROTO2", 0);
        PROTO2 = mnrVar;
        mnr mnrVar2 = new mnr("PROTO3", 1);
        PROTO3 = mnrVar2;
        mnr mnrVar3 = new mnr("EDITIONS", 2);
        EDITIONS = mnrVar3;
        b = new mnr[]{mnrVar, mnrVar2, mnrVar3};
    }

    public static mnr valueOf(String str) {
        return (mnr) Enum.valueOf(mnr.class, str);
    }

    public static mnr[] values() {
        return (mnr[]) b.clone();
    }
}
