package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jww {
    public static final jww ADDING;
    public static final jww NONE;
    public static final jww REMOVING;
    public static final /* synthetic */ jww[] b;

    static {
        jww jwwVar = new jww("NONE", 0);
        NONE = jwwVar;
        jww jwwVar2 = new jww("ADDING", 1);
        ADDING = jwwVar2;
        jww jwwVar3 = new jww("REMOVING", 2);
        REMOVING = jwwVar3;
        b = new jww[]{jwwVar, jwwVar2, jwwVar3};
    }

    public static jww valueOf(String str) {
        return (jww) Enum.valueOf(jww.class, str);
    }

    public static jww[] values() {
        return (jww[]) b.clone();
    }
}
