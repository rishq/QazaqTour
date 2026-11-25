package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zwp {
    public static final zwp AppOpen;
    public static final zwp LiveShare;
    public static final zwp OnboardingModal;
    public static final zwp PostAuth;
    public static final zwp Unknown;
    public static final /* synthetic */ zwp[] b;
    public static final /* synthetic */ yra c;

    static {
        zwp zwpVar = new zwp("AppOpen", 0);
        AppOpen = zwpVar;
        zwp zwpVar2 = new zwp("LiveShare", 1);
        LiveShare = zwpVar2;
        zwp zwpVar3 = new zwp("OnboardingModal", 2);
        OnboardingModal = zwpVar3;
        zwp zwpVar4 = new zwp("PostAuth", 3);
        PostAuth = zwpVar4;
        zwp zwpVar5 = new zwp("Unknown", 4);
        Unknown = zwpVar5;
        zwp[] zwpVarArr = {zwpVar, zwpVar2, zwpVar3, zwpVar4, zwpVar5};
        b = zwpVarArr;
        c = new yra(zwpVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static zwp valueOf(String str) {
        return (zwp) Enum.valueOf(zwp.class, str);
    }

    public static zwp[] values() {
        return (zwp[]) b.clone();
    }
}
