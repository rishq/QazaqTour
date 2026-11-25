package defpackage;

import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class crt {
    public static final crt Blocked;
    public static final crt CanFollow;
    public static final brt Companion;
    public static final crt Following;
    public static final crt Hidden;
    public static final List b;
    public static final /* synthetic */ crt[] c;
    public static final /* synthetic */ yra d;

    static {
        crt crtVar = new crt("Following", 0);
        Following = crtVar;
        crt crtVar2 = new crt("CanFollow", 1);
        CanFollow = crtVar2;
        crt crtVar3 = new crt("Blocked", 2);
        Blocked = crtVar3;
        crt crtVar4 = new crt("Hidden", 3);
        Hidden = crtVar4;
        crt[] crtVarArr = {crtVar, crtVar2, crtVar3, crtVar4};
        c = crtVarArr;
        d = new yra(crtVarArr);
        Companion = new brt();
        b = iz4.j(crtVar3, crtVar4);
    }

    public static wra getEntries() {
        return d;
    }

    public static crt valueOf(String str) {
        return (crt) Enum.valueOf(crt.class, str);
    }

    public static crt[] values() {
        return (crt[]) c.clone();
    }

    public final boolean isFollowable() {
        return this == CanFollow;
    }

    public final boolean shouldShowStatus() {
        return !b.contains(this);
    }
}
