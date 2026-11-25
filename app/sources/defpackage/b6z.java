package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b6z {
    public static final b6z Accessibility;
    public static final b6z Contact;
    public static final b6z Description;
    public static final b6z Facilities;
    public static final b6z GettingThere;
    public static final b6z Tips;
    public static final /* synthetic */ b6z[] b;
    public static final /* synthetic */ yra c;

    static {
        b6z b6zVar = new b6z("Description", 0);
        Description = b6zVar;
        b6z b6zVar2 = new b6z("Contact", 1);
        Contact = b6zVar2;
        b6z b6zVar3 = new b6z("Facilities", 2);
        Facilities = b6zVar3;
        b6z b6zVar4 = new b6z("GettingThere", 3);
        GettingThere = b6zVar4;
        b6z b6zVar5 = new b6z("Tips", 4);
        Tips = b6zVar5;
        b6z b6zVar6 = new b6z("Accessibility", 5);
        Accessibility = b6zVar6;
        b6z[] b6zVarArr = {b6zVar, b6zVar2, b6zVar3, b6zVar4, b6zVar5, b6zVar6};
        b = b6zVarArr;
        c = new yra(b6zVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static b6z valueOf(String str) {
        return (b6z) Enum.valueOf(b6z.class, str);
    }

    public static b6z[] values() {
        return (b6z[]) b.clone();
    }
}
