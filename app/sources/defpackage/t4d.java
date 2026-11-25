package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t4d {
    public static final t4d Local;
    public static final t4d None;
    public static final t4d Personal;
    public static final t4d Profile;
    public static final t4d Timeline;
    public static final /* synthetic */ t4d[] b;
    public static final /* synthetic */ yra c;

    static {
        t4d t4dVar = new t4d("Timeline", 0);
        Timeline = t4dVar;
        t4d t4dVar2 = new t4d("Personal", 1);
        Personal = t4dVar2;
        t4d t4dVar3 = new t4d("Profile", 2);
        Profile = t4dVar3;
        t4d t4dVar4 = new t4d("Local", 3);
        Local = t4dVar4;
        t4d t4dVar5 = new t4d("None", 4);
        None = t4dVar5;
        t4d[] t4dVarArr = {t4dVar, t4dVar2, t4dVar3, t4dVar4, t4dVar5};
        b = t4dVarArr;
        c = new yra(t4dVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static t4d valueOf(String str) {
        return (t4d) Enum.valueOf(t4d.class, str);
    }

    public static t4d[] values() {
        return (t4d[]) b.clone();
    }
}
