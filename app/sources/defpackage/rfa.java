package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rfa {
    public static final rfa Accessibility;
    public static final rfa HoursContact;
    public static final rfa PassesFees;
    public static final /* synthetic */ rfa[] b;
    public static final /* synthetic */ yra c;

    static {
        rfa rfaVar = new rfa("Accessibility", 0);
        Accessibility = rfaVar;
        rfa rfaVar2 = new rfa("HoursContact", 1);
        HoursContact = rfaVar2;
        rfa rfaVar3 = new rfa("PassesFees", 2);
        PassesFees = rfaVar3;
        rfa[] rfaVarArr = {rfaVar, rfaVar2, rfaVar3};
        b = rfaVarArr;
        c = new yra(rfaVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rfa valueOf(String str) {
        return (rfa) Enum.valueOf(rfa.class, str);
    }

    public static rfa[] values() {
        return (rfa[]) b.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = qfa.a[ordinal()];
        if (i == 1) {
            return "accessibility";
        }
        if (i == 2) {
            return "hours-contact";
        }
        if (i == 3) {
            return "passes-fees";
        }
        k530.a();
        return null;
    }
}
