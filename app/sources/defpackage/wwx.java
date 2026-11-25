package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wwx {
    public static final wwx DOWN;
    public static final wwx NONE;
    public static final wwx UP;
    public static final /* synthetic */ wwx[] b;
    public static final /* synthetic */ yra c;

    static {
        wwx wwxVar = new wwx("UP", 0);
        UP = wwxVar;
        wwx wwxVar2 = new wwx("DOWN", 1);
        DOWN = wwxVar2;
        wwx wwxVar3 = new wwx("NONE", 2);
        NONE = wwxVar3;
        wwx[] wwxVarArr = {wwxVar, wwxVar2, wwxVar3};
        b = wwxVarArr;
        c = new yra(wwxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static wwx valueOf(String str) {
        return (wwx) Enum.valueOf(wwx.class, str);
    }

    public static wwx[] values() {
        return (wwx[]) b.clone();
    }
}
