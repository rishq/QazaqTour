package defpackage;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class uyq implements oyq {
    public static final uyq ALWAYS_FALSE;
    public static final uyq ALWAYS_TRUE;
    public static final uyq IS_NULL;
    public static final uyq NOT_NULL;
    public static final /* synthetic */ uyq[] b;

    static {
        uyq uyqVar = new uyq() { // from class: qyq
            @Override // defpackage.uyq, defpackage.oyq
            public boolean apply(Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        };
        ALWAYS_TRUE = uyqVar;
        uyq uyqVar2 = new uyq() { // from class: ryq
            @Override // defpackage.uyq, defpackage.oyq
            public boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        };
        ALWAYS_FALSE = uyqVar2;
        uyq uyqVar3 = new uyq() { // from class: syq
            @Override // defpackage.uyq, defpackage.oyq
            public boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        };
        IS_NULL = uyqVar3;
        uyq uyqVar4 = new uyq() { // from class: tyq
            @Override // defpackage.uyq, defpackage.oyq
            public boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        };
        NOT_NULL = uyqVar4;
        b = new uyq[]{uyqVar, uyqVar2, uyqVar3, uyqVar4};
    }

    public static uyq valueOf(String str) {
        return (uyq) Enum.valueOf(uyq.class, str);
    }

    public static uyq[] values() {
        return (uyq[]) b.clone();
    }

    public abstract /* synthetic */ boolean apply(Object obj);
}
