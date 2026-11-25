package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Size100' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class riy implements yiy {
    public static final riy Size100;
    public static final riy Size200;
    public static final riy Size300;
    public static final riy Size400;
    public static final riy Size500;
    public static final riy Size600;
    public static final riy Size700;
    public static final /* synthetic */ riy[] g;
    public static final /* synthetic */ yra h;
    public final int b;
    public final g39 c;
    public final e39 d;
    public final f39 e;
    public final xiy f;

    static {
        e39 e39Var = e39.LetterSpacing100;
        f39 f39Var = f39.LineHeightDefault;
        riy riyVar = new riy("Size100", 0, R.dimen.font_size_100, e39Var, f39Var);
        Size100 = riyVar;
        riy riyVar2 = new riy("Size200", 1, R.dimen.font_size_200, e39.LetterSpacing200, f39Var);
        Size200 = riyVar2;
        riy riyVar3 = new riy("Size300", 2, R.dimen.font_size_300, e39.LetterSpacing300, f39Var);
        Size300 = riyVar3;
        riy riyVar4 = new riy("Size400", 3, R.dimen.font_size_400, e39.LetterSpacing400, f39.LineHeight400);
        Size400 = riyVar4;
        riy riyVar5 = new riy("Size500", 4, R.dimen.font_size_500, e39.LetterSpacing500, f39.LineHeight500);
        Size500 = riyVar5;
        riy riyVar6 = new riy("Size600", 5, R.dimen.font_size_600, e39.LetterSpacing600, f39.LineHeight600);
        Size600 = riyVar6;
        riy riyVar7 = new riy("Size700", 6, R.dimen.font_size_700, e39.LetterSpacing700, f39.LineHeight700);
        Size700 = riyVar7;
        riy[] riyVarArr = {riyVar, riyVar2, riyVar3, riyVar4, riyVar5, riyVar6, riyVar7};
        g = riyVarArr;
        h = new yra(riyVarArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public riy(String str, int i, int i2, e39 e39Var, f39 f39Var) {
        super(str, i);
        g39 g39Var = g39.Bold;
        xiy xiyVar = xiy.Heading;
        this.b = i2;
        this.c = g39Var;
        this.d = e39Var;
        this.e = f39Var;
        this.f = xiyVar;
    }

    public static wra getEntries() {
        return h;
    }

    public static riy valueOf(String str) {
        return (riy) Enum.valueOf(riy.class, str);
    }

    public static riy[] values() {
        return (riy[]) g.clone();
    }

    @Override // defpackage.yiy
    public g39 getFontStyle() {
        return this.c;
    }

    @Override // defpackage.yiy
    public e39 getLetterSpacing() {
        return this.d;
    }

    @Override // defpackage.yiy
    public f39 getLineSpacingMultiplier() {
        return this.e;
    }

    @Override // defpackage.yiy
    public xiy getSemantics() {
        return this.f;
    }

    @Override // defpackage.yiy
    public int getSize() {
        return this.b;
    }
}
