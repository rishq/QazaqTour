package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lnr {
    public static final lnr PROTO2;
    public static final lnr PROTO3;
    public static final /* synthetic */ lnr[] b;

    static {
        lnr lnrVar = new lnr("PROTO2", 0);
        PROTO2 = lnrVar;
        lnr lnrVar2 = new lnr("PROTO3", 1);
        PROTO3 = lnrVar2;
        b = new lnr[]{lnrVar, lnrVar2};
    }

    public static lnr valueOf(String str) {
        return (lnr) Enum.valueOf(lnr.class, str);
    }

    public static lnr[] values() {
        return (lnr[]) b.clone();
    }
}
