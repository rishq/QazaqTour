package defpackage;

import android.R;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 mjy[], still in use, count: 1, list:
  (r0v1 mjy[]) from 0x0060: CONSTRUCTOR (r0v1 mjy[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:97) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes2.dex */
public final class mjy {
    Cut(hvo.f, R.string.cut, R.attr.actionModeCutDrawable),
    Copy(hvo.g, R.string.copy, R.attr.actionModeCopyDrawable),
    Paste(hvo.h, R.string.paste, R.attr.actionModePasteDrawable),
    SelectAll(hvo.i, R.string.selectAll, R.attr.actionModeSelectAllDrawable),
    Autofill(hvo.j, R.string.autofill, 0);

    public static final /* synthetic */ yra f;
    public final Object b;
    public final int c;
    public final int d;

    static {
        f = new yra(mjyVarArr);
    }

    public mjy(Object obj, int i, int i2) {
        super(str, i);
        this.b = obj;
        this.c = i;
        this.d = i2;
    }

    public static wra getEntries() {
        return f;
    }

    public static mjy valueOf(String str) {
        return (mjy) Enum.valueOf(mjy.class, str);
    }

    public static mjy[] values() {
        return (mjy[]) e.clone();
    }

    /* JADX INFO: renamed from: getDrawableId-3I4p1mQ, reason: not valid java name */
    public final int m570getDrawableId3I4p1mQ() {
        return this.d;
    }

    public final Object getKey() {
        return this.b;
    }

    /* JADX INFO: renamed from: getStringId-9Hzcbyc, reason: not valid java name */
    public final int m571getStringId9Hzcbyc() {
        return this.c;
    }

    public final String resolvedString(rk5 rk5Var, int i) {
        return ((Resources) ((wce) rk5Var).n(AndroidCompositionLocals_androidKt.c)).getString(this.c);
    }
}
