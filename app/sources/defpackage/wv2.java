package defpackage;

import java.util.Set;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wv2 {
    public static final wv2 APP_LIFECYCLES;
    public static final vv2 Companion;
    public static final wv2 DEEP_LINKS;
    public static final wv2 ELEMENT_INTERACTIONS;
    public static final wv2 FRUSTRATION_INTERACTIONS;
    public static final wv2 SCREEN_VIEWS;
    public static final wv2 SESSIONS;
    public static final Set b;
    public static final /* synthetic */ wv2[] c;
    public static final /* synthetic */ yra d;

    static {
        wv2 wv2Var = new wv2("SESSIONS", 0);
        SESSIONS = wv2Var;
        wv2 wv2Var2 = new wv2("APP_LIFECYCLES", 1);
        APP_LIFECYCLES = wv2Var2;
        wv2 wv2Var3 = new wv2("DEEP_LINKS", 2);
        DEEP_LINKS = wv2Var3;
        wv2 wv2Var4 = new wv2("SCREEN_VIEWS", 3);
        SCREEN_VIEWS = wv2Var4;
        wv2 wv2Var5 = new wv2("ELEMENT_INTERACTIONS", 4);
        ELEMENT_INTERACTIONS = wv2Var5;
        wv2 wv2Var6 = new wv2("FRUSTRATION_INTERACTIONS", 5);
        FRUSTRATION_INTERACTIONS = wv2Var6;
        wv2[] wv2VarArr = {wv2Var, wv2Var2, wv2Var3, wv2Var4, wv2Var5, wv2Var6};
        c = wv2VarArr;
        d = new yra(wv2VarArr);
        Companion = new vv2();
        b = w52.a0(new wv2[]{wv2Var, wv2Var2, wv2Var3, wv2Var4, wv2Var5, wv2Var6});
    }

    public static wra getEntries() {
        return d;
    }

    public static wv2 valueOf(String str) {
        return (wv2) Enum.valueOf(wv2.class, str);
    }

    public static wv2[] values() {
        return (wv2[]) c.clone();
    }
}
