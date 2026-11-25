package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hbu {
    public static final hbu Less;
    public static final hbu More;
    public static final /* synthetic */ hbu[] b;
    public static final /* synthetic */ yra c;

    static {
        hbu hbuVar = new hbu("More", 0);
        More = hbuVar;
        hbu hbuVar2 = new hbu("Less", 1);
        Less = hbuVar2;
        hbu[] hbuVarArr = {hbuVar, hbuVar2};
        b = hbuVarArr;
        c = new yra(hbuVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static hbu valueOf(String str) {
        return (hbu) Enum.valueOf(hbu.class, str);
    }

    public static hbu[] values() {
        return (hbu[]) b.clone();
    }
}
