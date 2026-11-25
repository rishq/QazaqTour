package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d2w {
    public static final d2w FACEBOOK;
    public static final d2w INSTAGRAM;
    public static final d2w MESSAGES;
    public static final d2w NATIVE_PICKER;
    public static final d2w TIKTOK;
    public static final /* synthetic */ d2w[] b;
    public static final /* synthetic */ yra c;

    static {
        d2w d2wVar = new d2w("FACEBOOK", 0);
        FACEBOOK = d2wVar;
        d2w d2wVar2 = new d2w("INSTAGRAM", 1);
        INSTAGRAM = d2wVar2;
        d2w d2wVar3 = new d2w("MESSAGES", 2);
        MESSAGES = d2wVar3;
        d2w d2wVar4 = new d2w("NATIVE_PICKER", 3);
        NATIVE_PICKER = d2wVar4;
        d2w d2wVar5 = new d2w("TIKTOK", 4);
        TIKTOK = d2wVar5;
        d2w[] d2wVarArr = {d2wVar, d2wVar2, d2wVar3, d2wVar4, d2wVar5};
        b = d2wVarArr;
        c = new yra(d2wVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static d2w valueOf(String str) {
        return (d2w) Enum.valueOf(d2w.class, str);
    }

    public static d2w[] values() {
        return (d2w[]) b.clone();
    }
}
