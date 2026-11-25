package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eso {
    public static final eso First;
    public static final eso Last;
    public static final eso Next;
    public static final eso Previous;
    public static final /* synthetic */ eso[] b;
    public static final /* synthetic */ yra c;

    static {
        eso esoVar = new eso("Previous", 0);
        Previous = esoVar;
        eso esoVar2 = new eso("Next", 1);
        Next = esoVar2;
        eso esoVar3 = new eso("First", 2);
        First = esoVar3;
        eso esoVar4 = new eso("Last", 3);
        Last = esoVar4;
        eso[] esoVarArr = {esoVar, esoVar2, esoVar3, esoVar4};
        b = esoVarArr;
        c = new yra(esoVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static eso valueOf(String str) {
        return (eso) Enum.valueOf(eso.class, str);
    }

    public static eso[] values() {
        return (eso[]) b.clone();
    }
}
