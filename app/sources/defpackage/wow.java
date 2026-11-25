package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wow {
    public static final wow ActionPerformed;
    public static final wow Dismissed;
    public static final /* synthetic */ wow[] b;
    public static final /* synthetic */ yra c;

    static {
        wow wowVar = new wow("Dismissed", 0);
        Dismissed = wowVar;
        wow wowVar2 = new wow("ActionPerformed", 1);
        ActionPerformed = wowVar2;
        wow[] wowVarArr = {wowVar, wowVar2};
        b = wowVarArr;
        c = new yra(wowVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static wow valueOf(String str) {
        return (wow) Enum.valueOf(wow.class, str);
    }

    public static wow[] values() {
        return (wow[]) b.clone();
    }
}
