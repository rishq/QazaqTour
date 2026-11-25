package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ccq[], still in use, count: 1, list:
  (r0v1 ccq[]) from 0x0060: CONSTRUCTOR (r0v1 ccq[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:97) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ccq {
    SHARE(R.string.menu_share),
    SHARE_PROFILE(R.string.menu_share),
    SUGGEST_HIDE(R.string.photo_menu_option_suggest_hide),
    EDIT_CAPTION(R.string.photo_menu_option_edit_caption),
    SET_HIGHLIGHT_PHOTO(R.string.photo_menu_option_highlight_photo),
    DELETE_PHOTO(R.string.photo_menu_option_delete_photo),
    BLOCK_AND_REPORT(R.string.report_and_block);

    public static final /* synthetic */ yra d;
    public final int b;

    static {
        d = new yra(ccqVarArr);
    }

    public ccq(int i) {
        super(str, i);
        this.b = i;
    }

    public static wra getEntries() {
        return d;
    }

    public static ccq valueOf(String str) {
        return (ccq) Enum.valueOf(ccq.class, str);
    }

    public static ccq[] values() {
        return (ccq[]) c.clone();
    }

    public final int getTitleStringRes() {
        return this.b;
    }
}
