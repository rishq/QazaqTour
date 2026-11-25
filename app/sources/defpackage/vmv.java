package defpackage;

import ch.qos.logback.core.joran.action.ActionConst;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vmv {
    public static final vmv BOOLEAN;
    public static final vmv DOUBLE;
    public static final vmv INT;
    public static final vmv LIST;
    public static final vmv LONG;
    public static final vmv NULL;
    public static final vmv OBJECT;
    public static final vmv STRING;
    public static final /* synthetic */ vmv[] c;
    public final ht5 b;

    static {
        vmv vmvVar = new vmv(ActionConst.NULL, 0, ht5.NULL);
        NULL = vmvVar;
        vmv vmvVar2 = new vmv("BOOLEAN", 1, ht5.BOOLEAN);
        BOOLEAN = vmvVar2;
        ht5 ht5Var = ht5.NUMBER;
        vmv vmvVar3 = new vmv("INT", 2, ht5Var);
        INT = vmvVar3;
        vmv vmvVar4 = new vmv("LONG", 3, ht5Var);
        LONG = vmvVar4;
        vmv vmvVar5 = new vmv("DOUBLE", 4, ht5Var);
        DOUBLE = vmvVar5;
        vmv vmvVar6 = new vmv("STRING", 5, ht5.STRING);
        STRING = vmvVar6;
        vmv vmvVar7 = new vmv("LIST", 6, ht5.LIST);
        LIST = vmvVar7;
        vmv vmvVar8 = new vmv("OBJECT", 7, ht5.OBJECT);
        OBJECT = vmvVar8;
        c = new vmv[]{vmvVar, vmvVar2, vmvVar3, vmvVar4, vmvVar5, vmvVar6, vmvVar7, vmvVar8};
    }

    public vmv(String str, int i, ht5 ht5Var) {
        super(str, i);
        this.b = ht5Var;
    }

    public static vmv valueOf(String str) {
        return (vmv) Enum.valueOf(vmv.class, str);
    }

    public static vmv[] values() {
        return (vmv[]) c.clone();
    }
}
