package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 gdt[], still in use, count: 1, list:
  (r0v1 gdt[]) from 0x0045: CONSTRUCTOR (r0v1 gdt[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:70) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class gdt {
    Default(new bpy(R.string.trail_conditions_error_title), new bpy(R.string.trail_conditions_error_message), new bpy(R.string.trail_conditions_retry_button)),
    Offline(new bpy(R.string.trail_advanced_conditions_error_offline_title), new bpy(R.string.trail_advanced_conditions_error_offline_description), null);

    public static final /* synthetic */ yra f;
    public final bpy b;
    public final bpy c;
    public final cpy d;

    static {
        f = new yra(gdtVarArr);
    }

    public gdt(bpy bpyVar, bpy bpyVar2, bpy bpyVar3) {
        super(str, i);
        this.b = bpyVar;
        this.c = bpyVar2;
        this.d = bpyVar3;
    }

    public static wra getEntries() {
        return f;
    }

    public static gdt valueOf(String str) {
        return (gdt) Enum.valueOf(gdt.class, str);
    }

    public static gdt[] values() {
        return (gdt[]) e.clone();
    }

    public final cpy getCta() {
        return this.d;
    }

    public final cpy getDescription() {
        return this.c;
    }

    public final cpy getTitle() {
        return this.b;
    }
}
