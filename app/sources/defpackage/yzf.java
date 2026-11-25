package defpackage;

import java.util.LinkedHashSet;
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
/* JADX INFO: loaded from: classes3.dex */
public class yzf implements eaz {
    public static final yzf HomepageOnCreate;
    public static final /* synthetic */ yzf[] d;
    public static final /* synthetic */ yra e;
    public final String b;
    public Set c;

    static {
        yzf yzfVar = new yzf() { // from class: xzf
            public final long f;

            {
                vu9 vu9Var = wu9.c;
                this.f = bb20.G0(200, cv9.MILLISECONDS);
            }

            @Override // defpackage.yzf, defpackage.eaz
            /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
            public final wu9 mo13getExpectedDurationFghU774() {
                return new wu9(this.f);
            }
        };
        HomepageOnCreate = yzfVar;
        yzf[] yzfVarArr = {yzfVar};
        d = yzfVarArr;
        e = new yra(yzfVarArr);
    }

    public yzf(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        super(str, i);
        this.b = rr4.l("Homepage.", name());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        nn3.Companion.getClass();
        if (mn3.a() != nn3.Prod) {
            linkedHashSet.add(gjk.s);
        }
        linkedHashSet.add(e3o.t);
        linkedHashSet.add(evg.u);
        linkedHashSet.add(w2l.t);
        linkedHashSet.add(fb20.r);
        linkedHashSet.add(s2l.u);
        this.c = linkedHashSet;
    }

    public static wra getEntries() {
        return e;
    }

    public static yzf valueOf(String str) {
        return (yzf) Enum.valueOf(yzf.class, str);
    }

    public static yzf[] values() {
        return (yzf[]) d.clone();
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
        return this.b;
    }

    @Override // defpackage.eaz
    public /* bridge */ /* synthetic */ int getInstance() {
        return 0;
    }

    @Override // defpackage.eaz
    public Set<nfy> getTargets() {
        return this.c;
    }

    public void setTargets(Set<? extends nfy> set) {
        set.getClass();
        this.c = set;
    }

    @Override // defpackage.eaz
    public /* bridge */ /* synthetic */ void startWith(ofy ofyVar, Function1 function1) {
        super.startWith(ofyVar, function1);
    }
}
