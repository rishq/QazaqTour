package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nxy {
    public static final nxy AUTH_ERROR;
    public static final nxy BAD_CONFIG;
    public static final nxy OK;
    public static final /* synthetic */ nxy[] b;

    static {
        nxy nxyVar = new nxy("OK", 0);
        OK = nxyVar;
        nxy nxyVar2 = new nxy("BAD_CONFIG", 1);
        BAD_CONFIG = nxyVar2;
        nxy nxyVar3 = new nxy("AUTH_ERROR", 2);
        AUTH_ERROR = nxyVar3;
        b = new nxy[]{nxyVar, nxyVar2, nxyVar3};
    }

    public static nxy valueOf(String str) {
        return (nxy) Enum.valueOf(nxy.class, str);
    }

    public static nxy[] values() {
        return (nxy[]) b.clone();
    }
}
