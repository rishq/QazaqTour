package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class j1u {
    public static final i1u Companion;
    public static final j1u DEFAULT;
    public static final j1u DEFAULT_WITH_OFFSET;
    public static final j1u END;
    public static final j1u OUT_AND_BACK;
    public static final j1u START;
    public static final xvh b;
    public static final /* synthetic */ j1u[] c;
    public static final /* synthetic */ yra d;

    static {
        j1u j1uVar = new j1u("DEFAULT", 0);
        DEFAULT = j1uVar;
        j1u j1uVar2 = new j1u("DEFAULT_WITH_OFFSET", 1);
        DEFAULT_WITH_OFFSET = j1uVar2;
        j1u j1uVar3 = new j1u("START", 2);
        START = j1uVar3;
        j1u j1uVar4 = new j1u("END", 3);
        END = j1uVar4;
        j1u j1uVar5 = new j1u("OUT_AND_BACK", 4);
        OUT_AND_BACK = j1uVar5;
        j1u[] j1uVarArr = {j1uVar, j1uVar2, j1uVar3, j1uVar4, j1uVar5};
        c = j1uVarArr;
        d = new yra(j1uVarArr);
        Companion = new i1u();
        b = myh.a(f2i.PUBLICATION, new lws((byte) 23));
    }

    public static wra getEntries() {
        return d;
    }

    public static j1u valueOf(String str) {
        return (j1u) Enum.valueOf(j1u.class, str);
    }

    public static j1u[] values() {
        return (j1u[]) c.clone();
    }
}
