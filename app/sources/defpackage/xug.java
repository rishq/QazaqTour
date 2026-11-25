package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xug {
    public static final xug ACTIVE;
    public static final xug CRASH_RECEIVED;
    public static final xug SEALED;
    public static final /* synthetic */ xug[] b;
    public static final /* synthetic */ yra c;

    static {
        xug xugVar = new xug("ACTIVE", 0);
        ACTIVE = xugVar;
        xug xugVar2 = new xug("CRASH_RECEIVED", 1);
        CRASH_RECEIVED = xugVar2;
        xug xugVar3 = new xug("SEALED", 2);
        SEALED = xugVar3;
        xug[] xugVarArr = {xugVar, xugVar2, xugVar3};
        b = xugVarArr;
        c = new yra(xugVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xug valueOf(String str) {
        return (xug) Enum.valueOf(xug.class, str);
    }

    public static xug[] values() {
        return (xug[]) b.clone();
    }
}
