package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zok {
    public static final zok Height;
    public static final zok Width;
    public static final /* synthetic */ zok[] b;
    public static final /* synthetic */ yra c;

    static {
        zok zokVar = new zok("Width", 0);
        Width = zokVar;
        zok zokVar2 = new zok("Height", 1);
        Height = zokVar2;
        zok[] zokVarArr = {zokVar, zokVar2};
        b = zokVarArr;
        c = new yra(zokVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static zok valueOf(String str) {
        return (zok) Enum.valueOf(zok.class, str);
    }

    public static zok[] values() {
        return (zok[]) b.clone();
    }
}
