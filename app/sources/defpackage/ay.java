package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ay {
    public static final ay FULL_LIST;
    public static final ay INVITATION_EXPIRED;
    public static final ay ITEMS_REMOVED;
    public static final ay JOINED;
    public static final ay OWNERSHIP_TRANSFER;
    public static final /* synthetic */ ay[] b;
    public static final /* synthetic */ yra c;

    static {
        ay ayVar = new ay("JOINED", 0);
        JOINED = ayVar;
        ay ayVar2 = new ay("OWNERSHIP_TRANSFER", 1);
        OWNERSHIP_TRANSFER = ayVar2;
        ay ayVar3 = new ay("ITEMS_REMOVED", 2);
        ITEMS_REMOVED = ayVar3;
        ay ayVar4 = new ay("INVITATION_EXPIRED", 3);
        INVITATION_EXPIRED = ayVar4;
        ay ayVar5 = new ay("FULL_LIST", 4);
        FULL_LIST = ayVar5;
        ay[] ayVarArr = {ayVar, ayVar2, ayVar3, ayVar4, ayVar5};
        b = ayVarArr;
        c = new yra(ayVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ay valueOf(String str) {
        return (ay) Enum.valueOf(ay.class, str);
    }

    public static ay[] values() {
        return (ay[]) b.clone();
    }
}
