package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Success' uses external variables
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
public final class ncw {
    public static final ncw Caution;
    public static final ncw Error;
    public static final ncw Success;
    public static final /* synthetic */ ncw[] d;
    public static final /* synthetic */ yra e;
    public final ufx b;
    public final ufx c;

    static {
        mx8 mx8Var = zfx.a;
        m29 m29Var = m29.d;
        ncw ncwVar = new ncw("Success", 0, m29Var, xz8.d);
        Success = ncwVar;
        ncw ncwVar2 = new ncw("Caution", 1, l29.d, by8.d);
        Caution = ncwVar2;
        ncw ncwVar3 = new ncw("Error", 2, m29Var, hy8.d);
        Error = ncwVar3;
        ncw[] ncwVarArr = {ncwVar, ncwVar2, ncwVar3};
        d = ncwVarArr;
        e = new yra(ncwVarArr);
    }

    public ncw(String str, int i, ufx ufxVar, ufx ufxVar2) {
        super(str, i);
        this.b = ufxVar;
        this.c = ufxVar2;
    }

    public static wra getEntries() {
        return e;
    }

    public static ncw valueOf(String str) {
        return (ncw) Enum.valueOf(ncw.class, str);
    }

    public static ncw[] values() {
        return (ncw[]) d.clone();
    }

    public final ufx getBackground() {
        return this.c;
    }

    public final ufx getForeground() {
        return this.b;
    }
}
