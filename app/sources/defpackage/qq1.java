package defpackage;

import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class qq1 implements eaz {
    public static final qq1 AppStart;
    public static final qq1 AppStartEmbraceLegacy;
    public static final qq1 ApplicationOnCreate;
    public static final qq1 DependencyInjectionGraphCreation;
    public static final /* synthetic */ qq1[] e;
    public static final /* synthetic */ yra f;
    public final String b;
    public final String c;
    public Set d;

    static {
        qq1 qq1Var = new qq1() { // from class: nq1
            public final long g;

            {
                vu9 vu9Var = wu9.c;
                this.g = bb20.G0(2, cv9.SECONDS);
            }

            @Override // defpackage.qq1, defpackage.eaz
            /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
            public final wu9 mo13getExpectedDurationFghU774() {
                return new wu9(this.g);
            }
        };
        AppStart = qq1Var;
        qq1 qq1Var2 = new qq1("AppStartEmbraceLegacy", 1, "app_startup");
        AppStartEmbraceLegacy = qq1Var2;
        qq1 qq1Var3 = new qq1() { // from class: oq1
            public final long g;

            {
                vu9 vu9Var = wu9.c;
                this.g = bb20.G0(2, cv9.SECONDS);
            }

            @Override // defpackage.qq1, defpackage.eaz
            /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
            public final wu9 mo13getExpectedDurationFghU774() {
                return new wu9(this.g);
            }
        };
        ApplicationOnCreate = qq1Var3;
        qq1 qq1Var4 = new qq1() { // from class: pq1
            public final long g;

            {
                vu9 vu9Var = wu9.c;
                this.g = bb20.G0(1, cv9.SECONDS);
            }

            @Override // defpackage.qq1, defpackage.eaz
            /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
            public final wu9 mo13getExpectedDurationFghU774() {
                return new wu9(this.g);
            }
        };
        DependencyInjectionGraphCreation = qq1Var4;
        qq1[] qq1VarArr = {qq1Var, qq1Var2, qq1Var3, qq1Var4};
        e = qq1VarArr;
        f = new yra(qq1VarArr);
    }

    public qq1(String str, int i, String str2) {
        super(str, i);
        this.b = str2;
        this.c = str2;
        this.d = w52.a0(new nfy[]{fb20.h, egc.y, w2l.t});
    }

    public static wra getEntries() {
        return f;
    }

    public static qq1 valueOf(String str) {
        return (qq1) Enum.valueOf(qq1.class, str);
    }

    public static qq1[] values() {
        return (qq1[]) e.clone();
    }

    @Override // defpackage.eaz
    public /* bridge */ /* synthetic */ ruw asSpanRoot() {
        return super.asSpanRoot();
    }

    /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
    public /* bridge */ /* synthetic */ wu9 mo13getExpectedDurationFghU774() {
        return null;
    }

    @Override // defpackage.eaz
    public String getId() {
        return this.c;
    }

    @Override // defpackage.eaz
    public /* bridge */ /* synthetic */ int getInstance() {
        return 0;
    }

    @Override // defpackage.eaz
    public Set<nfy> getTargets() {
        return this.d;
    }

    public final String getValue() {
        return this.b;
    }

    public void setTargets(Set<? extends nfy> set) {
        set.getClass();
        this.d = set;
    }

    @Override // defpackage.eaz
    public /* bridge */ /* synthetic */ void startWith(ofy ofyVar, Function1 function1) throws Exception {
        super.startWith(ofyVar, function1);
    }

    public /* synthetic */ qq1(String str, int i, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2);
    }
}
