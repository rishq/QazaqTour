package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w77 implements eaz {
    public static final w77 CustomRouteDetailsPrivacyUpdate;
    public static final /* synthetic */ w77[] c;
    public static final /* synthetic */ yra d;
    public Set b;

    static {
        w77 w77Var = new w77("CustomRouteDetailsPrivacyUpdate", 0);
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
        w77Var.b = linkedHashSet;
        CustomRouteDetailsPrivacyUpdate = w77Var;
        w77[] w77VarArr = {w77Var};
        c = w77VarArr;
        d = new yra(w77VarArr);
    }

    public static wra getEntries() {
        return d;
    }

    public static w77 valueOf(String str) {
        return (w77) Enum.valueOf(w77.class, str);
    }

    public static w77[] values() {
        return (w77[]) c.clone();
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
        return "android_byot_privacy_update_loading";
    }

    @Override // defpackage.eaz
    public /* bridge */ int getInstance() {
        return 0;
    }

    @Override // defpackage.eaz
    public Set<nfy> getTargets() {
        return this.b;
    }

    public void setTargets(Set<? extends nfy> set) {
        set.getClass();
        this.b = set;
    }

    @Override // defpackage.eaz
    public /* bridge */ void startWith(ofy ofyVar, Function1<? super laz, Unit> function1) throws Exception {
        super.startWith(ofyVar, function1);
    }
}
