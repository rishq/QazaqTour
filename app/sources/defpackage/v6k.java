package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v6k {
    public static final v6k LayerMenuInteraction;
    public static final v6k UiHostAutoTrigger;
    public static final /* synthetic */ v6k[] b;
    public static final /* synthetic */ yra c;

    static {
        v6k v6kVar = new v6k("LayerMenuInteraction", 0);
        LayerMenuInteraction = v6kVar;
        v6k v6kVar2 = new v6k("UiHostAutoTrigger", 1);
        UiHostAutoTrigger = v6kVar2;
        v6k[] v6kVarArr = {v6kVar, v6kVar2};
        b = v6kVarArr;
        c = new yra(v6kVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static v6k valueOf(String str) {
        return (v6k) Enum.valueOf(v6k.class, str);
    }

    public static v6k[] values() {
        return (v6k[]) b.clone();
    }
}
