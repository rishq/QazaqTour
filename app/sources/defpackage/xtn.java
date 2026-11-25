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
public final class xtn {
    public static final xtn GENERIC;
    public static final xtn OFFLINE;
    public static final /* synthetic */ xtn[] d;
    public static final /* synthetic */ yra e;
    public final bpy b;
    public final x8g c;

    static {
        bpy bpyVar = new bpy(R.string.observation_delete_modal_generic_error);
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        xtn xtnVar = new xtn("GENERIC", 0, bpyVar, bx8.I);
        GENERIC = xtnVar;
        xtn xtnVar2 = new xtn("OFFLINE", 1, new bpy(R.string.observation_delete_modal_network_error), ex8.t);
        OFFLINE = xtnVar2;
        xtn[] xtnVarArr = {xtnVar, xtnVar2};
        d = xtnVarArr;
        e = new yra(xtnVarArr);
    }

    public xtn(String str, int i, bpy bpyVar, x8g x8gVar) {
        super(str, i);
        this.b = bpyVar;
        this.c = x8gVar;
    }

    public static wra getEntries() {
        return e;
    }

    public static xtn valueOf(String str) {
        return (xtn) Enum.valueOf(xtn.class, str);
    }

    public static xtn[] values() {
        return (xtn[]) d.clone();
    }

    public final x8g getIcon() {
        return this.c;
    }

    public final cpy getMessage() {
        return this.b;
    }
}
