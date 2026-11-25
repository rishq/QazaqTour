package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 qeq[], still in use, count: 1, list:
  (r0v1 qeq[]) from 0x0056: CONSTRUCTOR (r0v1 qeq[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:87) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class qeq {
    ParkHoursContact(R.drawable.ic_denali_time),
    ParkAccessibility(R.drawable.ic_denali_trail_wheelchair),
    ParkPassesFees(R.drawable.ic_denali_wallet),
    ContactPhone(R.drawable.ic_denali_phone),
    External(R.drawable.ic_denali_link),
    ParkAlerts(R.drawable.ic_denali_info);

    public static final oeq Companion = new oeq();
    public static final /* synthetic */ yra d;
    public final int b;

    static {
        d = new yra(new qeq[]{r0, r1, r2, r3, r4, r5});
    }

    public qeq(int i) {
        super(str, i);
        this.b = i;
    }

    public static wra getEntries() {
        return d;
    }

    public static qeq valueOf(String str) {
        return (qeq) Enum.valueOf(qeq.class, str);
    }

    public static qeq[] values() {
        return (qeq[]) c.clone();
    }

    public final int getIcon() {
        return this.b;
    }

    public final ip0 mapToAnalyticsSection() {
        switch (peq.a[ordinal()]) {
            case 1:
                return ip0.Accessibility;
            case 2:
                return ip0.HoursAndContactInfo;
            case 3:
                return ip0.PassesAndFees;
            case 4:
            case 5:
            case 6:
                return ip0.Unknown;
            default:
                k530.a();
                return null;
        }
    }
}
