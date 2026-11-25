package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 erf[], still in use, count: 1, list:
  (r0v1 erf[]) from 0x0026: CONSTRUCTOR (r0v1 erf[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:39) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class erf {
    Share(R.string.hike_together_invite_friends, asf.a),
    Join(R.string.hike_together_count_me_in, dsf.a);

    public static final /* synthetic */ yra e;
    public final int b;
    public final esf c;

    static {
        e = new yra(erfVarArr);
    }

    public erf(int i, esf esfVar) {
        super(str, i);
        this.b = i;
        this.c = esfVar;
    }

    public static wra getEntries() {
        return e;
    }

    public static erf valueOf(String str) {
        return (erf) Enum.valueOf(erf.class, str);
    }

    public static erf[] values() {
        return (erf[]) d.clone();
    }

    public final esf getEvent() {
        return this.c;
    }

    public final int getLabelRes() {
        return this.b;
    }
}
