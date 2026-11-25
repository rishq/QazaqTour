package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wxg {
    public static final wxg DEBUG;
    public static final wxg ERROR;
    public static final wxg INFO;
    public static final wxg WARNING;
    public static final /* synthetic */ wxg[] b;
    public static final /* synthetic */ yra c;

    static {
        wxg wxgVar = new wxg("DEBUG", 0);
        DEBUG = wxgVar;
        wxg wxgVar2 = new wxg("INFO", 1);
        INFO = wxgVar2;
        wxg wxgVar3 = new wxg("WARNING", 2);
        WARNING = wxgVar3;
        wxg wxgVar4 = new wxg("ERROR", 3);
        ERROR = wxgVar4;
        wxg[] wxgVarArr = {wxgVar, wxgVar2, wxgVar3, wxgVar4};
        b = wxgVarArr;
        c = new yra(wxgVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static wxg valueOf(String str) {
        return (wxg) Enum.valueOf(wxg.class, str);
    }

    public static wxg[] values() {
        return (wxg[]) b.clone();
    }
}
