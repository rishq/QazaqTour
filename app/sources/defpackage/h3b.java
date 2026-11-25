package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h3b {
    public static final h3b CollapsedText;
    public static final h3b ExpandButton;
    public static final h3b FinalPlacement;
    public static final /* synthetic */ h3b[] b;
    public static final /* synthetic */ yra c;

    static {
        h3b h3bVar = new h3b("CollapsedText", 0);
        CollapsedText = h3bVar;
        h3b h3bVar2 = new h3b("ExpandButton", 1);
        ExpandButton = h3bVar2;
        h3b h3bVar3 = new h3b("FinalPlacement", 2);
        FinalPlacement = h3bVar3;
        h3b[] h3bVarArr = {h3bVar, h3bVar2, h3bVar3};
        b = h3bVarArr;
        c = new yra(h3bVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static h3b valueOf(String str) {
        return (h3b) Enum.valueOf(h3b.class, str);
    }

    public static h3b[] values() {
        return (h3b[]) b.clone();
    }
}
