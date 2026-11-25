package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'ThreeDMaps' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ujq {
    public static final ujq Community;
    public static final ujq DownloadMaps;
    public static final ujq Navigate;
    public static final ujq Plan;
    public static final ujq Search;
    public static final ujq ThreeDMaps;
    public static final ujq TrailFlyovers;
    public static final ujq WrongTurnAlerts;
    public static final /* synthetic */ ujq[] f;
    public static final /* synthetic */ yra g;
    public final ikq b;
    public final gkq c;
    public final fkq d;
    public final wjq e;

    static {
        ikq ikqVar = ikq.ThreeDMaps;
        gkq gkqVar = gkq.BePrepared;
        ujq ujqVar = new ujq("ThreeDMaps", 0, ikqVar, gkqVar, new fkq(mbj.d0(ikqVar), new dkq(2131232580), ikqVar.getKey()), wjq.ThreeDMaps);
        ThreeDMaps = ujqVar;
        ikq ikqVar2 = ikq.TrailFlyovers;
        ujq ujqVar2 = new ujq("TrailFlyovers", 1, ikqVar2, gkqVar, new fkq(mbj.d0(ikqVar2), new dkq(2131232582), ikqVar2.getKey()), wjq.TrailFlyovers);
        TrailFlyovers = ujqVar2;
        ikq ikqVar3 = ikq.DownloadMaps;
        gkq gkqVar2 = gkq.Navigate;
        ujq ujqVar3 = new ujq("DownloadMaps", 2, ikqVar3, gkqVar2, new fkq(mbj.d0(ikqVar3), new dkq(2131232581), ikqVar3.getKey()), wjq.DownloadMaps);
        DownloadMaps = ujqVar3;
        ikq ikqVar4 = ikq.WrongTurnAlerts;
        ujq ujqVar4 = new ujq("WrongTurnAlerts", 3, ikqVar4, gkqVar2, new fkq(mbj.d0(ikqVar4), new dkq(2131232583), ikqVar4.getKey()), wjq.WrongTurnAlerts);
        WrongTurnAlerts = ujqVar4;
        ikq ikqVar5 = ikq.Search;
        gkq gkqVar3 = gkq.Basics;
        ujq ujqVar5 = new ujq("Search", 4, ikqVar5, gkqVar3, new fkq(mbj.d0(ikqVar5), new ckq(R.drawable.ic_denali_search), ikqVar5.getKey()), wjq.Search);
        Search = ujqVar5;
        ikq ikqVar6 = ikq.Plan;
        ujq ujqVar6 = new ujq("Plan", 5, ikqVar6, gkqVar3, new fkq(mbj.d0(ikqVar6), new ckq(R.drawable.ic_denali_bookmark), ikqVar6.getKey()), wjq.Plan);
        Plan = ujqVar6;
        ikq ikqVar7 = ikq.Navigate;
        ujq ujqVar7 = new ujq("Navigate", 6, ikqVar7, gkqVar3, new fkq(mbj.d0(ikqVar7), new ckq(R.drawable.ic_denali_location), ikqVar7.getKey()), wjq.Navigate);
        Navigate = ujqVar7;
        ikq ikqVar8 = ikq.Community;
        ujq ujqVar8 = new ujq("Community", 7, ikqVar8, gkqVar3, new fkq(mbj.d0(ikqVar8), new ckq(R.drawable.ic_denali_community), ikqVar8.getKey()), wjq.Community);
        Community = ujqVar8;
        ujq[] ujqVarArr = {ujqVar, ujqVar2, ujqVar3, ujqVar4, ujqVar5, ujqVar6, ujqVar7, ujqVar8};
        f = ujqVarArr;
        g = new yra(ujqVarArr);
    }

    public ujq(String str, int i, ikq ikqVar, gkq gkqVar, fkq fkqVar, wjq wjqVar) {
        super(str, i);
        this.b = ikqVar;
        this.c = gkqVar;
        this.d = fkqVar;
        this.e = wjqVar;
    }

    public static wra getEntries() {
        return g;
    }

    public static ujq valueOf(String str) {
        return (ujq) Enum.valueOf(ujq.class, str);
    }

    public static ujq[] values() {
        return (ujq[]) f.clone();
    }

    public final wjq getDetailContent() {
        return this.e;
    }

    public final ikq getEducationTopic() {
        return this.b;
    }

    public final fkq getMenuContent() {
        return this.d;
    }

    public final gkq getSection() {
        return this.c;
    }
}
