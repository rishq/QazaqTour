package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v7e {
    public static final v7e IndividualPhotoView;
    public static final v7e List;
    public static final /* synthetic */ v7e[] b;
    public static final /* synthetic */ yra c;

    static {
        v7e v7eVar = new v7e("IndividualPhotoView", 0);
        IndividualPhotoView = v7eVar;
        v7e v7eVar2 = new v7e("List", 1);
        List = v7eVar2;
        v7e[] v7eVarArr = {v7eVar, v7eVar2};
        b = v7eVarArr;
        c = new yra(v7eVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static v7e valueOf(String str) {
        return (v7e) Enum.valueOf(v7e.class, str);
    }

    public static v7e[] values() {
        return (v7e[]) b.clone();
    }
}
