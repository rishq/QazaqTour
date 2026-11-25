package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class noy {
    public static final noy Hidden;
    public static final noy Shown;
    public static final /* synthetic */ noy[] b;
    public static final /* synthetic */ yra c;

    static {
        noy noyVar = new noy("Shown", 0);
        Shown = noyVar;
        noy noyVar2 = new noy("Hidden", 1);
        Hidden = noyVar2;
        noy[] noyVarArr = {noyVar, noyVar2};
        b = noyVarArr;
        c = new yra(noyVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static noy valueOf(String str) {
        return (noy) Enum.valueOf(noy.class, str);
    }

    public static noy[] values() {
        return (noy[]) b.clone();
    }
}
