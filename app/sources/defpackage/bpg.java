package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bpg {
    public static final bpg ChallengeActivityCard;
    public static final bpg DeepLink;
    public static final bpg ForYou;
    public static final bpg Membership;
    public static final bpg Saved;
    public static final bpg SearchResults;
    public static final /* synthetic */ bpg[] b;
    public static final /* synthetic */ yra c;

    static {
        bpg bpgVar = new bpg("ForYou", 0);
        ForYou = bpgVar;
        bpg bpgVar2 = new bpg("SearchResults", 1);
        SearchResults = bpgVar2;
        bpg bpgVar3 = new bpg("DeepLink", 2);
        DeepLink = bpgVar3;
        bpg bpgVar4 = new bpg("Saved", 3);
        Saved = bpgVar4;
        bpg bpgVar5 = new bpg("ChallengeActivityCard", 4);
        ChallengeActivityCard = bpgVar5;
        bpg bpgVar6 = new bpg("Membership", 5);
        Membership = bpgVar6;
        bpg[] bpgVarArr = {bpgVar, bpgVar2, bpgVar3, bpgVar4, bpgVar5, bpgVar6};
        b = bpgVarArr;
        c = new yra(bpgVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bpg valueOf(String str) {
        return (bpg) Enum.valueOf(bpg.class, str);
    }

    public static bpg[] values() {
        return (bpg[]) b.clone();
    }
}
