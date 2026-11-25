package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wpa {
    public static final wpa Backward;
    public static final wpa Forward;
    public static final /* synthetic */ wpa[] b;
    public static final /* synthetic */ yra c;

    static {
        wpa wpaVar = new wpa("Forward", 0);
        Forward = wpaVar;
        wpa wpaVar2 = new wpa("Backward", 1);
        Backward = wpaVar2;
        wpa[] wpaVarArr = {wpaVar, wpaVar2};
        b = wpaVarArr;
        c = new yra(wpaVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static wpa valueOf(String str) {
        return (wpa) Enum.valueOf(wpa.class, str);
    }

    public static wpa[] values() {
        return (wpa[]) b.clone();
    }
}
