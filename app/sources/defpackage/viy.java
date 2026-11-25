package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Size150' uses external variables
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
public final class viy implements yiy {
    public static final viy Size100;
    public static final viy Size150;
    public static final viy Size200;
    public static final viy Size300;
    public static final viy Size50;
    public static final /* synthetic */ viy[] g;
    public static final /* synthetic */ yra h;
    public final int b;
    public final g39 c;
    public final e39 d;
    public final f39 e;
    public final xiy f;

    static {
        viy viyVar = new viy("Size50", 0, R.dimen.font_size_50, g39.Bolder, e39.LetterSpacing50, 24);
        Size50 = viyVar;
        viy viyVar2 = new viy("Size100", 1, R.dimen.font_size_100, null, e39.LetterSpacing100, 26);
        Size100 = viyVar2;
        e39 e39Var = e39.LetterSpacing150;
        viy viyVar3 = new viy("Size150", 2, R.dimen.font_size_150, null, e39Var, 26);
        Size150 = viyVar3;
        viy viyVar4 = new viy("Size200", 3, R.dimen.font_size_200, null, e39.LetterSpacing200, 26);
        Size200 = viyVar4;
        viy viyVar5 = new viy("Size300", 4, R.dimen.font_size_300, null, e39Var, 26);
        Size300 = viyVar5;
        viy[] viyVarArr = {viyVar, viyVar2, viyVar3, viyVar4, viyVar5};
        g = viyVarArr;
        h = new yra(viyVarArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public viy(String str, int i, int i2, g39 g39Var, e39 e39Var, int i3) {
        super(str, i);
        g39Var = (i3 & 2) != 0 ? g39.Bold : g39Var;
        f39 f39Var = f39.LineHeightDefault;
        xiy xiyVar = xiy.None;
        this.b = i2;
        this.c = g39Var;
        this.d = e39Var;
        this.e = f39Var;
        this.f = xiyVar;
    }

    public static wra getEntries() {
        return h;
    }

    public static viy valueOf(String str) {
        return (viy) Enum.valueOf(viy.class, str);
    }

    public static viy[] values() {
        return (viy[]) g.clone();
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
