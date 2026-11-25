package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hzx {
    public static final hzx Indeterminate;
    public static final hzx SelfResolving;
    public static final hzx Terminal;
    public static final /* synthetic */ hzx[] b;
    public static final /* synthetic */ yra c;

    static {
        hzx hzxVar = new hzx("Terminal", 0);
        Terminal = hzxVar;
        hzx hzxVar2 = new hzx("SelfResolving", 1);
        SelfResolving = hzxVar2;
        hzx hzxVar3 = new hzx("Indeterminate", 2);
        Indeterminate = hzxVar3;
        hzx[] hzxVarArr = {hzxVar, hzxVar2, hzxVar3};
        b = hzxVarArr;
        c = new yra(hzxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static hzx valueOf(String str) {
        return (hzx) Enum.valueOf(hzx.class, str);
    }

    public static hzx[] values() {
        return (hzx[]) b.clone();
    }
}
