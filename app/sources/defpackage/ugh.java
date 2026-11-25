package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ugh {
    public static final ugh GRAPHICS_LAYER;
    public static final ugh SCALE;
    public static final /* synthetic */ ugh[] b;
    public static final /* synthetic */ yra c;

    static {
        ugh ughVar = new ugh("GRAPHICS_LAYER", 0);
        GRAPHICS_LAYER = ughVar;
        ugh ughVar2 = new ugh("SCALE", 1);
        SCALE = ughVar2;
        ugh[] ughVarArr = {ughVar, ughVar2};
        b = ughVarArr;
        c = new yra(ughVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ugh valueOf(String str) {
        return (ugh) Enum.valueOf(ugh.class, str);
    }

    public static ugh[] values() {
        return (ugh[]) b.clone();
    }
}
