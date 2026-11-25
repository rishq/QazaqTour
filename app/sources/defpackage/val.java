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
public final class val implements lge {
    public static final ual Companion;
    public static final val High;
    public static final val Low;
    public static final val Moderate;
    public static final val None;
    public static final val VeryHigh;
    public static final /* synthetic */ val[] d;
    public static final /* synthetic */ yra e;
    public final int b;
    public final ufx c;

    static {
        mx8 mx8Var = zfx.a;
        val valVar = new val("None", 0, R.drawable.gauge_none, d19.d);
        None = valVar;
        val valVar2 = new val("Low", 1, R.drawable.gauge_low, sy8.d);
        Low = valVar2;
        by8 by8Var = by8.d;
        val valVar3 = new val("Moderate", 2, R.drawable.gauge_moderate, by8Var);
        Moderate = valVar3;
        val valVar4 = new val("High", 3, R.drawable.gauge_high, by8Var);
        High = valVar4;
        val valVar5 = new val("VeryHigh", 4, R.drawable.gauge_very_high, gy8.d);
        VeryHigh = valVar5;
        val[] valVarArr = {valVar, valVar2, valVar3, valVar4, valVar5};
        d = valVarArr;
        e = new yra(valVarArr);
        Companion = new ual();
    }

    public val(String str, int i, int i2, ufx ufxVar) {
        super(str, i);
        this.b = i2;
        this.c = ufxVar;
    }

    public static wra getEntries() {
        return e;
    }

    public static val valueOf(String str) {
        return (val) Enum.valueOf(val.class, str);
    }

    public static val[] values() {
        return (val[]) d.clone();
    }

    @Override // defpackage.lge
    public ufx getColor() {
        return this.c;
    }

    public final int getDrawableResId() {
        return this.b;
    }

    @Override // defpackage.lge
    public int getLevelCount() {
        return getEntries().size();
    }

    @Override // defpackage.lge
    public int getStep() {
        int levelCount = getLevelCount();
        if (levelCount > 1) {
            return levelCount - 1;
        }
        return 1;
    }

    @Override // defpackage.lge
    public int getValue() {
        return ordinal();
    }
}
