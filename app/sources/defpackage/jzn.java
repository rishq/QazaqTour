package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jzn {
    public static final jzn ADD;
    public static final jzn NO_OP;
    public static final jzn REMOVE;
    public static final /* synthetic */ jzn[] b;
    public static final /* synthetic */ yra c;

    static {
        jzn jznVar = new jzn("NO_OP", 0);
        NO_OP = jznVar;
        jzn jznVar2 = new jzn("ADD", 1);
        ADD = jznVar2;
        jzn jznVar3 = new jzn("REMOVE", 2);
        REMOVE = jznVar3;
        jzn[] jznVarArr = {jznVar, jznVar2, jznVar3};
        b = jznVarArr;
        c = new yra(jznVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static jzn valueOf(String str) {
        return (jzn) Enum.valueOf(jzn.class, str);
    }

    public static jzn[] values() {
        return (jzn[]) b.clone();
    }
}
