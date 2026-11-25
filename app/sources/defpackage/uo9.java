package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 uo9[], still in use, count: 1, list:
  (r0v1 uo9[]) from 0x005c: CONSTRUCTOR (r0v1 uo9[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:93) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class uo9 {
    Trails(R.string.saved_tab_downloads_filter_trails, 2131232714, R.string.saved_downloaded_maps_null_pro_title, R.string.saved_tab_downloads_empty_trails_description_base, R.string.saved_tab_downloads_empty_trails_description_plus, R.string.explore_trails),
    Parks(R.string.saved_tab_parks, 2131232713, R.string.saved_parks_null_state_title, R.string.saved_downloaded_maps_null_free_message, R.string.saved_tab_downloads_empty_parks_description_plus, R.string.saved_parks_plus_null_state_cta),
    Areas(R.string.saved_tab_areas, 2131232712, R.string.download_area_null_state_title, R.string.download_area_null_state_description, R.string.saved_tab_downloads_empty_areas_description_plus, R.string.saved_tab_downloads_empty_cta_explore_areas);

    public static final /* synthetic */ yra i;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    static {
        i = new yra(uo9VarArr);
    }

    public uo9(int i2, int i3, int i4, int i5, int i6, int i7) {
        super(str, i);
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }

    public static wra getEntries() {
        return i;
    }

    public static uo9 valueOf(String str) {
        return (uo9) Enum.valueOf(uo9.class, str);
    }

    public static uo9[] values() {
        return (uo9[]) h.clone();
    }

    public final oru emptyState$feature_saved_tab_downloads_ui(boolean z, boolean z2, boolean z3, i1r i1rVar) {
        i1rVar.getClass();
        bpy bpyVar = new bpy(this.d);
        bpy bpyVar2 = new bpy(z ? this.f : this.e);
        nru nruVar = null;
        i1r i1rVar2 = !z ? i1rVar : null;
        if (z && z2) {
            nruVar = new nru(new bpy(this.g), mru.Explore, true);
        } else if (!z) {
            if (z2) {
                nruVar = new nru(new bpy(R.string.saved_tab_downloads_empty_cta_try_plus), mru.PlusUpsell, true);
            } else {
                nruVar = z3 ? new nru(new bpy(R.string.base_user_offline_sheet_cta), mru.RequestReminder, true) : new nru(new bpy(R.string.base_user_offline_sheet_sent), mru.RequestReminder, false);
            }
        }
        return new oru(this.c, bpyVar, bpyVar2, i1rVar2, nruVar);
    }

    public final int getLabel() {
        return this.b;
    }
}
