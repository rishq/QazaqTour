package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 nqu[], still in use, count: 1, list:
  (r0v1 nqu[]) from 0x0070: CONSTRUCTOR (r0v1 nqu[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:113) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class nqu {
    Lists(R.string.saved_tab_lists_title),
    DownloadedMaps(R.string.saved_tab_downloads_title),
    Activities(R.string.saved_tab_activities_title),
    Completed(R.string.saved_tab_completed_title),
    Parks(R.string.saved_tab_parks),
    Areas(R.string.saved_tab_areas),
    SavedTabDownloads(R.string.saved_tab_downloads_title),
    Invites(R.string.saved_tab_invites_title);

    public static final /* synthetic */ yra d;
    public final int b;

    static {
        d = new yra(nquVarArr);
    }

    public nqu(int i) {
        super(str, i);
        this.b = i;
    }

    public static wra getEntries() {
        return d;
    }

    public static nqu valueOf(String str) {
        return (nqu) Enum.valueOf(nqu.class, str);
    }

    public static nqu[] values() {
        return (nqu[]) c.clone();
    }

    public final int getTabTitleRes() {
        return this.b;
    }

    public final qnl toNavEntrySavedTab() {
        switch (mqu.a[ordinal()]) {
            case 1:
                return qnl.Lists;
            case 2:
                return qnl.DownloadedMaps;
            case 3:
                return qnl.Activities;
            case 4:
                return qnl.Completed;
            case 5:
                return qnl.Parks;
            case 6:
                return qnl.Areas;
            case 7:
                return qnl.SavedTabDownloads;
            case 8:
                return qnl.Invites;
            default:
                k530.a();
                return null;
        }
    }
}
