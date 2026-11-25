package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 wo9[], still in use, count: 1, list:
  (r0v1 wo9[]) from 0x002f: CONSTRUCTOR (r0v1 wo9[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:48) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class wo9 {
    RecentlyAdded(R.string.saved_tab_downloads_sort_recently_added),
    Closest(R.string.saved_tab_downloads_sort_closest),
    Name(R.string.saved_tab_downloads_sort_name);

    public static final /* synthetic */ yra d;
    public final int b;

    static {
        d = new yra(wo9VarArr);
    }

    public wo9(int i) {
        super(str, i);
        this.b = i;
    }

    public static wra getEntries() {
        return d;
    }

    public static wo9 valueOf(String str) {
        return (wo9) Enum.valueOf(wo9.class, str);
    }

    public static wo9[] values() {
        return (wo9[]) c.clone();
    }

    public final int getLabel() {
        return this.b;
    }
}
