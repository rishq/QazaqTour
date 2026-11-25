package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 zz1[], still in use, count: 1, list:
  (r0v1 zz1[]) from 0x004a: CONSTRUCTOR (r0v1 zz1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:75) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes4.dex */
public final class zz1 {
    RemoveArea(R.string.area_download_dialog_remove_downloaded_area_title, R.string.area_download_dialog_remove_downloaded_area_description_simple, R.string.area_download_dialog_remove_downloaded_area_confirm_button, R.string.area_download_dialog_remove_downloaded_area_cancel_button),
    RemoveTrailInArea(R.string.area_download_dialog_remove_downloaded_trail_title, R.string.area_download_dialog_remove_downloaded_trail_description_simple, R.string.area_download_dialog_remove_downloaded_trail_confirm_button, R.string.area_download_dialog_remove_downloaded_trail_cancel_button),
    RemoveTrailInMultipleAreas(R.string.area_download_dialog_remove_downloaded_trail_multiple_areas_title, R.string.area_download_dialog_remove_downloaded_trail_multiple_areas_description, R.string.area_download_dialog_remove_downloaded_trail_multiple_areas_confirm_button, R.string.area_download_dialog_remove_downloaded_trail_multiple_areas_cancel_button);

    public static final /* synthetic */ yra g;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    static {
        g = new yra(zz1VarArr);
    }

    public zz1(int i, int i2, int i3, int i4) {
        super(str, i);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public static wra getEntries() {
        return g;
    }

    public static zz1 valueOf(String str) {
        return (zz1) Enum.valueOf(zz1.class, str);
    }

    public static zz1[] values() {
        return (zz1[]) f.clone();
    }

    public final int getDescriptionText() {
        return this.c;
    }

    public final int getPrimaryButtonText() {
        return this.d;
    }

    public final int getSecondaryButtonText() {
        return this.e;
    }

    public final int getTitleText() {
        return this.b;
    }
}
