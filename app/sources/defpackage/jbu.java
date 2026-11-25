package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jbu {
    public static final jbu Gravel;
    public static final jbu Natural;
    public static final jbu Paved;
    public static final /* synthetic */ jbu[] b;
    public static final /* synthetic */ yra c;

    static {
        jbu jbuVar = new jbu("Paved", 0);
        Paved = jbuVar;
        jbu jbuVar2 = new jbu("Gravel", 1);
        Gravel = jbuVar2;
        jbu jbuVar3 = new jbu("Natural", 2);
        Natural = jbuVar3;
        jbu[] jbuVarArr = {jbuVar, jbuVar2, jbuVar3};
        b = jbuVarArr;
        c = new yra(jbuVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static jbu valueOf(String str) {
        return (jbu) Enum.valueOf(jbu.class, str);
    }

    public static jbu[] values() {
        return (jbu[]) b.clone();
    }
}
