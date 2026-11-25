package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 la7[], still in use, count: 1, list:
  (r0v1 la7[]) from 0x005c: CONSTRUCTOR (r0v1 la7[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:93) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class la7 implements oa7 {
    DeleteCustomRoute(new bpy(R.string.custom_route_details_delete_route_dialog_title), new bpy(R.string.custom_route_details_delete_route_dialog_description), new bpy(R.string.delete), new bpy(R.string.keep)),
    ChangePrivacyLevel(new bpy(R.string.custom_route_details_change_privacy_dialog_title), new bpy(R.string.custom_route_details_change_privacy_dialog_description), new bpy(R.string.custom_route_details_change_privacy_dialog_change_privacy_level_cta), new bpy(R.string.cancel));

    public static final /* synthetic */ yra g;
    public final bpy b;
    public final bpy c;
    public final bpy d;
    public final bpy e;

    static {
        g = new yra(la7VarArr);
    }

    public la7(bpy bpyVar, bpy bpyVar2, bpy bpyVar3, bpy bpyVar4) {
        super(str, i);
        this.b = bpyVar;
        this.c = bpyVar2;
        this.d = bpyVar3;
        this.e = bpyVar4;
    }

    public static wra getEntries() {
        return g;
    }

    public static la7 valueOf(String str) {
        return (la7) Enum.valueOf(la7.class, str);
    }

    public static la7[] values() {
        return (la7[]) f.clone();
    }

    public final cpy getDescription() {
        return this.c;
    }

    public final cpy getPrimaryButtonText() {
        return this.d;
    }

    public final cpy getSecondaryButtonText() {
        return this.e;
    }

    public final cpy getTitle() {
        return this.b;
    }
}
