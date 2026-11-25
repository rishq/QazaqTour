package defpackage;

import java.util.LinkedHashSet;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 i1y[], still in use, count: 1, list:
  (r0v1 i1y[]) from 0x007b: CONSTRUCTOR (r0v1 i1y[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:124) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i1y {
    MAP_PHOTO_UPDATE("MapPhotoUpdateSyncTask", true),
    MAP("MapSyncTask", true),
    MAP_PHOTO("MapPhotoSyncTask", true),
    LIST("ListSyncTask", true),
    REVIEW("ReviewSyncTask", true),
    LIVE_SHARE("LiveShareSyncTask", true),
    TRAIL_PHOTO("TrailPhotoSyncTask", true),
    ME("MeSyncTask", true),
    UNKNOWN("UnknownSyncTask", false);

    public static final h1y Companion = new h1y();
    public static final LinkedHashSet d;
    public static final /* synthetic */ yra f;
    public final String b;
    public final boolean c;

    static {
        f = new yra(new i1y[]{r0, r1, r2, r3, r4, r5, r6, r7, r8});
        wra entries = getEntries();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : entries) {
            if (((i1y) obj).c) {
                linkedHashSet.add(obj);
            }
        }
        d = linkedHashSet;
    }

    public i1y(String str, boolean z) {
        super(str, i);
        this.b = str;
        this.c = z;
    }

    public static wra getEntries() {
        return f;
    }

    public static i1y valueOf(String str) {
        return (i1y) Enum.valueOf(i1y.class, str);
    }

    public static i1y[] values() {
        return (i1y[]) e.clone();
    }

    public final String getTaskName() {
        return this.b;
    }

    public final boolean isInFullSync() {
        return this.c;
    }
}
