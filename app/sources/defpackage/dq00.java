package defpackage;

import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'ON_FOREGROUND' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dq00 {
    public static final dq00 BACKGROUND_ONLY_SESSION_END;
    public static final dq00 CRASH;
    public static final dq00 END_MANUAL;
    public static final dq00 INACTIVITY_FOREGROUND;
    public static final dq00 INACTIVITY_TIMEOUT;
    public static final dq00 INITIAL;
    public static final dq00 MAX_DURATION;
    public static final dq00 ON_BACKGROUND;
    public static final dq00 ON_FOREGROUND;
    public static final /* synthetic */ dq00[] e;
    public static final /* synthetic */ yra f;
    public final String b;
    public final lbr c;
    public final v2y d;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        dq00 dq00Var = new dq00("INITIAL", 0, null, null, 3);
        INITIAL = dq00Var;
        dq00 dq00Var2 = new dq00("END_MANUAL", 1, "manual", null, 2);
        END_MANUAL = dq00Var2;
        lbr lbrVar = lbr.FOREGROUND;
        dq00 dq00Var3 = new dq00("ON_FOREGROUND", 2, 0 == true ? 1 : 0, lbrVar, 1);
        ON_FOREGROUND = dq00Var3;
        lbr lbrVar2 = lbr.BACKGROUND;
        dq00 dq00Var4 = new dq00("ON_BACKGROUND", 3, null, lbrVar2, 1);
        ON_BACKGROUND = dq00Var4;
        dq00 dq00Var5 = new dq00("CRASH", 4, null, null, 3);
        CRASH = dq00Var5;
        dq00 dq00Var6 = new dq00("INACTIVITY_TIMEOUT", 5, "inactivity", lbrVar2);
        INACTIVITY_TIMEOUT = dq00Var6;
        dq00 dq00Var7 = new dq00("INACTIVITY_FOREGROUND", 6, "inactivity", lbrVar);
        INACTIVITY_FOREGROUND = dq00Var7;
        dq00 dq00Var8 = new dq00("MAX_DURATION", 7, "max_duration_reached", 0 == true ? 1 : 0, 2);
        MAX_DURATION = dq00Var8;
        dq00 dq00Var9 = new dq00("BACKGROUND_ONLY_SESSION_END", 8, "background_only_user_session_foregrounded", lbrVar);
        BACKGROUND_ONLY_SESSION_END = dq00Var9;
        dq00[] dq00VarArr = {dq00Var, dq00Var2, dq00Var3, dq00Var4, dq00Var5, dq00Var6, dq00Var7, dq00Var8, dq00Var9};
        e = dq00VarArr;
        f = new yra(dq00VarArr);
    }

    public dq00(String str, int i, String str2, lbr lbrVar) {
        super(str, i);
        this.b = str2;
        this.c = lbrVar;
        this.d = myh.b(new h0x(this, (byte) 22));
    }

    public static wra getEntries() {
        return f;
    }

    public static dq00 valueOf(String str) {
        return (dq00) Enum.valueOf(dq00.class, str);
    }

    public static dq00[] values() {
        return (dq00[]) e.clone();
    }

    public final Map<String, String> getEndAttributes() {
        return (Map) this.d.getValue();
    }

    public final boolean getEndsUserSession() {
        return this.b != null;
    }

    public final String getUserSessionTerminationReason() {
        return this.b;
    }

    public final f7i lifeEventType(lbr lbrVar) {
        lbrVar.getClass();
        if (cq00.b[ordinal()] == 1) {
            return cq00.a[lbrVar.ordinal()] == 1 ? f7i.MANUAL : f7i.BKGND_MANUAL;
        }
        return cq00.a[lbrVar.ordinal()] == 1 ? f7i.STATE : f7i.BKGND_STATE;
    }

    public final lbr postTransitionEndState(lbr lbrVar) {
        lbrVar.getClass();
        lbr lbrVar2 = this.c;
        return lbrVar2 == null ? lbrVar : lbrVar2;
    }

    public /* synthetic */ dq00(String str, int i, String str2, lbr lbrVar, int i2) {
        this(str, i, (i2 & 1) != 0 ? null : str2, (i2 & 2) != 0 ? null : lbrVar);
    }
}
