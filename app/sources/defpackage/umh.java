package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v32 umh[], still in use, count: 1, list:
  (r0v32 umh[]) from 0x029e: CONSTRUCTOR (r0v32 umh[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:671) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class umh {
    CLASS(true),
    ANNOTATION_CLASS(true),
    TYPE_PARAMETER(false),
    PROPERTY(true),
    FIELD(true),
    LOCAL_VARIABLE(true),
    VALUE_PARAMETER(true),
    CONSTRUCTOR(true),
    FUNCTION(true),
    PROPERTY_GETTER(true),
    PROPERTY_SETTER(true),
    TYPE(false),
    EXPRESSION(false),
    FILE(false),
    TYPEALIAS(false),
    TYPE_PROJECTION(false),
    STAR_PROJECTION(false),
    PROPERTY_PARAMETER(false),
    CLASS_ONLY(false),
    OBJECT(false),
    STANDALONE_OBJECT(false),
    COMPANION_OBJECT(false),
    INTERFACE(false),
    ENUM_CLASS(false),
    ENUM_ENTRY(false),
    LOCAL_CLASS(false),
    LOCAL_FUNCTION(false),
    MEMBER_FUNCTION(false),
    COMPANION_MEMBER_FUNCTION(false),
    TOP_LEVEL_FUNCTION(false),
    COMPANION_EXTENSION_FUNCTION(false),
    MEMBER_PROPERTY(false),
    COMPANION_MEMBER_PROPERTY(false),
    MEMBER_PROPERTY_WITH_BACKING_FIELD(false),
    MEMBER_PROPERTY_WITH_DELEGATE(false),
    MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE(false),
    TOP_LEVEL_PROPERTY(false),
    COMPANION_EXTENSION_PROPERTY(false),
    TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD(false),
    TOP_LEVEL_PROPERTY_WITH_DELEGATE(false),
    TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE(false),
    BACKING_FIELD(true),
    INITIALIZER(false),
    DESTRUCTURING_DECLARATION(false),
    LAMBDA_EXPRESSION(false),
    ANONYMOUS_FUNCTION(false),
    OBJECT_LITERAL(false);

    public static final Set d;
    public static final Set e;
    public static final Map f;
    public static final /* synthetic */ yra h;
    public final boolean b;
    public static final tmh Companion = new tmh();
    public static final HashMap c = new HashMap();

    static {
        h = new yra(new umh[]{r1, r0, r4, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r2, r1, r2, r1});
        for (umh umhVar : getEntries()) {
            c.put(umhVar.name(), umhVar);
        }
        wra entries = getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (((umh) obj).b) {
                arrayList.add(obj);
            }
        }
        d = CollectionsKt.Q0(arrayList);
        e = CollectionsKt.Q0(getEntries());
        umh umhVar2 = ANNOTATION_CLASS;
        umh umhVar3 = CLASS;
        iz4.j(umhVar2, umhVar3);
        iz4.j(LOCAL_CLASS, umhVar3);
        iz4.j(CLASS_ONLY, umhVar3);
        umh umhVar4 = COMPANION_OBJECT;
        umh umhVar5 = OBJECT;
        iz4.j(umhVar4, umhVar5, umhVar3);
        iz4.j(STANDALONE_OBJECT, umhVar5, umhVar3);
        iz4.j(INTERFACE, umhVar3);
        iz4.j(ENUM_CLASS, umhVar3);
        umh umhVar6 = ENUM_ENTRY;
        umh umhVar7 = PROPERTY;
        umh umhVar8 = FIELD;
        iz4.j(umhVar6, umhVar7, umhVar8);
        umh umhVar9 = PROPERTY_SETTER;
        a.c(umhVar9);
        umh umhVar10 = PROPERTY_GETTER;
        a.c(umhVar10);
        a.c(FUNCTION);
        umh umhVar11 = FILE;
        a.c(umhVar11);
        vg1 vg1Var = vg1.CONSTRUCTOR_PARAMETER;
        umh umhVar12 = VALUE_PARAMETER;
        f = sjk.e(new Pair(vg1Var, umhVar12), new Pair(vg1.FIELD, umhVar8), new Pair(vg1.PROPERTY, umhVar7), new Pair(vg1.FILE, umhVar11), new Pair(vg1.PROPERTY_GETTER, umhVar10), new Pair(vg1.PROPERTY_SETTER, umhVar9), new Pair(vg1.RECEIVER, umhVar12), new Pair(vg1.SETTER_PARAMETER, umhVar12), new Pair(vg1.PROPERTY_DELEGATE_FIELD, umhVar8));
    }

    public umh(boolean z) {
        super(str, i);
        this.b = z;
    }

    public static wra getEntries() {
        return h;
    }

    public static umh valueOf(String str) {
        return (umh) Enum.valueOf(umh.class, str);
    }

    public static umh[] values() {
        return (umh[]) g.clone();
    }
}
