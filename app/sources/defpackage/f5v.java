package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f5v {
    public static final f5v Nearby;
    public static final f5v NlsOpenQuery;
    public static final f5v Recent;
    public static final f5v RecentNls;
    public static final f5v SearchSuggestion;
    public static final f5v SuggestedPrompt;
    public static final f5v Unknown;
    public static final /* synthetic */ f5v[] b;
    public static final /* synthetic */ yra c;

    static {
        f5v f5vVar = new f5v("Nearby", 0);
        Nearby = f5vVar;
        f5v f5vVar2 = new f5v("Recent", 1);
        Recent = f5vVar2;
        f5v f5vVar3 = new f5v("SearchSuggestion", 2);
        SearchSuggestion = f5vVar3;
        f5v f5vVar4 = new f5v("NlsOpenQuery", 3);
        NlsOpenQuery = f5vVar4;
        f5v f5vVar5 = new f5v("SuggestedPrompt", 4);
        SuggestedPrompt = f5vVar5;
        f5v f5vVar6 = new f5v("RecentNls", 5);
        RecentNls = f5vVar6;
        f5v f5vVar7 = new f5v("Unknown", 6);
        Unknown = f5vVar7;
        f5v[] f5vVarArr = {f5vVar, f5vVar2, f5vVar3, f5vVar4, f5vVar5, f5vVar6, f5vVar7};
        b = f5vVarArr;
        c = new yra(f5vVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static f5v valueOf(String str) {
        return (f5v) Enum.valueOf(f5v.class, str);
    }

    public static f5v[] values() {
        return (f5v[]) b.clone();
    }
}
