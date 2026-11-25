package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i3s {
    public static final i3s ERROR;
    public static final i3s OFFLINE;
    public static final i3s SUCCESS;
    public static final /* synthetic */ i3s[] b;
    public static final /* synthetic */ yra c;

    static {
        i3s i3sVar = new i3s("SUCCESS", 0);
        SUCCESS = i3sVar;
        i3s i3sVar2 = new i3s("ERROR", 1);
        ERROR = i3sVar2;
        i3s i3sVar3 = new i3s("OFFLINE", 2);
        OFFLINE = i3sVar3;
        i3s[] i3sVarArr = {i3sVar, i3sVar2, i3sVar3};
        b = i3sVarArr;
        c = new yra(i3sVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static i3s valueOf(String str) {
        return (i3s) Enum.valueOf(i3s.class, str);
    }

    public static i3s[] values() {
        return (i3s[]) b.clone();
    }
}
