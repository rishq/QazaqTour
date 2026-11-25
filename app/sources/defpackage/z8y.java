package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z8y {
    public static final y8y Companion;
    public static final z8y None;
    public static final z8y Owner;
    public static final z8y Tagged;
    public static final /* synthetic */ z8y[] b;
    public static final /* synthetic */ yra c;

    static {
        z8y z8yVar = new z8y("None", 0);
        None = z8yVar;
        z8y z8yVar2 = new z8y("Owner", 1);
        Owner = z8yVar2;
        z8y z8yVar3 = new z8y("Tagged", 2);
        Tagged = z8yVar3;
        z8y[] z8yVarArr = {z8yVar, z8yVar2, z8yVar3};
        b = z8yVarArr;
        c = new yra(z8yVarArr);
        Companion = new y8y();
    }

    public static wra getEntries() {
        return c;
    }

    public static z8y valueOf(String str) {
        return (z8y) Enum.valueOf(z8y.class, str);
    }

    public static z8y[] values() {
        return (z8y[]) b.clone();
    }
}
