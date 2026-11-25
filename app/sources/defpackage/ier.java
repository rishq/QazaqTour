package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ier {
    public static final ier ChatWithSupport;
    public static final ier ConnectedDevice;
    public static final ier DeleteAccount;
    public static final ier ManageSubscription;
    public static final ier Notifications;
    public static final ier PaymentMethod;
    public static final ier Privacy;
    public static final /* synthetic */ ier[] b;
    public static final /* synthetic */ yra c;

    static {
        ier ierVar = new ier("Privacy", 0);
        Privacy = ierVar;
        ier ierVar2 = new ier("ConnectedDevice", 1);
        ConnectedDevice = ierVar2;
        ier ierVar3 = new ier("ManageSubscription", 2);
        ManageSubscription = ierVar3;
        ier ierVar4 = new ier("PaymentMethod", 3);
        PaymentMethod = ierVar4;
        ier ierVar5 = new ier("ChatWithSupport", 4);
        ChatWithSupport = ierVar5;
        ier ierVar6 = new ier("DeleteAccount", 5);
        DeleteAccount = ierVar6;
        ier ierVar7 = new ier("Notifications", 6);
        Notifications = ierVar7;
        ier[] ierVarArr = {ierVar, ierVar2, ierVar3, ierVar4, ierVar5, ierVar6, ierVar7};
        b = ierVarArr;
        c = new yra(ierVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ier valueOf(String str) {
        return (ier) Enum.valueOf(ier.class, str);
    }

    public static ier[] values() {
        return (ier[]) b.clone();
    }
}
