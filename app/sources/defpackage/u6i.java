package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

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
/* JADX INFO: loaded from: classes2.dex */
public abstract class u6i {
    public static final u6i FEET;
    public static final u6i INCHES;
    public static final u6i KILOMETERS;
    public static final u6i METERS;
    public static final u6i MILES;
    public static final /* synthetic */ u6i[] b;

    static {
        u6i u6iVar = new u6i() { // from class: s6i
            public final double c = 1.0d;

            @Override // defpackage.u6i
            public final double getMetersPerUnit() {
                return this.c;
            }
        };
        METERS = u6iVar;
        u6i u6iVar2 = new u6i() { // from class: r6i
            public final double c = 1000.0d;

            @Override // defpackage.u6i
            public final double getMetersPerUnit() {
                return this.c;
            }
        };
        KILOMETERS = u6iVar2;
        u6i u6iVar3 = new u6i() { // from class: t6i
            public final double c = 1609.34d;

            @Override // defpackage.u6i
            public final double getMetersPerUnit() {
                return this.c;
            }
        };
        MILES = u6iVar3;
        u6i u6iVar4 = new u6i() { // from class: q6i
            public final double c = 0.0254d;

            @Override // defpackage.u6i
            public final double getMetersPerUnit() {
                return this.c;
            }
        };
        INCHES = u6iVar4;
        u6i u6iVar5 = new u6i() { // from class: p6i
            public final double c = 0.3048d;

            @Override // defpackage.u6i
            public final double getMetersPerUnit() {
                return this.c;
            }
        };
        FEET = u6iVar5;
        b = new u6i[]{u6iVar, u6iVar2, u6iVar3, u6iVar4, u6iVar5};
    }

    public u6i(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        super(str, i);
    }

    public static u6i valueOf(String str) {
        return (u6i) Enum.valueOf(u6i.class, str);
    }

    public static u6i[] values() {
        return (u6i[]) b.clone();
    }

    public abstract double getMetersPerUnit();
}
