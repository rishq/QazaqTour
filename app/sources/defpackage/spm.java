package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'PERMISSION_DENIED' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class spm {
    public static final spm GPS_DISABLED;
    public static final spm NOTIFICATION_PERMISSION_DENIED;
    public static final spm PERMISSION_DENIED;
    public static final spm PERMISSION_DENIED_FOREVER;
    public static final spm USER_TOO_FAR;
    public static final /* synthetic */ spm[] c;
    public static final /* synthetic */ yra d;
    public final in0 b;

    static {
        in0 in0Var = in0.PermissionDenied;
        spm spmVar = new spm("PERMISSION_DENIED", 0, in0Var);
        PERMISSION_DENIED = spmVar;
        spm spmVar2 = new spm("PERMISSION_DENIED_FOREVER", 1, in0.PermissionDeniedForever);
        PERMISSION_DENIED_FOREVER = spmVar2;
        spm spmVar3 = new spm("GPS_DISABLED", 2, in0.GpsDisabled);
        GPS_DISABLED = spmVar3;
        spm spmVar4 = new spm("USER_TOO_FAR", 3, in0.UserTooFar);
        USER_TOO_FAR = spmVar4;
        spm spmVar5 = new spm("NOTIFICATION_PERMISSION_DENIED", 4, in0Var);
        NOTIFICATION_PERMISSION_DENIED = spmVar5;
        spm[] spmVarArr = {spmVar, spmVar2, spmVar3, spmVar4, spmVar5};
        c = spmVarArr;
        d = new yra(spmVarArr);
    }

    public spm(String str, int i, in0 in0Var) {
        super(str, i);
        this.b = in0Var;
    }

    public static wra getEntries() {
        return d;
    }

    public static spm valueOf(String str) {
        return (spm) Enum.valueOf(spm.class, str);
    }

    public static spm[] values() {
        return (spm[]) c.clone();
    }

    public final in0 getAnalyticsReason() {
        return this.b;
    }
}
