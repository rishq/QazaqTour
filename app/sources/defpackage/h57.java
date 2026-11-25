package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h57 {
    public static final h57 OpenedFlyoverPreview;
    public static final h57 OpenedPhotoTour;
    public static final /* synthetic */ h57[] b;
    public static final /* synthetic */ yra c;

    static {
        h57 h57Var = new h57("OpenedPhotoTour", 0);
        OpenedPhotoTour = h57Var;
        h57 h57Var2 = new h57("OpenedFlyoverPreview", 1);
        OpenedFlyoverPreview = h57Var2;
        h57[] h57VarArr = {h57Var, h57Var2};
        b = h57VarArr;
        c = new yra(h57VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static h57 valueOf(String str) {
        return (h57) Enum.valueOf(h57.class, str);
    }

    public static h57[] values() {
        return (h57[]) b.clone();
    }
}
