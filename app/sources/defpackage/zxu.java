package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zxu {
    public static final zxu SCRIM_DARK;
    public static final zxu SCRIM_LIGHT;
    public static final zxu TRANSPARENT;
    public static final /* synthetic */ zxu[] b;
    public static final /* synthetic */ yra c;

    static {
        zxu zxuVar = new zxu("TRANSPARENT", 0);
        TRANSPARENT = zxuVar;
        zxu zxuVar2 = new zxu("SCRIM_LIGHT", 1);
        SCRIM_LIGHT = zxuVar2;
        zxu zxuVar3 = new zxu("SCRIM_DARK", 2);
        SCRIM_DARK = zxuVar3;
        zxu[] zxuVarArr = {zxuVar, zxuVar2, zxuVar3};
        b = zxuVarArr;
        c = new yra(zxuVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static zxu valueOf(String str) {
        return (zxu) Enum.valueOf(zxu.class, str);
    }

    public static zxu[] values() {
        return (zxu[]) b.clone();
    }
}
