package defpackage;

import com.qazaqtour.greylock.infra.environment.NetworkEnvironment$AlphaMostpaths;
import com.qazaqtour.greylock.infra.environment.NetworkEnvironment$Production;
import com.qazaqtour.greylock.infra.environment.a;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Dev' uses external variables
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
public final class nn3 {
    public static final mn3 Companion;
    public static final nn3 Dev;
    public static final nn3 Prod;
    public static final nn3 QA;
    public static final nn3 QAProd;
    public static final nn3 Staging;
    public static final nn3 StagingProd;
    public static final /* synthetic */ nn3[] f;
    public static final /* synthetic */ yra g;
    public final a b;
    public final String c;
    public final String d;
    public final String e;

    static {
        NetworkEnvironment$AlphaMostpaths networkEnvironment$AlphaMostpaths = NetworkEnvironment$AlphaMostpaths.INSTANCE;
        nn3 nn3Var = new nn3("Dev", 0, networkEnvironment$AlphaMostpaths, "com.qazaqtour.qazaqtourmobiledev", "mobileDevRelease", "mobiledev");
        Dev = nn3Var;
        nn3 nn3Var2 = new nn3("QA", 1, networkEnvironment$AlphaMostpaths, "com.qazaqtour.qazaqtouralpha", "alphaRelease", "alpha");
        QA = nn3Var2;
        NetworkEnvironment$Production networkEnvironment$Production = NetworkEnvironment$Production.INSTANCE;
        nn3 nn3Var3 = new nn3("QAProd", 2, networkEnvironment$Production, "com.qazaqtour.qazaqtourbeta", "betaRelease", "beta");
        QAProd = nn3Var3;
        nn3 nn3Var4 = new nn3("Staging", 3, networkEnvironment$AlphaMostpaths, "com.qazaqtour.qazaqtourstaging", "stagingRelease", "staging");
        Staging = nn3Var4;
        nn3 nn3Var5 = new nn3("StagingProd", 4, networkEnvironment$Production, "com.qazaqtour.qazaqtourstagingprod", "stagingProdRelease", "stagingProd");
        StagingProd = nn3Var5;
        nn3 nn3Var6 = new nn3("Prod", 5, networkEnvironment$Production, "com.qazaqtour.qazaqtour", "productionRelease", "production");
        Prod = nn3Var6;
        nn3[] nn3VarArr = {nn3Var, nn3Var2, nn3Var3, nn3Var4, nn3Var5, nn3Var6};
        f = nn3VarArr;
        g = new yra(nn3VarArr);
        Companion = new mn3();
    }

    public nn3(String str, int i, a aVar, String str2, String str3, String str4) {
        super(str, i);
        this.b = aVar;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public static wra getEntries() {
        return g;
    }

    public static nn3 valueOf(String str) {
        return (nn3) Enum.valueOf(nn3.class, str);
    }

    public static nn3[] values() {
        return (nn3[]) f.clone();
    }

    public final a getApiEnvironment() {
        return this.b;
    }

    public final String getBuildVariant() {
        return this.d;
    }

    public final String getBundleId() {
        return this.c;
    }

    public final String getFlavorName() {
        return this.e;
    }

    public final boolean hasDebugDrawer() {
        return w52.a0(new nn3[]{QA, QAProd, StagingProd, Staging, Dev}).contains(this);
    }

    public final boolean hasNetworkAlpha() {
        wra entries = getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (Intrinsics.f(((nn3) obj).b, NetworkEnvironment$AlphaMostpaths.INSTANCE)) {
                arrayList.add(obj);
            }
        }
        return arrayList.contains(this);
    }

    public final boolean hasNetworkProduction() {
        wra entries = getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (Intrinsics.f(((nn3) obj).b, NetworkEnvironment$Production.INSTANCE)) {
                arrayList.add(obj);
            }
        }
        return arrayList.contains(this);
    }
}
