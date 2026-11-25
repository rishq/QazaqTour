package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r6q {
    public static final r6q ActivityPhotos;
    public static final r6q PhotoStory;
    public static final r6q TrailDetails;
    public static final r6q UserProfilePhotos;
    public static final /* synthetic */ r6q[] b;
    public static final /* synthetic */ yra c;

    static {
        r6q r6qVar = new r6q("ActivityPhotos", 0);
        ActivityPhotos = r6qVar;
        r6q r6qVar2 = new r6q("TrailDetails", 1);
        TrailDetails = r6qVar2;
        r6q r6qVar3 = new r6q("UserProfilePhotos", 2);
        UserProfilePhotos = r6qVar3;
        r6q r6qVar4 = new r6q("PhotoStory", 3);
        PhotoStory = r6qVar4;
        r6q[] r6qVarArr = {r6qVar, r6qVar2, r6qVar3, r6qVar4};
        b = r6qVarArr;
        c = new yra(r6qVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static r6q valueOf(String str) {
        return (r6q) Enum.valueOf(r6q.class, str);
    }

    public static r6q[] values() {
        return (r6q[]) b.clone();
    }
}
