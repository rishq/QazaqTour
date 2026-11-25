package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yjw {
    public static final yjw PhotoTour;
    public static final yjw Preview;
    public static final /* synthetic */ yjw[] b;
    public static final /* synthetic */ yra c;

    static {
        yjw yjwVar = new yjw("Preview", 0);
        Preview = yjwVar;
        yjw yjwVar2 = new yjw("PhotoTour", 1);
        PhotoTour = yjwVar2;
        yjw[] yjwVarArr = {yjwVar, yjwVar2};
        b = yjwVarArr;
        c = new yra(yjwVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static yjw valueOf(String str) {
        return (yjw) Enum.valueOf(yjw.class, str);
    }

    public static yjw[] values() {
        return (yjw[]) b.clone();
    }
}
