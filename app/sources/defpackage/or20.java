package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 or20[], still in use, count: 1, list:
  (r0v1 or20[]) from 0x002a: CONSTRUCTOR (r0v1 or20[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:43) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes4.dex */
public final class or20 {
    Adding(Integer.valueOf(R.string.custom_route_waypoints_category_add_subtitle), "Adding"),
    Editing(null, "Editing");

    public static final /* synthetic */ yra e;
    public final int b;
    public final Integer c;

    static {
        e = new yra(or20VarArr);
    }

    public or20(Integer num, String str) {
        super(str, i);
        this.b = i;
        this.c = num;
    }

    public static wra getEntries() {
        return e;
    }

    public static or20 valueOf(String str) {
        return (or20) Enum.valueOf(or20.class, str);
    }

    public static or20[] values() {
        return (or20[]) d.clone();
    }

    public final Integer getCategoryPickerSubtitle() {
        return this.c;
    }

    public final int getCategoryPickerTitle() {
        return this.b;
    }
}
