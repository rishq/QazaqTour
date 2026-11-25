package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ma7[], still in use, count: 1, list:
  (r0v1 ma7[]) from 0x0039: CONSTRUCTOR (r0v1 ma7[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:58) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ma7 implements oa7 {
    ShareErrorInfo(new bpy(R.string.share_failure_text), new bpy(R.string.button_ok)),
    MapSupportNotPresent(new bpy(R.string.message_map_support_not_present), new bpy(R.string.button_ok));

    public static final /* synthetic */ yra e;
    public final bpy b;
    public final bpy c;

    static {
        e = new yra(ma7VarArr);
    }

    public ma7(bpy bpyVar, bpy bpyVar2) {
        super(str, i);
        this.b = bpyVar;
        this.c = bpyVar2;
    }

    public static wra getEntries() {
        return e;
    }

    public static ma7 valueOf(String str) {
        return (ma7) Enum.valueOf(ma7.class, str);
    }

    public static ma7[] values() {
        return (ma7[]) d.clone();
    }

    public final cpy getPrimaryButtonText() {
        return this.c;
    }

    public final cpy getTitle() {
        return this.b;
    }
}
