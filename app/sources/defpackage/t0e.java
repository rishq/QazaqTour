package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t0e {
    public static final t0e ON_CONFIGURE;
    public static final t0e ON_CREATE;
    public static final t0e ON_DOWNGRADE;
    public static final t0e ON_OPEN;
    public static final t0e ON_UPGRADE;
    public static final /* synthetic */ t0e[] b;
    public static final /* synthetic */ yra c;

    static {
        t0e t0eVar = new t0e("ON_CONFIGURE", 0);
        ON_CONFIGURE = t0eVar;
        t0e t0eVar2 = new t0e("ON_CREATE", 1);
        ON_CREATE = t0eVar2;
        t0e t0eVar3 = new t0e("ON_UPGRADE", 2);
        ON_UPGRADE = t0eVar3;
        t0e t0eVar4 = new t0e("ON_DOWNGRADE", 3);
        ON_DOWNGRADE = t0eVar4;
        t0e t0eVar5 = new t0e("ON_OPEN", 4);
        ON_OPEN = t0eVar5;
        t0e[] t0eVarArr = {t0eVar, t0eVar2, t0eVar3, t0eVar4, t0eVar5};
        b = t0eVarArr;
        c = new yra(t0eVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static t0e valueOf(String str) {
        return (t0e) Enum.valueOf(t0e.class, str);
    }

    public static t0e[] values() {
        return (t0e[]) b.clone();
    }
}
