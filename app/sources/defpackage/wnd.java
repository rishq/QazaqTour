package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wnd {
    public static final wnd Follow;
    public static final wnd Unfollow;
    public static final /* synthetic */ wnd[] b;
    public static final /* synthetic */ yra c;

    static {
        wnd wndVar = new wnd("Follow", 0);
        Follow = wndVar;
        wnd wndVar2 = new wnd("Unfollow", 1);
        Unfollow = wndVar2;
        wnd[] wndVarArr = {wndVar, wndVar2};
        b = wndVarArr;
        c = new yra(wndVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static wnd valueOf(String str) {
        return (wnd) Enum.valueOf(wnd.class, str);
    }

    public static wnd[] values() {
        return (wnd[]) b.clone();
    }
}
