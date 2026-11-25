package defpackage;

import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 w2x[], still in use, count: 1, list:
  (r0v1 w2x[]) from 0x0044: CONSTRUCTOR (r0v1 w2x[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:69) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes2.dex */
public final class w2x implements eaz {
    ResetOneTimePerSessionFlags,
    LogPermissionStatus,
    LogDarkMode,
    HandleIntent,
    StartExploreTraceIfNoDeeplink,
    ProcessLifecycleOwner;

    public static final /* synthetic */ yra e;
    public final String b;
    public Set c;

    static {
        e = new yra(w2xVarArr);
    }

    public w2x() {
        super(str, i);
        this.b = rr4.l("AppStart_", name());
        this.c = luv.b(w2l.t);
    }

    public static wra getEntries() {
        return e;
    }

    public static w2x valueOf(String str) {
        return (w2x) Enum.valueOf(w2x.class, str);
    }

    public static w2x[] values() {
        return (w2x[]) d.clone();
    }

    @Override // defpackage.eaz
    public /* bridge */ /* synthetic */ ruw asSpanRoot() {
        return super.asSpanRoot();
    }

    @Override // defpackage.eaz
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
    public /* bridge */ /* synthetic */ void startWith(ofy ofyVar, Function1 function1) throws Exception {
        super.startWith(ofyVar, function1);
    }

    @Override // java.lang.Enum
    public String toString() {
        return getId();
    }
}
