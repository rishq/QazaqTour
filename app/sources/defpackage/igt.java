package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 igt[], still in use, count: 1, list:
  (r0v1 igt[]) from 0x0035: CONSTRUCTOR (r0v1 igt[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:54) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class igt {
    UPDATE_REVIEW(Integer.valueOf(R.string.recording_details_edit_review)),
    ADD_REVIEW(Integer.valueOf(R.string.recording_details_write_review)),
    HIDE(null);

    public static final /* synthetic */ yra d;
    public final Integer b;

    static {
        d = new yra(igtVarArr);
    }

    public igt(Integer num) {
        super(str, i);
        this.b = num;
    }

    public static wra getEntries() {
        return d;
    }

    public static igt valueOf(String str) {
        return (igt) Enum.valueOf(igt.class, str);
    }

    public static igt[] values() {
        return (igt[]) c.clone();
    }

    public final Integer getLabel() {
        return this.b;
    }

    public final boolean getShow() {
        return this.b != null;
    }
}
