package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 x8l[], still in use, count: 1, list:
  (r0v1 x8l[]) from 0x0020: CONSTRUCTOR (r0v1 x8l[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:33) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes3.dex */
public final class x8l implements eaz {
    UpsellLoadProductsTrace("upsell_load_products"),
    UpsellLoadUi("upsell_load_ui");

    public static final /* synthetic */ yra e;
    public final String b;
    public Set c;

    static {
        e = new yra(x8lVarArr);
    }

    public x8l(String str) {
        super(str, i);
        this.b = str;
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

    public static x8l valueOf(String str) {
        return (x8l) Enum.valueOf(x8l.class, str);
    }

    public static x8l[] values() {
        return (x8l[]) d.clone();
    }

    @Override // defpackage.eaz
    public /* bridge */ ruw asSpanRoot() {
        return super.asSpanRoot();
    }

    @Override // defpackage.eaz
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

    @Override // defpackage.eaz
    public Set<nfy> getTargets() {
        return this.c;
    }

    public void setTargets(Set<? extends nfy> set) {
        set.getClass();
        this.c = set;
    }

    @Override // defpackage.eaz
    public /* bridge */ void startWith(ofy ofyVar, Function1<? super laz, Unit> function1) throws Exception {
        super.startWith(ofyVar, function1);
    }
}
