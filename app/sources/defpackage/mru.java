package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mru {
    public static final mru Explore;
    public static final mru PlusUpsell;
    public static final mru RequestReminder;
    public static final /* synthetic */ mru[] b;
    public static final /* synthetic */ yra c;

    static {
        mru mruVar = new mru("Explore", 0);
        Explore = mruVar;
        mru mruVar2 = new mru("PlusUpsell", 1);
        PlusUpsell = mruVar2;
        mru mruVar3 = new mru("RequestReminder", 2);
        RequestReminder = mruVar3;
        mru[] mruVarArr = {mruVar, mruVar2, mruVar3};
        b = mruVarArr;
        c = new yra(mruVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mru valueOf(String str) {
        return (mru) Enum.valueOf(mru.class, str);
    }

    public static mru[] values() {
        return (mru[]) b.clone();
    }
}
