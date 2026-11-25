package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mce {
    public static final mce Accent;
    public static final mce Transparent;
    public static final /* synthetic */ mce[] b;
    public static final /* synthetic */ yra c;

    static {
        mce mceVar = new mce("Accent", 0);
        Accent = mceVar;
        mce mceVar2 = new mce("Transparent", 1);
        Transparent = mceVar2;
        mce[] mceVarArr = {mceVar, mceVar2};
        b = mceVarArr;
        c = new yra(mceVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mce valueOf(String str) {
        return (mce) Enum.valueOf(mce.class, str);
    }

    public static mce[] values() {
        return (mce[]) b.clone();
    }
}
