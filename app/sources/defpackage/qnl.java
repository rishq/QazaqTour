package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class qnl {
    public static final qnl Activities;
    public static final qnl Areas;
    public static final pnl Companion;
    public static final qnl Completed;
    public static final qnl DownloadedMaps;
    public static final qnl Invites;
    public static final qnl Lists;
    public static final qnl Parks;
    public static final qnl SavedTabDownloads;
    public static final xvh b;
    public static final /* synthetic */ qnl[] c;
    public static final /* synthetic */ yra d;

    static {
        qnl qnlVar = new qnl("Lists", 0);
        Lists = qnlVar;
        qnl qnlVar2 = new qnl("DownloadedMaps", 1);
        DownloadedMaps = qnlVar2;
        qnl qnlVar3 = new qnl("Activities", 2);
        Activities = qnlVar3;
        qnl qnlVar4 = new qnl("Completed", 3);
        Completed = qnlVar4;
        qnl qnlVar5 = new qnl("Parks", 4);
        Parks = qnlVar5;
        qnl qnlVar6 = new qnl("Areas", 5);
        Areas = qnlVar6;
        qnl qnlVar7 = new qnl("SavedTabDownloads", 6);
        SavedTabDownloads = qnlVar7;
        qnl qnlVar8 = new qnl("Invites", 7);
        Invites = qnlVar8;
        qnl[] qnlVarArr = {qnlVar, qnlVar2, qnlVar3, qnlVar4, qnlVar5, qnlVar6, qnlVar7, qnlVar8};
        c = qnlVarArr;
        d = new yra(qnlVarArr);
        Companion = new pnl();
        b = myh.a(f2i.PUBLICATION, new guk((byte) 17));
    }

    public static wra getEntries() {
        return d;
    }

    public static qnl valueOf(String str) {
        return (qnl) Enum.valueOf(qnl.class, str);
    }

    public static qnl[] values() {
        return (qnl[]) c.clone();
    }
}
