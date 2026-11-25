package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class ykb implements eaz {
    public static final ykb FirstGpsLocationReport;
    public static final ykb FromAppLaunchTimeToInteractive;
    public static final ykb FromHomepageLaunchTimeToInteractive;
    public static final ykb SearchSelectionToResults;
    public static final ykb TrailMiniCardDisplayedToPolylineDrawn;
    public static final ykb TrailPinSelectionToPolylineDrawn;
    public static final /* synthetic */ ykb[] d;
    public static final /* synthetic */ yra e;
    public final String b;
    public Set c;

    static {
        ykb ykbVar = new ykb("FromAppLaunchTimeToInteractive", 0, "explore_tti");
        FromAppLaunchTimeToInteractive = ykbVar;
        ykb ykbVar2 = new ykb("FromHomepageLaunchTimeToInteractive", 1, "explore_from_homepage_launch_tti");
        FromHomepageLaunchTimeToInteractive = ykbVar2;
        ykb ykbVar3 = new ykb() { // from class: xkb
            public final long f;

            {
                vu9 vu9Var = wu9.c;
                this.f = bb20.G0(5, cv9.SECONDS);
            }

            @Override // defpackage.ykb, defpackage.eaz
            /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
            public final wu9 mo13getExpectedDurationFghU774() {
                return new wu9(this.f);
            }
        };
        FirstGpsLocationReport = ykbVar3;
        ykb ykbVar4 = new ykb("SearchSelectionToResults", 3, "explore_text_search_selection_search_results_tti");
        SearchSelectionToResults = ykbVar4;
        ykb ykbVar5 = new ykb("TrailPinSelectionToPolylineDrawn", 4, "explore_trail_pin_selection_to_polyline_drawn");
        TrailPinSelectionToPolylineDrawn = ykbVar5;
        ykb ykbVar6 = new ykb("TrailMiniCardDisplayedToPolylineDrawn", 5, "explore_trail_mini_card_displayed_to_polyline_drawn");
        TrailMiniCardDisplayedToPolylineDrawn = ykbVar6;
        ykb[] ykbVarArr = {ykbVar, ykbVar2, ykbVar3, ykbVar4, ykbVar5, ykbVar6};
        d = ykbVarArr;
        e = new yra(ykbVarArr);
    }

    public ykb(String str, int i, String str2) {
        super(str, i);
        this.b = str2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(e3o.t);
        linkedHashSet.add(evg.u);
        linkedHashSet.add(w2l.t);
        linkedHashSet.add(fb20.r);
        linkedHashSet.add(s2l.u);
        this.c = linkedHashSet;
    }

    public static wra getEntries() {
        return e;
    }

    public static ykb valueOf(String str) {
        return (ykb) Enum.valueOf(ykb.class, str);
    }

    public static ykb[] values() {
        return (ykb[]) d.clone();
    }

    @Override // defpackage.eaz
    public /* bridge */ ruw asSpanRoot() {
        return super.asSpanRoot();
    }

    /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
    public /* bridge */ wu9 mo13getExpectedDurationFghU774() {
        return null;
    }

    @Override // defpackage.eaz
    public String getId() {
        return this.b;
    }

    @Override // defpackage.eaz
    public /* bridge */ int getInstance() {
        return 0;
    }

    @Override // defpackage.eaz
    public Set<nfy> getTargets() {
        return this.c;
    }

    public void setTargets(Set<? extends nfy> set) {
        set.getClass();
        this.c = set;
    }

    @Override // defpackage.eaz
    public /* bridge */ void startWith(ofy ofyVar, Function1<? super laz, Unit> function1) throws Exception {
        super.startWith(ofyVar, function1);
    }

    public /* synthetic */ ykb(String str, int i, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2);
    }
}
