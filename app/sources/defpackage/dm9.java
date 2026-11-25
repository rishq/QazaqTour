package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'FetchDBError' uses external variables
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
public final class dm9 {
    public static final dm9 FetchDBError;
    public static final /* synthetic */ dm9[] c;
    public static final /* synthetic */ yra d;
    public final bpy b;

    static {
        bpy bpyVar = new bpy(R.string.landmark_lens_offline_download_fetch_db_error_message);
        mx8 mx8Var = mx8.a;
        dm9 dm9Var = new dm9(bpyVar);
        FetchDBError = dm9Var;
        dm9[] dm9VarArr = {dm9Var};
        c = dm9VarArr;
        d = new yra(dm9VarArr);
    }

    public dm9(bpy bpyVar) {
        super("FetchDBError", 0);
        this.b = bpyVar;
    }

    public static wra getEntries() {
        return d;
    }

    public static dm9 valueOf(String str) {
        return (dm9) Enum.valueOf(dm9.class, str);
    }

    public static dm9[] values() {
        return (dm9[]) c.clone();
    }

    public final x8g getIcon() {
        return bx8.I;
    }

    public final cpy getMessage() {
        return this.b;
    }
}
