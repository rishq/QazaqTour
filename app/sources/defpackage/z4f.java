package defpackage;

import com.alltrails.alltrails.R;
import java.time.LocalTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'MORNING' uses external variables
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
public final class z4f {
    public static final z4f AFTERNOON;
    public static final z4f EVENING;
    public static final z4f MORNING;
    public static final /* synthetic */ z4f[] g;
    public static final /* synthetic */ yra h;
    public final LocalTime b;
    public final LocalTime c;
    public final int d;
    public final int e;
    public final v2y f;

    static {
        LocalTime localTime = a5f.a;
        LocalTime localTime2 = a5f.b;
        z4f z4fVar = new z4f("MORNING", 0, localTime, localTime2, R.string.morning_activity_format, R.string.morning_activity_and_trail_name_format);
        MORNING = z4fVar;
        LocalTime localTime3 = a5f.c;
        z4f z4fVar2 = new z4f("AFTERNOON", 1, localTime2, localTime3, R.string.afternoon_activity_format, R.string.afternoon_activity_and_trail_name_format);
        AFTERNOON = z4fVar2;
        z4f z4fVar3 = new z4f("EVENING", 2, localTime3, localTime, R.string.evening_activity_format, R.string.evening_activity_and_trail_name_format);
        EVENING = z4fVar3;
        z4f[] z4fVarArr = {z4fVar, z4fVar2, z4fVar3};
        g = z4fVarArr;
        h = new yra(z4fVarArr);
    }

    public z4f(String str, int i, LocalTime localTime, LocalTime localTime2, int i2, int i3) {
        super(str, i);
        this.b = localTime;
        this.c = localTime2;
        this.d = i2;
        this.e = i3;
        this.f = myh.b(new bwc((byte) 28));
    }

    public static wra getEntries() {
        return h;
    }

    public static z4f valueOf(String str) {
        return (z4f) Enum.valueOf(z4f.class, str);
    }

    public static z4f[] values() {
        return (z4f[]) g.clone();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x005f A[RETURN] */
    public final boolean containsLocalTime(LocalTime localTime) {
        localTime.getClass();
        LocalTime localTimeOf = LocalTime.of(0, 0);
        LocalTime localTime2 = this.c;
        boolean zF = Intrinsics.f(localTime2, localTimeOf);
        LocalTime localTime3 = this.b;
        if (!zF) {
            boolean z = localTime.isAfter(localTime3) || localTime.equals(localTime3);
            boolean zIsBefore = localTime.isBefore(localTime2);
            if (z && zIsBefore) {
                return true;
            }
            return false;
        }
        boolean z2 = localTime.isAfter(localTime3) || localTime.equals(localTime3);
        v2y v2yVar = this.f;
        boolean z3 = localTime.isBefore((LocalTime) v2yVar.getValue()) || localTime.equals((LocalTime) v2yVar.getValue());
        if (z2 && z3) {
            return true;
        }
        return false;
    }

    public final LocalTime getBegin() {
        return this.b;
    }

    public final LocalTime getEnd() {
        return this.c;
    }

    public final int getGreetStringWithActivity() {
        return this.d;
    }

    public final int getGreetStringWithActivityAndTrailName() {
        return this.e;
    }
}
