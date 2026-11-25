package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nks {
    public static final nks PHOTO_GALLERY;
    public static final nks SUGGESTIONS;
    public static final /* synthetic */ nks[] b;
    public static final /* synthetic */ yra c;

    static {
        nks nksVar = new nks("PHOTO_GALLERY", 0);
        PHOTO_GALLERY = nksVar;
        nks nksVar2 = new nks("SUGGESTIONS", 1);
        SUGGESTIONS = nksVar2;
        nks[] nksVarArr = {nksVar, nksVar2};
        b = nksVarArr;
        c = new yra(nksVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nks valueOf(String str) {
        return (nks) Enum.valueOf(nks.class, str);
    }

    public static nks[] values() {
        return (nks[]) b.clone();
    }
}
