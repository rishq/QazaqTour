package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'AddingNonPublicContentToListModal' uses external variables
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
public final class f6l {
    public static final f6l AddingNonPublicContentToListModal;
    public static final f6l InviteCollaboratorsModal;
    public static final f6l PrivateContentsInListModal;
    public static final /* synthetic */ f6l[] d;
    public static final /* synthetic */ yra e;
    public final me0 b;
    public final ke0 c;

    static {
        me0 me0Var = me0.AddNonPublicContent;
        ke0 ke0Var = ke0.Continue;
        f6l f6lVar = new f6l("AddingNonPublicContentToListModal", 0, me0Var, ke0Var);
        AddingNonPublicContentToListModal = f6lVar;
        f6l f6lVar2 = new f6l("InviteCollaboratorsModal", 1, me0.InviteCollaborators, ke0.Invite);
        InviteCollaboratorsModal = f6lVar2;
        f6l f6lVar3 = new f6l("PrivateContentsInListModal", 2, me0.ContainsNonPublicContent, ke0Var);
        PrivateContentsInListModal = f6lVar3;
        f6l[] f6lVarArr = {f6lVar, f6lVar2, f6lVar3};
        d = f6lVarArr;
        e = new yra(f6lVarArr);
    }

    public f6l(String str, int i, me0 me0Var, ke0 ke0Var) {
        super(str, i);
        this.b = me0Var;
        this.c = ke0Var;
    }

    public static wra getEntries() {
        return e;
    }

    public static f6l valueOf(String str) {
        return (f6l) Enum.valueOf(f6l.class, str);
    }

    public static f6l[] values() {
        return (f6l[]) d.clone();
    }

    public final me0 getModalType() {
        return this.b;
    }

    public final ke0 getPrimaryActionType() {
        return this.c;
    }
}
