package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 rrx[], still in use, count: 1, list:
  (r0v1 rrx[]) from 0x0098: CONSTRUCTOR (r0v1 rrx[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:153) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes4.dex */
public final class rrx {
    NewMoon(new w8g(R.drawable.new_moon)),
    WaxingCrescent(new w8g(R.drawable.waxing_crescent)),
    FirstQuarter(new w8g(R.drawable.first_quarter)),
    WaxingGibbous(new w8g(R.drawable.waxing_gibbous)),
    FullMoon(new w8g(R.drawable.full_moon)),
    WaningGibbous(new w8g(R.drawable.waning_gibbous)),
    ThirdQuarter(new w8g(R.drawable.third_quarter)),
    WaningCrescent(new w8g(R.drawable.waning_crescent));

    public static final /* synthetic */ yra d;
    public final w8g b;

    static {
        d = new yra(rrxVarArr);
    }

    public rrx(w8g w8gVar) {
        super(str, i);
        this.b = w8gVar;
    }

    public static wra getEntries() {
        return d;
    }

    public static rrx valueOf(String str) {
        return (rrx) Enum.valueOf(rrx.class, str);
    }

    public static rrx[] values() {
        return (rrx[]) c.clone();
    }

    public final x8g getIcon$overlays_ui() {
        return this.b;
    }
}
