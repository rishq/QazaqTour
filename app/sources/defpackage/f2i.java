package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f2i {
    public static final f2i NONE;
    public static final f2i PUBLICATION;
    public static final f2i SYNCHRONIZED;
    public static final /* synthetic */ f2i[] b;
    public static final /* synthetic */ yra c;

    static {
        f2i f2iVar = new f2i("SYNCHRONIZED", 0);
        SYNCHRONIZED = f2iVar;
        f2i f2iVar2 = new f2i("PUBLICATION", 1);
        PUBLICATION = f2iVar2;
        f2i f2iVar3 = new f2i("NONE", 2);
        NONE = f2iVar3;
        f2i[] f2iVarArr = {f2iVar, f2iVar2, f2iVar3};
        b = f2iVarArr;
        c = new yra(f2iVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static f2i valueOf(String str) {
        return (f2i) Enum.valueOf(f2i.class, str);
    }

    public static f2i[] values() {
        return (f2i[]) b.clone();
    }
}
