package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 be8[], still in use, count: 1, list:
  (r0v1 be8[]) from 0x002f: CONSTRUCTOR (r0v1 be8[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:48) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class be8 {
    Month(R.string.progress_date_selection_option_month),
    Year(R.string.progress_date_selection_option_year),
    All(R.string.progress_date_selection_option_all);

    public static final ae8 Companion = new ae8();
    public static final tfg c;
    public static final /* synthetic */ yra e;
    public final int b;

    static {
        e = new yra(new be8[]{r0, r1, r2});
        be8[] be8VarArrValues = values();
        ArrayList arrayList = new ArrayList(be8VarArrValues.length);
        for (be8 be8Var : be8VarArrValues) {
            arrayList.add(new mbv(new bpy(be8Var.b)));
        }
        c = isg.c0(arrayList);
    }

    public be8(int i) {
        super(str, i);
        this.b = i;
    }

    public static wra getEntries() {
        return e;
    }

    public static be8 valueOf(String str) {
        return (be8) Enum.valueOf(be8.class, str);
    }

    public static be8[] values() {
        return (be8[]) d.clone();
    }

    public final int getLabel() {
        return this.b;
    }
}
