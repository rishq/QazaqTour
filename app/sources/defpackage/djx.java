package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class djx {
    public static final djx DeferredChangeForCurrentTier;
    public static final djx DeferredDowngrade;
    public static final djx ImmediateUpgrade;
    public static final /* synthetic */ djx[] b;
    public static final /* synthetic */ yra c;

    static {
        djx djxVar = new djx("ImmediateUpgrade", 0);
        ImmediateUpgrade = djxVar;
        djx djxVar2 = new djx("DeferredChangeForCurrentTier", 1);
        DeferredChangeForCurrentTier = djxVar2;
        djx djxVar3 = new djx("DeferredDowngrade", 2);
        DeferredDowngrade = djxVar3;
        djx[] djxVarArr = {djxVar, djxVar2, djxVar3};
        b = djxVarArr;
        c = new yra(djxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static djx valueOf(String str) {
        return (djx) Enum.valueOf(djx.class, str);
    }

    public static djx[] values() {
        return (djx[]) b.clone();
    }
}
