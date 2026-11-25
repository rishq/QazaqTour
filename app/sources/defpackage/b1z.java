package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b1z {
    public static final b1z Attached;
    public static final b1z Detached;
    public static final b1z Uninitialized;
    public static final /* synthetic */ b1z[] b;
    public static final /* synthetic */ yra c;

    static {
        b1z b1zVar = new b1z("Uninitialized", 0);
        Uninitialized = b1zVar;
        b1z b1zVar2 = new b1z("Detached", 1);
        Detached = b1zVar2;
        b1z b1zVar3 = new b1z("Attached", 2);
        Attached = b1zVar3;
        b1z[] b1zVarArr = {b1zVar, b1zVar2, b1zVar3};
        b = b1zVarArr;
        c = new yra(b1zVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static b1z valueOf(String str) {
        return (b1z) Enum.valueOf(b1z.class, str);
    }

    public static b1z[] values() {
        return (b1z[]) b.clone();
    }
}
