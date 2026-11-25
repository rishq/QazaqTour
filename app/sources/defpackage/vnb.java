package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vnb {
    public static final vnb Exclude;
    public static final vnb Include;
    public static final /* synthetic */ vnb[] b;
    public static final /* synthetic */ yra c;

    static {
        vnb vnbVar = new vnb("Include", 0);
        Include = vnbVar;
        vnb vnbVar2 = new vnb("Exclude", 1);
        Exclude = vnbVar2;
        vnb[] vnbVarArr = {vnbVar, vnbVar2};
        b = vnbVarArr;
        c = new yra(vnbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static vnb valueOf(String str) {
        return (vnb) Enum.valueOf(vnb.class, str);
    }

    public static vnb[] values() {
        return (vnb[]) b.clone();
    }
}
