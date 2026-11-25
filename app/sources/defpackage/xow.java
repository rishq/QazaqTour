package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 xow[], still in use, count: 1, list:
  (r0v1 xow[]) from 0x002e: CONSTRUCTOR (r0v1 xow[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:47) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class xow {
    Offline(null),
    AchievementsError(Integer.valueOf(R.string.achievements_error_load_message)),
    None(null);

    public static final /* synthetic */ yra d;
    public final Integer b;

    static {
        d = new yra(xowVarArr);
    }

    public xow(Integer num) {
        super(str, i);
        this.b = num;
    }

    public static wra getEntries() {
        return d;
    }

    public static xow valueOf(String str) {
        return (xow) Enum.valueOf(xow.class, str);
    }

    public static xow[] values() {
        return (xow[]) c.clone();
    }

    public final String errorMessage(Context context) {
        String string;
        context.getClass();
        Integer num = this.b;
        return (num == null || (string = context.getString(num.intValue())) == null) ? "" : string;
    }

    public final String getErrorMessage(rk5 rk5Var, int i) {
        String strD0;
        Integer num = this.b;
        wce wceVar = (wce) rk5Var;
        if (num == null) {
            wceVar.F0(-1253023824);
            wceVar.w(false);
            strD0 = null;
        } else {
            wceVar.F0(-1253023823);
            strD0 = uq50.d0(wceVar, num.intValue());
            wceVar.w(false);
        }
        return strD0 == null ? "" : strD0;
    }

    public final boolean getShowSnackbar() {
        return this != None;
    }
}
