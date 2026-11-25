package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r7t {
    public static final r7t Default;
    public static final r7t OnboardingTutorial;
    public static final /* synthetic */ r7t[] b;
    public static final /* synthetic */ yra c;

    static {
        r7t r7tVar = new r7t("Default", 0);
        Default = r7tVar;
        r7t r7tVar2 = new r7t("OnboardingTutorial", 1);
        OnboardingTutorial = r7tVar2;
        r7t[] r7tVarArr = {r7tVar, r7tVar2};
        b = r7tVarArr;
        c = new yra(r7tVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static r7t valueOf(String str) {
        return (r7t) Enum.valueOf(r7t.class, str);
    }

    public static r7t[] values() {
        return (r7t[]) b.clone();
    }
}
