package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tmp {
    public static final tmp Accessibility;
    public static final tmp HoursContact;
    public static final tmp PassesFees;
    public static final /* synthetic */ tmp[] b;
    public static final /* synthetic */ yra c;

    static {
        tmp tmpVar = new tmp("Accessibility", 0);
        Accessibility = tmpVar;
        tmp tmpVar2 = new tmp("HoursContact", 1);
        HoursContact = tmpVar2;
        tmp tmpVar3 = new tmp("PassesFees", 2);
        PassesFees = tmpVar3;
        tmp[] tmpVarArr = {tmpVar, tmpVar2, tmpVar3};
        b = tmpVarArr;
        c = new yra(tmpVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static tmp valueOf(String str) {
        return (tmp) Enum.valueOf(tmp.class, str);
    }

    public static tmp[] values() {
        return (tmp[]) b.clone();
    }
}
