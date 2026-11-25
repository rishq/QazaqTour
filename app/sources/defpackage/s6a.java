package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s6a {
    public static final s6a Failure;
    public static final s6a Unknown;
    public static final s6a UserAbandon;
    public static final /* synthetic */ s6a[] b;
    public static final /* synthetic */ yra c;

    static {
        s6a s6aVar = new s6a("Unknown", 0);
        Unknown = s6aVar;
        s6a s6aVar2 = new s6a("Failure", 1);
        Failure = s6aVar2;
        s6a s6aVar3 = new s6a("UserAbandon", 2);
        UserAbandon = s6aVar3;
        s6a[] s6aVarArr = {s6aVar, s6aVar2, s6aVar3};
        b = s6aVarArr;
        c = new yra(s6aVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static s6a valueOf(String str) {
        return (s6a) Enum.valueOf(s6a.class, str);
    }

    public static s6a[] values() {
        return (s6a[]) b.clone();
    }

    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
