package defpackage;

import java.util.Set;
import kotlin.Unit;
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
/* JADX INFO: loaded from: classes3.dex */
public abstract class mq1 implements eaz {
    public static final mq1 ApplicationStart;
    public static final mq1 TimeToComposeDrawn;
    public static final mq1 TimeToDaggerGraphCreation;
    public static final mq1 TimeToDaggerInitialization;
    public static final mq1 TimeToFirstExploreItem;
    public static final mq1 TimeToFullDisplay;
    public static final mq1 TimeToInitialDisplay;
    public static final mq1 TimeToStartedCold;
    public static final mq1 TimeToStartedHot;
    public static final mq1 TimeToStartedWarm;
    public static final /* synthetic */ mq1[] c;
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        mq1 mq1Var = new mq1() { // from class: cq1
            public final long e;
            public final Set f;

            {
                vu9 vu9Var = wu9.c;
                this.e = bb20.G0(2, cv9.SECONDS);
                this.f = w52.a0(new nfy[]{fb20.h, w2l.t, egc.y});
            }

            @Override // defpackage.mq1, defpackage.eaz
            /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
            public final wu9 mo13getExpectedDurationFghU774() {
                return new wu9(this.e);
            }

            @Override // defpackage.mq1, defpackage.eaz
            public final Set getTargets() {
                return this.f;
            }
        };
        ApplicationStart = mq1Var;
        eq1 eq1Var = new eq1("TimeToDaggerGraphCreation", 1, null);
        egc egcVar = egc.y;
        w2l w2lVar = w2l.t;
        eq1Var.e = w52.a0(new nfy[]{fb20.h, egcVar, w2lVar});
        TimeToDaggerGraphCreation = eq1Var;
        gq1 gq1Var = new gq1("TimeToFirstExploreItem", 2, null);
        gq1Var.e = luv.b(w2lVar);
        TimeToFirstExploreItem = gq1Var;
        mq1 mq1Var2 = new mq1() { // from class: fq1
            public final long e;
            public final Set f;

            {
                vu9 vu9Var = wu9.c;
                this.e = bb20.G0(1, cv9.SECONDS);
                this.f = w52.a0(new nfy[]{fb20.h, egc.y, w2l.t});
            }

            @Override // defpackage.mq1, defpackage.eaz
            /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
            public final wu9 mo13getExpectedDurationFghU774() {
                return new wu9(this.e);
            }

            @Override // defpackage.mq1, defpackage.eaz
            public final Set getTargets() {
                return this.f;
            }
        };
        TimeToDaggerInitialization = mq1Var2;
        mq1 mq1Var3 = new mq1() { // from class: iq1
            public final long e;
            public final Set f;

            {
                vu9 vu9Var = wu9.c;
                this.e = bb20.G0(5, cv9.SECONDS);
                this.f = w52.a0(new nfy[]{egc.y, w2l.t});
            }

            @Override // defpackage.mq1, defpackage.eaz
            /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
            public final wu9 mo13getExpectedDurationFghU774() {
                return new wu9(this.e);
            }

            @Override // defpackage.mq1, defpackage.eaz
            public final Set getTargets() {
                return this.f;
            }
        };
        TimeToInitialDisplay = mq1Var3;
        hq1 hq1Var = new hq1("TimeToFullDisplay", 5, null);
        hq1Var.e = w52.a0(new nfy[]{egcVar, w2lVar});
        TimeToFullDisplay = hq1Var;
        mq1 mq1Var4 = new mq1() { // from class: kq1
            public final long e;
            public final Set f;

            {
                vu9 vu9Var = wu9.c;
                this.e = bb20.G0(300, cv9.MILLISECONDS);
                this.f = w52.a0(new nfy[]{egc.y, w2l.t});
            }

            @Override // defpackage.mq1, defpackage.eaz
            /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
            public final wu9 mo13getExpectedDurationFghU774() {
                return new wu9(this.e);
            }

            @Override // defpackage.mq1, defpackage.eaz
            public final Set getTargets() {
                return this.f;
            }
        };
        TimeToStartedHot = mq1Var4;
        mq1 mq1Var5 = new mq1() { // from class: lq1
            public final long e;
            public final Set f;

            {
                vu9 vu9Var = wu9.c;
                this.e = bb20.G0(500, cv9.MILLISECONDS);
                this.f = w52.a0(new nfy[]{egc.y, w2l.t});
            }

            @Override // defpackage.mq1, defpackage.eaz
            /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
            public final wu9 mo13getExpectedDurationFghU774() {
                return new wu9(this.e);
            }

            @Override // defpackage.mq1, defpackage.eaz
            public final Set getTargets() {
                return this.f;
            }
        };
        TimeToStartedWarm = mq1Var5;
        jq1 jq1Var = new jq1("TimeToStartedCold", 8, null);
        jq1Var.e = w52.a0(new nfy[]{egcVar, w2lVar});
        TimeToStartedCold = jq1Var;
        dq1 dq1Var = new dq1("TimeToComposeDrawn", 9, null);
        dq1Var.e = luv.b(w2lVar);
        TimeToComposeDrawn = dq1Var;
        mq1[] mq1VarArr = {mq1Var, eq1Var, gq1Var, mq1Var2, mq1Var3, hq1Var, mq1Var4, mq1Var5, jq1Var, dq1Var};
        c = mq1VarArr;
        d = new yra(mq1VarArr);
    }

    public mq1(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        super(str, i);
        this.b = rr4.l("ApplicationTrace.", name());
    }

    public static wra getEntries() {
        return d;
    }

    public static mq1 valueOf(String str) {
        return (mq1) Enum.valueOf(mq1.class, str);
    }

    public static mq1[] values() {
        return (mq1[]) c.clone();
    }

    @Override // defpackage.eaz
    public /* bridge */ ruw asSpanRoot() {
        return super.asSpanRoot();
    }

    /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
    public /* bridge */ wu9 mo13getExpectedDurationFghU774() {
        return null;
    }

    @Override // defpackage.eaz
    public String getId() {
        return this.b;
    }

    @Override // defpackage.eaz
    public /* bridge */ int getInstance() {
        return 0;
    }

    public abstract /* synthetic */ Set getTargets();

    @Override // defpackage.eaz
    public /* bridge */ void startWith(ofy ofyVar, Function1<? super laz, Unit> function1) throws Exception {
        super.startWith(ofyVar, function1);
    }
}
