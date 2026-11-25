package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Offline' uses external variables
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
public final class rs1 {
    public static final rs1 BadState;
    public static final rs1 CameraUnavailable;
    public static final rs1 ExcessiveMotion;
    public static final rs1 InsufficientFeatures;
    public static final rs1 InsufficientLight;
    public static final rs1 Offline;
    public static final rs1 WeakGps;
    public static final /* synthetic */ rs1[] e;
    public static final /* synthetic */ yra f;
    public final bpy b;
    public final x8g c;
    public final qs1 d;

    static {
        rs1 rs1Var = new rs1("BadState", 0, new bpy(R.string.poi_ar_tracking_error_bad_state), null, 6);
        BadState = rs1Var;
        rs1 rs1Var2 = new rs1("InsufficientLight", 1, new bpy(R.string.poi_ar_tracking_error_insufficient_light), null, 6);
        InsufficientLight = rs1Var2;
        rs1 rs1Var3 = new rs1("ExcessiveMotion", 2, new bpy(R.string.poi_ar_tracking_error_excessive_motion), null, 6);
        ExcessiveMotion = rs1Var3;
        rs1 rs1Var4 = new rs1("InsufficientFeatures", 3, new bpy(R.string.poi_ar_tracking_error_insufficient_features), null, 6);
        InsufficientFeatures = rs1Var4;
        rs1 rs1Var5 = new rs1("CameraUnavailable", 4, new bpy(R.string.poi_ar_tracking_error_camera_unavailable), null, 6);
        CameraUnavailable = rs1Var5;
        bpy bpyVar = new bpy(R.string.poi_ar_error_offline);
        mx8 mx8Var = mx8.a;
        rs1 rs1Var6 = new rs1("Offline", 5, bpyVar, null, 4);
        Offline = rs1Var6;
        rs1 rs1Var7 = new rs1("WeakGps", 6, new bpy(R.string.poi_ar_error_weak_gps), new qs1(new bpy(R.string.poi_ar_error_weak_gps_reinitialize_cta)), 2);
        WeakGps = rs1Var7;
        rs1[] rs1VarArr = {rs1Var, rs1Var2, rs1Var3, rs1Var4, rs1Var5, rs1Var6, rs1Var7};
        e = rs1VarArr;
        f = new yra(rs1VarArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs1(String str, int i, bpy bpyVar, qs1 qs1Var, int i2) {
        super(str, i);
        x8g x8gVar = ex8.t;
        if ((i2 & 2) != 0) {
            mx8 mx8Var = mx8.a;
            x8gVar = bx8.I;
        }
        qs1Var = (i2 & 4) != 0 ? null : qs1Var;
        this.b = bpyVar;
        this.c = x8gVar;
        this.d = qs1Var;
    }

    public static wra getEntries() {
        return f;
    }

    public static rs1 valueOf(String str) {
        return (rs1) Enum.valueOf(rs1.class, str);
    }

    public static rs1[] values() {
        return (rs1[]) e.clone();
    }

    public final qs1 getCta() {
        return this.d;
    }

    public final x8g getIcon() {
        return this.c;
    }

    public final cpy getMessage() {
        return this.b;
    }
}
