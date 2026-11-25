package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f7i {
    public static final f7i BKGND_MANUAL;
    public static final f7i BKGND_STATE;
    public static final f7i MANUAL;
    public static final f7i STATE;
    public static final /* synthetic */ f7i[] b;
    public static final /* synthetic */ yra c;

    static {
        f7i f7iVar = new f7i("STATE", 0);
        STATE = f7iVar;
        f7i f7iVar2 = new f7i("MANUAL", 1);
        MANUAL = f7iVar2;
        f7i f7iVar3 = new f7i("BKGND_STATE", 2);
        BKGND_STATE = f7iVar3;
        f7i f7iVar4 = new f7i("BKGND_MANUAL", 3);
        BKGND_MANUAL = f7iVar4;
        f7i[] f7iVarArr = {f7iVar, f7iVar2, f7iVar3, f7iVar4};
        b = f7iVarArr;
        c = new yra(f7iVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static f7i valueOf(String str) {
        return (f7i) Enum.valueOf(f7i.class, str);
    }

    public static f7i[] values() {
        return (f7i[]) b.clone();
    }
}
