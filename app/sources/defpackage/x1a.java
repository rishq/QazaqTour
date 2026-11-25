package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Moderate' uses external variables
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
public final class x1a {
    public static final x1a Moderate;
    public static final x1a Steep;
    public static final /* synthetic */ x1a[] e;
    public static final /* synthetic */ yra f;
    public final ufx b;
    public final sfx c;
    public final int d;

    static {
        mx8 mx8Var = zfx.a;
        v29 v29Var = v29.d;
        x1a x1aVar = new x1a("Moderate", 0, v29Var, new sfx(v29Var, 0.3f), R.string.climb_difficulty_moderate);
        Moderate = x1aVar;
        t19 t19Var = t19.d;
        x1a x1aVar2 = new x1a("Steep", 1, t19Var, new sfx(t19Var, 0.4f), R.string.climb_difficulty_steep);
        Steep = x1aVar2;
        x1a[] x1aVarArr = {x1aVar, x1aVar2};
        e = x1aVarArr;
        f = new yra(x1aVarArr);
    }

    public x1a(String str, int i, ufx ufxVar, sfx sfxVar, int i2) {
        super(str, i);
        this.b = ufxVar;
        this.c = sfxVar;
        this.d = i2;
    }

    public static wra getEntries() {
        return f;
    }

    public static x1a valueOf(String str) {
        return (x1a) Enum.valueOf(x1a.class, str);
    }

    public static x1a[] values() {
        return (x1a[]) e.clone();
    }

    public final int getLabel() {
        return this.d;
    }

    public final ufx getPillColor() {
        return this.b;
    }

    public final ufx getSheetColor() {
        return this.c;
    }
}
