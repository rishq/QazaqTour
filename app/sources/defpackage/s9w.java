package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s9w {
    public static final s9w Accessibility;
    public static final s9w Contact;
    public static final s9w Facilities;
    public static final s9w FirstDescription;
    public static final s9w GettingThere;
    public static final s9w SecondDescription;
    public static final s9w Tips;
    public static final /* synthetic */ s9w[] b;
    public static final /* synthetic */ yra c;

    static {
        s9w s9wVar = new s9w("FirstDescription", 0);
        FirstDescription = s9wVar;
        s9w s9wVar2 = new s9w("SecondDescription", 1);
        SecondDescription = s9wVar2;
        s9w s9wVar3 = new s9w("Contact", 2);
        Contact = s9wVar3;
        s9w s9wVar4 = new s9w("Facilities", 3);
        Facilities = s9wVar4;
        s9w s9wVar5 = new s9w("GettingThere", 4);
        GettingThere = s9wVar5;
        s9w s9wVar6 = new s9w("Tips", 5);
        Tips = s9wVar6;
        s9w s9wVar7 = new s9w("Accessibility", 6);
        Accessibility = s9wVar7;
        s9w[] s9wVarArr = {s9wVar, s9wVar2, s9wVar3, s9wVar4, s9wVar5, s9wVar6, s9wVar7};
        b = s9wVarArr;
        c = new yra(s9wVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static s9w valueOf(String str) {
        return (s9w) Enum.valueOf(s9w.class, str);
    }

    public static s9w[] values() {
        return (s9w[]) b.clone();
    }
}
