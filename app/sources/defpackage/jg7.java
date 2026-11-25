package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 jg7[], still in use, count: 1, list:
  (r0v1 jg7[]) from 0x00a9: CONSTRUCTOR (r0v1 jg7[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:170) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jg7 implements eaz {
    EditorStatsLoading("android_editor_stats_loading"),
    SmartTapAddFirstRouteHandle("android_byot_first_smart_tap_time_to_render_handle"),
    FreeDrawAddFirstRouteHandle("android_byot_first_free_draw_time_to_render_handle"),
    FreeDrawAddFirstPath("android_byot_first_path_free_draw_time_to_render_handle"),
    SmartDrawAddFirstRouteHandle("android_byot_first_smart_draw_time_to_render_handle"),
    SmartDrawAddFirstPath("android_byot_first_path_smart_draw_time_to_render_handle"),
    SmartTapToAddRouteHandle("android_byot_smart_tap_time_to_draw"),
    FreeDrawTapToAddRouteHandle("android_byot_free_draw_tap_time_to_draw"),
    FreeDrawAddPathToRoute("android_byot_free_draw_time_to_draw"),
    SmartDrawTapToAddRouteHandle("android_byot_smart_draw_tap_time_to_draw"),
    SmartDrawAddPathToRoute("android_byot_smart_draw_time_to_draw"),
    DragHandle("android_byot_drag_handle_time_to_draw"),
    EditorSaveRoute("android_byot_time_to_save");

    public static final /* synthetic */ yra e;
    public final String b;
    public Set c;

    static {
        e = new yra(jg7VarArr);
    }

    public jg7(String str) {
        super(str, i);
        this.b = str;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        nn3.Companion.getClass();
        if (mn3.a() != nn3.Prod) {
            linkedHashSet.add(gjk.s);
        }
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

    public static jg7 valueOf(String str) {
        return (jg7) Enum.valueOf(jg7.class, str);
    }

    public static jg7[] values() {
        return (jg7[]) d.clone();
    }

    @Override // defpackage.eaz
    public /* bridge */ ruw asSpanRoot() {
        return super.asSpanRoot();
    }

    @Override // defpackage.eaz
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
}
