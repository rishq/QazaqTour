package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jer {
    public static final jer Activities;
    public static final jer Completed;
    public static final jer Feed;
    public static final jer Photos;
    public static final jer Reviews;
    public static final /* synthetic */ jer[] b;
    public static final /* synthetic */ yra c;

    static {
        jer jerVar = new jer("Feed", 0);
        Feed = jerVar;
        jer jerVar2 = new jer("Photos", 1);
        Photos = jerVar2;
        jer jerVar3 = new jer("Reviews", 2);
        Reviews = jerVar3;
        jer jerVar4 = new jer("Activities", 3);
        Activities = jerVar4;
        jer jerVar5 = new jer("Completed", 4);
        Completed = jerVar5;
        jer[] jerVarArr = {jerVar, jerVar2, jerVar3, jerVar4, jerVar5};
        b = jerVarArr;
        c = new yra(jerVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static jer valueOf(String str) {
        return (jer) Enum.valueOf(jer.class, str);
    }

    public static jer[] values() {
        return (jer[]) b.clone();
    }
}
