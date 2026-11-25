package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ldn {
    public static final ldn NEXT;
    public static final ldn PREVIOUS;
    public static final ldn START;
    public static final /* synthetic */ ldn[] b;
    public static final /* synthetic */ yra c;

    static {
        ldn ldnVar = new ldn("START", 0);
        START = ldnVar;
        ldn ldnVar2 = new ldn("NEXT", 1);
        NEXT = ldnVar2;
        ldn ldnVar3 = new ldn("PREVIOUS", 2);
        PREVIOUS = ldnVar3;
        ldn[] ldnVarArr = {ldnVar, ldnVar2, ldnVar3};
        b = ldnVarArr;
        c = new yra(ldnVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ldn valueOf(String str) {
        return (ldn) Enum.valueOf(ldn.class, str);
    }

    public static ldn[] values() {
        return (ldn[]) b.clone();
    }
}
