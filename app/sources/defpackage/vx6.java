package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'GENERIC' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vx6 {
    public static final vx6 GENERIC;
    public static final vx6 OFFLINE;
    public static final /* synthetic */ vx6[] e;
    public static final /* synthetic */ yra f;
    public final bpy b;
    public final x8g c;
    public final e9g d;

    static {
        bpy bpyVar = new bpy(R.string.crop_recording_save_error);
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        vx6 vx6Var = new vx6("GENERIC", 0, bpyVar, bx8.r, a9g.b);
        GENERIC = vx6Var;
        vx6 vx6Var2 = new vx6("OFFLINE", 1, new bpy(R.string.observation_delete_modal_network_error), ex8.t, c9g.b);
        OFFLINE = vx6Var2;
        vx6[] vx6VarArr = {vx6Var, vx6Var2};
        e = vx6VarArr;
        f = new yra(vx6VarArr);
    }

    public vx6(String str, int i, bpy bpyVar, x8g x8gVar, e9g e9gVar) {
        super(str, i);
        this.b = bpyVar;
        this.c = x8gVar;
        this.d = e9gVar;
    }

    public static wra getEntries() {
        return f;
    }

    public static vx6 valueOf(String str) {
        return (vx6) Enum.valueOf(vx6.class, str);
    }

    public static vx6[] values() {
        return (vx6[]) e.clone();
    }

    public final x8g getIcon() {
        return this.c;
    }

    public final e9g getIconStyle() {
        return this.d;
    }

    public final cpy getMessage() {
        return this.b;
    }
}
