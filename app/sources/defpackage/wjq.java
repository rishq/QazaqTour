package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.List;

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
public final class wjq {
    public static final wjq Community;
    public static final wjq DownloadMaps;
    public static final wjq Navigate;
    public static final wjq Plan;
    public static final wjq Search;
    public static final wjq ThreeDMaps;
    public static final wjq TrailFlyovers;
    public static final wjq WrongTurnAlerts;
    public static final /* synthetic */ wjq[] g;
    public static final /* synthetic */ yra h;
    public final String b;
    public final hg20 c;
    public final int d;
    public final int e;
    public final List f;

    static {
        String str = "ThreeDMaps";
        wjq wjqVar = new wjq(str, 0, "profile_3d_maps_video_url", 2131232650, mbj.d0(ikq.ThreeDMaps), iz4.j(Integer.valueOf(R.string.plus_ed_detail_three_d_step1), Integer.valueOf(R.string.plus_ed_detail_three_d_step2), Integer.valueOf(R.string.plus_ed_detail_three_d_step3)));
        ThreeDMaps = wjqVar;
        String str2 = "TrailFlyovers";
        wjq wjqVar2 = new wjq(str2, 1, "profile_trail_preview_video_url", 2131232656, mbj.d0(ikq.TrailFlyovers), iz4.j(Integer.valueOf(R.string.plus_ed_detail_trial_flyovers_step1), Integer.valueOf(R.string.plus_ed_detail_trial_flyovers_step2), Integer.valueOf(R.string.plus_ed_detail_trial_flyovers_step3)));
        TrailFlyovers = wjqVar2;
        String str3 = "DownloadMaps";
        wjq wjqVar3 = new wjq(str3, 2, "profile_offline_maps_video_url", 2131232654, mbj.d0(ikq.DownloadMaps), iz4.j(Integer.valueOf(R.string.plus_ed_detail_download_maps_step1), Integer.valueOf(R.string.plus_ed_detail_download_maps_step2), Integer.valueOf(R.string.plus_ed_detail_download_maps_step3)));
        DownloadMaps = wjqVar3;
        String str4 = "WrongTurnAlerts";
        wjq wjqVar4 = new wjq(str4, 3, "profile_wrong_turn_video_url", 2131232657, mbj.d0(ikq.WrongTurnAlerts), iz4.j(Integer.valueOf(R.string.plus_ed_detail_wrong_turn_step1), Integer.valueOf(R.string.plus_ed_detail_wrong_turn_step2), Integer.valueOf(R.string.plus_ed_detail_wrong_turn_step3)));
        WrongTurnAlerts = wjqVar4;
        String str5 = "Search";
        wjq wjqVar5 = new wjq(str5, 4, "profile_explore_video_url", 2131232652, mbj.d0(ikq.Search), iz4.j(Integer.valueOf(R.string.plus_ed_detail_search_step1), Integer.valueOf(R.string.plus_ed_detail_search_step2), Integer.valueOf(R.string.plus_ed_detail_search_step3)));
        Search = wjqVar5;
        hg20 hg20Var = hg20.Top;
        wjq wjqVar6 = new wjq("Plan", 5, "profile_saved_video_url", hg20Var, 2131232655, mbj.d0(ikq.Plan), iz4.j(Integer.valueOf(R.string.plus_ed_detail_plan_step1), Integer.valueOf(R.string.plus_ed_detail_plan_step2), Integer.valueOf(R.string.plus_ed_detail_plan_step3)));
        Plan = wjqVar6;
        wjq wjqVar7 = new wjq("Navigate", 6, "profile_navigator_video_url", hg20Var, 2131232653, mbj.d0(ikq.Navigate), iz4.j(Integer.valueOf(R.string.plus_ed_detail_navigate_step1), Integer.valueOf(R.string.plus_ed_detail_navigate_step2), Integer.valueOf(R.string.plus_ed_detail_navigate_step3)));
        Navigate = wjqVar7;
        String str6 = "Community";
        wjq wjqVar8 = new wjq(str6, 7, "profile_community_video_url", 2131232651, mbj.d0(ikq.Community), iz4.j(Integer.valueOf(R.string.plus_ed_detail_community_step1), Integer.valueOf(R.string.plus_ed_detail_community_step2), Integer.valueOf(R.string.plus_ed_detail_community_step3)));
        Community = wjqVar8;
        wjq[] wjqVarArr = {wjqVar, wjqVar2, wjqVar3, wjqVar4, wjqVar5, wjqVar6, wjqVar7, wjqVar8};
        g = wjqVarArr;
        h = new yra(wjqVarArr);
    }

    public wjq(String str, int i, String str2, hg20 hg20Var, int i2, int i3, List list) {
        super(str, i);
        this.b = str2;
        this.c = hg20Var;
        this.d = i2;
        this.e = i3;
        this.f = list;
    }

    public static wra getEntries() {
        return h;
    }

    public static wjq valueOf(String str) {
        return (wjq) Enum.valueOf(wjq.class, str);
    }

    public static wjq[] values() {
        return (wjq[]) g.clone();
    }

    public final int getPlaceholderImageRes() {
        return this.d;
    }

    public final List<Integer> getStepsResIds() {
        return this.f;
    }

    public final int getTitleRes() {
        return this.e;
    }

    public final hg20 getVideoAnchorPosition() {
        return this.c;
    }

    public final String getVideoRemoteConfigKey() {
        return this.b;
    }

    public /* synthetic */ wjq(String str, int i, String str2, int i2, int i3, List list) {
        this(str, i, str2, hg20.Bottom, i2, i3, list);
    }
}
