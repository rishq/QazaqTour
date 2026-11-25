package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 qdo[], still in use, count: 1, list:
  (r0v1 qdo[]) from 0x0030: CONSTRUCTOR (r0v1 qdo[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:49) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class qdo {
    OBSERVATIONS(odo.INSTANCE, new bpy(R.string.outdoor_lens_observations_page_label)),
    LANDMARK(ndo.INSTANCE, new bpy(R.string.outdoor_lens_landmarks_page_label));

    public static final /* synthetic */ yra e;
    public final pdo b;
    public final bpy c;

    static {
        e = new yra(qdoVarArr);
    }

    public qdo(pdo pdoVar, bpy bpyVar) {
        super(str, i);
        this.b = pdoVar;
        this.c = bpyVar;
    }

    public static wra getEntries() {
        return e;
    }

    public static qdo valueOf(String str) {
        return (qdo) Enum.valueOf(qdo.class, str);
    }

    public static qdo[] values() {
        return (qdo[]) d.clone();
    }

    public final pdo getDestination() {
        return this.b;
    }

    public final cpy getLabel() {
        return this.c;
    }
}
